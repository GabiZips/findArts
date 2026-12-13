package io.github.gabizips.artfinder

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import io.github.gabizips.artfinder.data.runPairingOperation
import io.github.gabizips.artfinder.data.applySearchOptions
import io.github.gabizips.artfinder.model.ArtPost
import io.github.gabizips.artfinder.model.ArtSource
import io.github.gabizips.artfinder.model.Category
import io.github.gabizips.artfinder.model.GalleryItem
import io.github.gabizips.artfinder.model.SettingsSnapshot
import io.github.gabizips.artfinder.model.SearchOptions
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.update

data class SearchUiState(
    val activeCategory: Category? = null,
    val loading: Boolean = false,
    val posts: List<ArtPost> = emptyList(),
    val errors: Map<ArtSource, String> = emptyMap(),
    val selectedCategory: String? = null,
    val selectedSources: Set<ArtSource> = setOf(ArtSource.DANBOORU, ArtSource.SAFEBOORU, ArtSource.E621),
    val message: String? = null,
    val saving: Set<String> = emptySet(),
    val estimatedRequests: Int = 0,
    val requestCount: Int = 0,
    val completedSources: Int = 0,
    val totalSources: Int = 0,
)

class MainViewModel(application: Application) : AndroidViewModel(application) {
    private val app = application
    private val container = (application as ArtFinderApplication).container
    val settings: StateFlow<SettingsSnapshot> = container.settings.snapshot.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5_000), SettingsSnapshot(),
    )
    val searchState = MutableStateFlow(SearchUiState())
    val pairingBusy = MutableStateFlow(false)
    val pairingMessage = MutableStateFlow<String?>(null)
    val pairingError = MutableStateFlow(false)
    private var searchJob: Job? = null
    private var optionsSaveJob: Job? = null
    @Volatile private var currentSearchOptions = SearchOptions()
    @Volatile private var lastRawPosts: List<ArtPost> = emptyList()

    fun selectCategory(key: String) { searchState.value = searchState.value.copy(selectedCategory = key) }
    fun toggleSource(source: ArtSource) {
        val current = searchState.value.selectedSources
        val next = if (source in current) current - source else current + source
        searchState.value = searchState.value.copy(selectedSources = next)
    }

    fun estimateRequests(category: Category?, sources: Set<ArtSource>, pages: Int): Int =
        category?.let { container.search.estimateRequestCount(it, sources, pages) } ?: 0

    fun updateSearchOptions(options: SearchOptions) {
        currentSearchOptions = options
        if (lastRawPosts.isNotEmpty()) {
            searchState.update { it.copy(posts = applySearchOptions(lastRawPosts, options)) }
        }
        optionsSaveJob?.cancel()
        optionsSaveJob = viewModelScope.launch {
            delay(250)
            runCatching { container.settings.saveSearchOptions(options) }
                .onFailure { error -> searchState.update { state -> state.copy(message = error.message) } }
        }
    }

    fun setBlurNsfw(enabled: Boolean) = viewModelScope.launch {
        runCatching { container.settings.saveBlurNsfw(enabled) }
            .onFailure { error -> searchState.update { state -> state.copy(message = error.message) } }
    }

    fun search(optionsOverride: SearchOptions? = null, temporary: Category? = null) {
        if (searchJob?.isCompleted == false) return
        searchJob = viewModelScope.launch {
            val state = searchState.value
            val category = temporary ?: settings.value.categories.firstOrNull { it.key == state.selectedCategory }
                ?: settings.value.categories.firstOrNull()
            if (category == null || state.selectedSources.isEmpty()) {
                searchState.value = state.copy(message = app.getString(R.string.choose_tag_source))
                return@launch
            }
            val options = optionsOverride ?: settings.value.searchOptions
            currentSearchOptions = options
            lastRawPosts = emptyList()
            val estimate = container.search.estimateRequestCount(category, state.selectedSources, options.pages)
            searchState.value = state.copy(
                loading = true, message = null, errors = emptyMap(), activeCategory = category, posts = emptyList(),
                estimatedRequests = estimate, requestCount = 0, completedSources = 0,
                totalSources = state.selectedSources.size,
            )
            try {
                val outcome = container.search.search(
                    category, state.selectedSources, options, container.settings.credentials(),
                    onPage = { posts ->
                        lastRawPosts = posts
                        val filtered = applySearchOptions(posts, currentSearchOptions)
                        searchState.update { it.copy(posts = filtered) }
                    },
                ) { progress ->
                    searchState.update {
                        it.copy(
                            requestCount = progress.requestCount,
                            completedSources = progress.completedSources,
                            totalSources = progress.totalSources,
                        )
                    }
                }
                lastRawPosts = outcome.posts
                searchState.update {
                    it.copy(
                        loading = false, posts = applySearchOptions(outcome.posts, currentSearchOptions), errors = outcome.errors,
                        requestCount = outcome.requestCount,
                    )
                }
            } catch (_: CancellationException) {
                searchState.update { it.copy(loading = false, message = app.getString(R.string.search_cancelled)) }
            } catch (error: Throwable) {
                searchState.update { it.copy(loading = false, message = error.message ?: app.getString(R.string.search_failed)) }
            } finally {
                searchJob = null
            }
        }
    }

    fun cancelSearch() {
        searchJob?.cancel()
    }

    fun importPairing(code: String, replace: Boolean) = viewModelScope.launch {
        if (pairingBusy.value) return@launch
        pairingMessage.value = null
        pairingError.value = false
        runPairingOperation(
            setBusy = { pairingBusy.value = it },
            onFailure = {
                pairingError.value = true
                pairingMessage.value = it.message ?: app.getString(R.string.import_failed)
            },
        ) {
                val imported = container.pairing.receive(code.trim())
                container.settings.importConfiguration(imported.categories, imported.credentials, replace)
                val tagCount = imported.categories?.size ?: 0
                val credentialCount = imported.credentials.size
                pairingMessage.value = app.getString(
                    R.string.import_success,
                    app.resources.getQuantityString(R.plurals.imported_tags, tagCount, tagCount),
                    app.resources.getQuantityString(R.plurals.imported_credentials, credentialCount, credentialCount),
                )
        }
    }

    fun upsertCategory(category: Category) = viewModelScope.launch {
        runCatching { container.settings.upsertCategory(category) }
            .onFailure { searchState.value = searchState.value.copy(message = it.message) }
    }

    fun deleteCategory(key: String) = viewModelScope.launch { container.settings.deleteCategory(key) }

    fun saveCredential(key: String, value: String) = viewModelScope.launch {
        runCatching { container.settings.saveCredential(key, value) }
            .onSuccess {
                pairingError.value = false
                pairingMessage.value = app.getString(R.string.credential_saved)
            }
            .onFailure {
                pairingError.value = true
                pairingMessage.value = it.message
            }
    }

    fun keep(post: ArtPost, collectionIds: Set<String> = emptySet()) = viewModelScope.launch {
        val uid = "${post.source.id}:${post.id}"
        searchState.value = searchState.value.copy(saving = searchState.value.saving + uid, message = null)
        runCatching { container.gallery.keep(post, collectionIds) }
            .onSuccess { searchState.value = searchState.value.copy(message = app.getString(R.string.kept_library)) }
            .onFailure { searchState.value = searchState.value.copy(message = it.message ?: app.getString(R.string.save_failed)) }
        searchState.value = searchState.value.copy(saving = searchState.value.saving - uid)
    }

    fun download(post: ArtPost) = viewModelScope.launch {
        val uid = "${post.source.id}:${post.id}"
        searchState.value = searchState.value.copy(saving = searchState.value.saving + uid, message = null)
        runCatching { container.gallery.download(post) }
            .onSuccess { searchState.value = searchState.value.copy(message = app.getString(R.string.downloaded_device)) }
            .onFailure { searchState.value = searchState.value.copy(message = it.message ?: app.getString(R.string.save_failed)) }
        searchState.value = searchState.value.copy(saving = searchState.value.saving - uid)
    }

    fun download(item: GalleryItem) = viewModelScope.launch {
        searchState.update { it.copy(saving = it.saving + item.uid, message = null) }
        runCatching { container.gallery.download(item) }
            .onSuccess { searchState.update { state -> state.copy(message = app.getString(R.string.downloaded_device)) } }
            .onFailure { searchState.value = searchState.value.copy(message = it.message ?: app.getString(R.string.save_failed)) }
        searchState.update { it.copy(saving = it.saving - item.uid) }
    }

    fun setCollections(item: GalleryItem, collectionIds: Set<String>) = viewModelScope.launch {
        runCatching { container.gallery.setCollections(item, collectionIds) }
            .onFailure { searchState.value = searchState.value.copy(message = it.message) }
    }

    private fun <T> artworkBatch(items: List<T>, uid: (T) -> String, operation: suspend (T) -> Unit) = viewModelScope.launch {
        val pending = items.distinctBy(uid).filter { uid(it) !in searchState.value.saving }
        if (pending.isEmpty()) return@launch
        val ids = pending.map(uid).toSet()
        searchState.update { it.copy(saving = it.saving + ids, message = null) }
        var succeeded = 0
        var failed = 0
        try {
            pending.forEach { item ->
                try {
                    operation(item)
                    succeeded++
                } catch (cancelled: CancellationException) {
                    throw cancelled
                } catch (_: Exception) {
                    failed++
                }
            }
            searchState.update { it.copy(message = app.getString(R.string.batch_result, succeeded, failed)) }
        } finally {
            searchState.update { it.copy(saving = it.saving - ids) }
        }
    }

    fun downloadPosts(posts: List<ArtPost>) = artworkBatch(posts, { "${it.source.id}:${it.id}" }) { container.gallery.download(it) }
    fun downloadItems(items: List<GalleryItem>) = artworkBatch(items, GalleryItem::uid) { container.gallery.download(it) }
    fun keepPosts(posts: List<ArtPost>, collectionIds: Set<String>) = artworkBatch(posts, { "${it.source.id}:${it.id}" }) {
        val existing = container.settings.galleryItem("${it.source.id}:${it.id}")
        container.gallery.keep(it, existing?.collectionIds.orEmpty() + collectionIds)
    }
    fun addItemsToCollections(items: List<GalleryItem>, collectionIds: Set<String>) = artworkBatch(items, GalleryItem::uid) {
        val current = container.settings.galleryItem(it.uid) ?: return@artworkBatch
        container.gallery.setCollections(current, current.collectionIds + collectionIds)
    }

    fun createCollection(name: String) = viewModelScope.launch {
        runCatching { container.settings.createCollection(name) }
            .onFailure { searchState.value = searchState.value.copy(message = it.message) }
    }

    fun renameCollection(id: String, name: String) = viewModelScope.launch {
        runCatching { container.settings.renameCollection(id, name) }
            .onFailure { searchState.value = searchState.value.copy(message = it.message) }
    }

    fun deleteCollection(id: String) = viewModelScope.launch {
        container.settings.deleteCollection(id)
    }

    fun delete(item: GalleryItem) = viewModelScope.launch {
        try {
            container.gallery.delete(item)
        } catch (cancelled: CancellationException) {
            throw cancelled
        } catch (error: Exception) {
            searchState.update { it.copy(message = error.message ?: app.getString(R.string.save_failed)) }
        }
    }

    fun clearMessages() {
        searchState.value = searchState.value.copy(message = null)
        pairingMessage.value = null
        pairingError.value = false
    }
}
