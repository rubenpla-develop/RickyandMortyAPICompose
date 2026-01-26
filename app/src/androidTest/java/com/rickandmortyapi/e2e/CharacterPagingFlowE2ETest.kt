package com.rickandmortyapi.e2e

import androidx.compose.ui.test.onAllNodesWithTag
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.rickandmortyapi.e2e.base.BaseE2ETest
import com.rickandmortyapi.e2e.robot.HomeRobot
import com.rickandmortyapi.ui.testtags.TestTags.CHARACTER_ITEM
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class CharacterPagingFlowE2ETest : BaseE2ETest() {

//    @Test
//    fun when_scrolling_characters_list_more_items_should_load() {
//        // Verificamos que la lista inicial esté visible
//        composeTestRule.onNodeWithTag("CharacterGrid").assertIsDisplayed()
//
//        // Realizamos scroll hacia abajo en el listado
//        val characterList = composeTestRule.onNodeWithTag("CharacterGrid")
//        //characterList.performScrollTo(hasTestTag("CharacterItem_1"))
//
//        // Verificamos que los nuevos personajes sean visibles después de scrollear
//        // Aseguramos que el segundo personaje (u otro dependiendo de tu fake data) aparezca
//        composeTestRule.onNodeWithTag("CharacterItem_2").assertIsDisplayed()
//
//        // Verificamos que al menos un loading indicator para nuevos items sea visible
//        composeTestRule.onNodeWithTag("LoadingItem").assertIsDisplayed()
//    }

    @Test
    fun scroll_through_multiple_character_pages() {
        val home = HomeRobot(composeTestRule)

        home.verifyHomeVisible(timeout = 10_000)
            .waitForCharacters(timeout = 15_000)

        // Scroll progresivo: reduce fallos por cargas lentas/red
        val targets = listOf(10, 20, 30, 40)
        for (target in targets) {
            home.scrollToCharacterAt(target)
                .waitForCharacterAtIndex(target, timeout = 20_000)
        }

        composeTestRule.onAllNodesWithTag(CHARACTER_ITEM)[40].assertExists()
    }
}
