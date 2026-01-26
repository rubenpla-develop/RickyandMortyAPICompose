package com.rickandmortyapi.e2e.robot

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.AndroidComposeTestRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.rules.ActivityScenarioRule
import com.rickandmortyapi.ui.activity.MainActivity
import com.rickandmortyapi.ui.testtags.TestTags.CHARACTER_DETAILS
import com.rickandmortyapi.ui.testtags.TestTags.CHARACTER_DETAIL_BACK_BUTTON

class CharacterDetailRobot(
    private val rule: AndroidComposeTestRule<ActivityScenarioRule<MainActivity>, MainActivity>,
) {
    fun waitForCharacterDetail(timeout: Long = 10_000L): CharacterDetailRobot {
        rule.waitUntil(timeoutMillis = timeout) {
            rule.onAllNodesWithTag(CHARACTER_DETAILS).fetchSemanticsNodes().isNotEmpty()
        }
        rule.onNodeWithTag(CHARACTER_DETAILS).assertIsDisplayed()
        return this
    }

    fun clickBack(timeout: Long = 5_000L): CharacterDetailRobot {
        rule.waitUntil(timeoutMillis = timeout) {
            rule.onAllNodesWithTag(CHARACTER_DETAIL_BACK_BUTTON).fetchSemanticsNodes().isNotEmpty()
        }
        rule.onNodeWithTag(CHARACTER_DETAIL_BACK_BUTTON).performClick()
        return this
    }
}
