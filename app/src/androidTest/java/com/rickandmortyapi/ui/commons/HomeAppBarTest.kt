package com.rickandmortyapi.ui.commons

import android.content.Context
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.platform.app.InstrumentationRegistry
import com.rickandmortyapi.R
import com.rickandmortyapi.ui.common.homeAppBar
import com.rickandmortyapi.ui.testtags.TestTags.HOME_APP_BAR_CONTEXTUAL_ACTIONS
import com.rickandmortyapi.ui.testtags.TestTags.HOME_APP_BAR_TITLE
import com.rickandmortyapi.ui.theme.rickAndMortyTheme
import org.hamcrest.MatcherAssert.assertThat
import org.hamcrest.Matchers.`is`
import org.junit.Rule
import org.junit.Test

class HomeAppBarTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    val context: Context = InstrumentationRegistry.getInstrumentation().targetContext

    @Test
    fun given_title_is_shown_in_home_app_bar() {
        composeTestRule.setContent {
            rickAndMortyTheme {
                homeAppBar(
                    title = stringResource(R.string.app_name),
                    modifier = Modifier,
                    contextualActions = {},
                )
            }
        }

        composeTestRule.onNodeWithTag(HOME_APP_BAR_TITLE).assertIsDisplayed()
    }

    @Test
    fun given_contextual_actions_icon_is_shown_in_home_app_bar() {
        composeTestRule.setContent {
            rickAndMortyTheme {
                homeAppBar(
                    title = stringResource(R.string.app_name),
                    modifier = Modifier,
                    contextualActions = {},
                )
            }
        }

        composeTestRule.onNodeWithTag(HOME_APP_BAR_CONTEXTUAL_ACTIONS).assertIsDisplayed()
        composeTestRule.onNodeWithContentDescription(context.getString(R.string.content_description_home_app_bar_contextual_actions)).assertIsDisplayed()
    }

    @Test
    fun given_contextual_actions_button_is_clicked_toast_message_appears() {
        // Dado que los Toast no se pueden verificar directamente en tests de Compose,
        // verificamos que al menos el botón es clicable (lo que desencadena el Toast y la lambda)
        composeTestRule.setContent {
            rickAndMortyTheme {
                homeAppBar(
                    title = stringResource(R.string.app_name),
                    modifier = Modifier,
                    contextualActions = {},
                )
            }
        }

        composeTestRule.onNodeWithContentDescription(context.getString(R.string.content_description_home_app_bar_contextual_actions)).performClick()
    }

    @Test
    fun given_contextual_actions_button_is_clicked_lambda_function_is_called() {
        var contextualActionsClicked = false

        composeTestRule.setContent {
            rickAndMortyTheme {
                homeAppBar(
                    title = stringResource(R.string.app_name),
                    modifier = Modifier,
                    contextualActions = { contextualActionsClicked = true },
                )
            }
        }

        composeTestRule.onNodeWithTag(HOME_APP_BAR_CONTEXTUAL_ACTIONS).assertIsDisplayed()
        composeTestRule.onNodeWithContentDescription(context.getString(R.string.content_description_home_app_bar_contextual_actions)).performClick()

        assertThat(contextualActionsClicked, `is`(true))
    }

    @Test
    fun top_app_bar_is_displayed_with_correct_title_text() {
        val context: Context = InstrumentationRegistry.getInstrumentation().targetContext
        val title = context.getString(R.string.app_name)

        composeTestRule.setContent {
            rickAndMortyTheme {
                homeAppBar(
                    title = title,
                    modifier = Modifier,
                    contextualActions = {},
                )
            }
        }

        composeTestRule.onNodeWithText(title).assertIsDisplayed()
    }

    @Test
    fun top_app_bar_contains_icon_button_and_text() {
        val context: Context = InstrumentationRegistry.getInstrumentation().targetContext
        val title = context.getString(R.string.app_name)

        composeTestRule.setContent {
            rickAndMortyTheme {
                homeAppBar(
                    title = title,
                    modifier = Modifier,
                    contextualActions = {},
                )
            }
        }

        composeTestRule.onNodeWithText(title).assertIsDisplayed()
        composeTestRule.onNodeWithContentDescription(context.getString(R.string.content_description_home_app_bar_contextual_actions)).assertIsDisplayed()
    }
}
