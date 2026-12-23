package com.jjstudy.app.data.catalog

import com.jjstudy.app.domain.model.ItemCategory
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ShopCatalogTest {

    @Test
    fun `catalog contains 16 sumikko characters and 72 shop items across 6 categories`() {
        assertEquals(16, ShopCatalog.characters.size)
        assertEquals(6, ItemCategory.entries.size)
        assertEquals(72, ShopCatalog.items.size)

        ItemCategory.entries.forEach { category ->
            val items = ShopCatalog.itemsByCategory(category)
            assertEquals("Category $category should have 12 items", 12, items.size)
            items.forEach { item ->
                assertTrue("Item ${item.id} price ${item.price} must be in 10..100", item.price in 10..100)
            }
        }
    }
}
