package com.rickandmortyapi.e2e

import android.content.Context
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.rickandmortyapi.ui.activity.MainActivity
import com.rickandmortyapi.ui.testtags.TestTags.HOME_APP_BAR_TITLE
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class CharacterFlowE2ETest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    private val context: Context = InstrumentationRegistry.getInstrumentation().targetContext

    @Test
    fun when_app_launches_home_screen_should_be_visible() {
        composeTestRule.onNodeWithTag(HOME_APP_BAR_TITLE).assertIsDisplayed()
    }
}
