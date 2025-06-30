package com.rickandmortyapi.e2e.robot

import android.content.Context
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.AndroidComposeTestRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollToIndex
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.platform.app.InstrumentationRegistry
import com.rickandmortyapi.R
import com.rickandmortyapi.ui.activity.MainActivity

class HomeRobot(
    private val rule: AndroidComposeTestRule<ActivityScenarioRule<MainActivity>, MainActivity>,
) {
    private val context: Context = InstrumentationRegistry.getInstrumentation().targetContext

    fun waitForCharacters(timeout: Long = 2000L): HomeRobot {
        rule.waitUntil(timeoutMillis = timeout) {
            rule.onAllNodesWithTag(context.getString(R.string.test_tag_character_item)).fetchSemanticsNodes().isNotEmpty()
        }
        return this
    }

    fun clickOnCharacterAt(index: Int): HomeRobot {
        rule.onAllNodesWithTag(context.getString(R.string.test_tag_character_item))[index].performClick()
        return this
    }

    fun verifyHomeVisible(): HomeRobot {
        rule.onNodeWithTag(context.getString(R.string.test_tag_character_grid)).assertIsDisplayed()
        return this
    }

    fun scrollToCharacterAt(index: Int): HomeRobot {
        rule.onNodeWithTag(context.getString(R.string.test_tag_character_grid))
            .performScrollToIndex(index)
        return this
    }

    fun waitForCharacterAtIndex(index: Int, timeout: Long = 2000L): HomeRobot {
        rule.waitUntil(timeoutMillis = timeout) {
            rule.onAllNodesWithTag(context.getString(R.string.test_tag_character_item)).fetchSemanticsNodes().size > index
        }
        return this
    }
}
