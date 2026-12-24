package com.jjstudy.app.data.catalog

import com.jjstudy.app.domain.model.ItemCategory
import com.jjstudy.app.domain.model.ItemGrade
import com.jjstudy.app.domain.model.SumikkoCharacterId
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ShopCatalogTest {

    @Test
    fun `each character sees 12 general plus 5 distinct exclusive items per category`() {
        assertEquals(16, ShopCatalog.characters.size)
        assertEquals(7, ItemCategory.entries.size)
        // 84 general + (5 themes * 7 categories * 5 exclusive = 175) = 259 items
        assertEquals(259, ShopCatalog.items.size)

        ItemCategory.entries.forEach { category ->
            val shiroHats = ShopCatalog.itemsForCharacterShop(category, SumikkoCharacterId.SHIROKUMA)
            val pengHats = ShopCatalog.itemsForCharacterShop(category, SumikkoCharacterId.PENGUIN)
            assertEquals(17, shiroHats.size)
            assertEquals(17, pengHats.size)
            assertEquals(5, shiroHats.count { it.signatureCharacterId != null })
            assertEquals(5, pengHats.count { it.signatureCharacterId != null })
            // Top exclusive items must be genuinely different between characters!
            assertNotEquals(shiroHats.first().id, pengHats.first().id)

            shiroHats.forEach { item ->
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
