package com.jjstudy.app.data.catalog

import com.jjstudy.app.domain.model.ItemCategory
import com.jjstudy.app.domain.model.ItemGrade
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ShopCatalogTest {

    @Test
    fun `catalog contains 16 sumikko characters and 119 shop items across 7 categories with valid grade pricing`() {
        assertEquals(16, ShopCatalog.characters.size)
        assertEquals(7, ItemCategory.entries.size)
        assertEquals(119, ShopCatalog.items.size)

        ItemCategory.entries.forEach { category ->
            val items = ShopCatalog.itemsByCategory(category)
            assertEquals("Category $category should have 17 items (12 general + 5 signature)", 17, items.size)
            val signatureCount = items.count { it.signatureCharacterId != null }
            assertEquals("Category $category should have 5 character signature items", 5, signatureCount)
            items.forEach { item ->
                val expectedRange = when (item.grade) {
                    ItemGrade.N -> 100..100
                    ItemGrade.R -> 200..200
                    ItemGrade.U -> 250..400
                    ItemGrade.E -> 800..800
                    ItemGrade.L -> 1600..1600
                }
                assertTrue(
                    "Item ${item.id} (${item.grade}) price ${item.price} not in $expectedRange",
                    item.price in expectedRange
                )
            }
        }
    }
}
