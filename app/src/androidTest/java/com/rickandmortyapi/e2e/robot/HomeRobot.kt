package com.rickandmortyapi.e2e.robot

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.AndroidComposeTestRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollToIndex
import androidx.test.ext.junit.rules.ActivityScenarioRule
import com.rickandmortyapi.ui.activity.MainActivity
import com.rickandmortyapi.ui.testtags.TestTags.CHARACTER_GRID
import com.rickandmortyapi.ui.testtags.TestTags.CHARACTER_ITEM

class HomeRobot(
    private val rule: AndroidComposeTestRule<ActivityScenarioRule<MainActivity>, MainActivity>,
) {
    fun verifyHomeVisible(timeout: Long = 5_000L): HomeRobot {
        rule.waitUntil(timeoutMillis = timeout) {
            rule.onAllNodesWithTag(CHARACTER_GRID).fetchSemanticsNodes().isNotEmpty()
        }
        rule.onNodeWithTag(CHARACTER_GRID).assertIsDisplayed()
        return this
    }

    fun waitForCharacters(timeout: Long = 10_000L): HomeRobot {
        rule.waitUntil(timeoutMillis = timeout) {
            rule.onAllNodesWithTag(CHARACTER_ITEM).fetchSemanticsNodes().isNotEmpty()
        }
        return this
    }

    fun waitForCharacterAtIndex(index: Int, timeout: Long = 10_000L): HomeRobot {
        rule.waitUntil(timeoutMillis = timeout) {
            rule.onAllNodesWithTag(CHARACTER_ITEM).fetchSemanticsNodes().size > index
        }
        return this
    }

    fun scrollToCharacterAt(index: Int): HomeRobot {
        rule.onNodeWithTag(CHARACTER_GRID).performScrollToIndex(index)
        return this
    }

    fun clickOnCharacterAt(index: Int, timeout: Long = 10_000L): HomeRobot {
        waitForCharacterAtIndex(index, timeout)
        rule.onAllNodesWithTag(CHARACTER_ITEM)[index].performClick()
        return this
    }
}
