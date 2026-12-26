package com.jjstudy.app.data.catalog

import com.jjstudy.app.domain.model.CharacterSeries
import com.jjstudy.app.domain.model.ItemCategory
import com.jjstudy.app.domain.model.ItemGrade
import com.jjstudy.app.domain.model.SumikkoCharacterId
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ShopCatalogTest {

    @Test
    fun `catalog has 16 Sumikko plus 8 Chiikawa characters and 17 items per category per character`() {
        assertEquals(24, ShopCatalog.characters.size)
        assertEquals(16, ShopCatalog.characters.count { it.series == CharacterSeries.SUMIKKO })
        assertEquals(8, ShopCatalog.characters.count { it.series == CharacterSeries.CHIIKAWA })
        assertEquals(7, ItemCategory.entries.size)
        // 84 general + (10 theme families * 7 categories * 5 exclusive = 350) = 434 items
        assertEquals(434, ShopCatalog.items.size)

        ItemCategory.entries.forEach { category ->
            val shiroItems = ShopCatalog.itemsForCharacterShop(category, SumikkoCharacterId.SHIROKUMA)
            val chiikawaItems = ShopCatalog.itemsForCharacterShop(category, SumikkoCharacterId.CHIIKAWA)
            val hachiwareItems = ShopCatalog.itemsForCharacterShop(category, SumikkoCharacterId.HACHIWARE)

            assertEquals(17, shiroItems.size)
            assertEquals(17, chiikawaItems.size)
            assertEquals(17, hachiwareItems.size)
            assertEquals(5, chiikawaItems.count { it.signatureCharacterId != null })
            assertNotEquals(shiroItems.first().id, chiikawaItems.first().id)
            assertNotEquals(chiikawaItems.first().id, hachiwareItems.first().id)

            chiikawaItems.forEach { item ->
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
