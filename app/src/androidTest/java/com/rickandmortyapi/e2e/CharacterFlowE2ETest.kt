package com.rickandmortyapi.e2e

import androidx.test.ext.junit.runners.AndroidJUnit4
import com.rickandmortyapi.e2e.base.BaseE2ETest
import com.rickandmortyapi.e2e.robot.CharacterDetailRobot
import com.rickandmortyapi.e2e.robot.HomeRobot
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class CharacterFlowE2ETest : BaseE2ETest() {

    @Test
    fun open_character_detail_then_return_to_home() {
        val home = HomeRobot(composeTestRule)
        val detail = CharacterDetailRobot(composeTestRule)

        home.verifyHomeVisible(timeout = 10_000)
            .waitForCharacters(timeout = 15_000)
            .clickOnCharacterAt(index = 0, timeout = 15_000)

        detail.waitForCharacterDetail(timeout = 15_000)
            .clickBack(timeout = 10_000)

        home.verifyHomeVisible(timeout = 10_000)
    }
}
