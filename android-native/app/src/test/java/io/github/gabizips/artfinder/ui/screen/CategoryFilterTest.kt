package io.github.gabizips.artfinder.ui.screen

import io.github.gabizips.artfinder.model.Category
import org.junit.Assert.assertEquals
import org.junit.Test

class CategoryFilterTest {
    private val categories = listOf(
        Category(
            key = "mountain",
            label = "Mountain",
            tags = "alpine_peak",
            group = "Outdoors",
            emoji = "",
            sourceTags = mapOf("pixiv" to listOf("snowy summit")),
        ),
        Category(
            key = "forest",
            label = "Forest",
            tags = "tall_trees",
            group = "Outdoors",
            emoji = "",
        ),
    )

    @Test
    fun searchesLabelsBaseTagsAndSourceOverrides() {
        assertEquals(listOf("mountain"), filterCategories(categories, "mountain", null).map(Category::key))
        assertEquals(listOf("forest"), filterCategories(categories, "tall_trees", null).map(Category::key))
        assertEquals(listOf("mountain"), filterCategories(categories, "snowy summit", null).map(Category::key))
    }

    @Test
    fun combinesGroupFilterAndStableSorting() {
        assertEquals(listOf("mountain"), filterCategories(categories, "peak", "Outdoors").map(Category::key))
        assertEquals(emptyList<String>(), filterCategories(categories, "peak", "Indoors").map(Category::key))
        assertEquals(listOf("forest", "mountain"), filterCategories(categories, "", null).map(Category::key))
    }
}
