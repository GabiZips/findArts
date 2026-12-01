package io.github.gabizips.artfinder.data.source

import io.github.gabizips.artfinder.model.ArtSource
import io.github.gabizips.artfinder.model.Category
import org.junit.Assert.assertEquals
import org.junit.Test

class SourceQueryTest {
    @Test
    fun explicitSourceOverrideAlwaysWins() {
        val category = Category(
            key = "forest",
            label = "Forest",
            tags = "woodland",
            sourceTags = mapOf("pixiv" to listOf("forest illustration", "", "forest illustration")),
        )

        assertEquals(listOf("forest illustration"), category.queriesFor(ArtSource.PIXIV))
        assertEquals(listOf("woodland"), category.queriesFor(ArtSource.DANBOORU))
    }

    @Test
    fun configuredTagsAreSplitAndDeduplicatedForEverySource() {
        val category = Category("landscape", "Landscape", " coastal_forest ; \n ; misty hills; coastal_forest")

        for (source in listOf(ArtSource.PIXIV, ArtSource.E621, ArtSource.DANBOORU)) {
            assertEquals(listOf("coastal_forest", "misty hills"), category.queriesFor(source))
        }
    }

    @Test
    fun blankQueriesFallBackToCategoryKey() {
        val category = Category(
            key = "forest",
            label = "Forest",
            tags = " ; \n ",
            sourceTags = mapOf("pixiv" to listOf("", " ")),
        )

        assertEquals(listOf("forest"), category.queriesFor(ArtSource.PIXIV))
    }
}
