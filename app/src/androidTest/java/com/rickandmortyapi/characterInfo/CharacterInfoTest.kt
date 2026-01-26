package com.rickandmortyapi.characterInfo

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.unit.dp
import androidx.test.platform.app.InstrumentationRegistry
import com.rickandmortyapi.R
import com.rickandmortyapi.characterInfo.ui.characterDetailScreen
import com.rickandmortyapi.characterInfo.ui.viewmodel.CharacterInfoState
import com.rickandmortyapi.ui.testtags.TestTags.CHARACTER_DETAILS
import com.rickandmortyapi.ui.testtags.TestTags.CHARACTER_DETAIL_BACK_BUTTON
import com.rickandmortyapi.ui.testtags.TestTags.HOME_APP_BAR_TITLE
import com.rickandmortyapi.ui.testtags.TestTags.LOADING_ITEM
import com.rickandmortyapi.ui.theme.rickAndMortyTheme
import com.rickandmortyapi.utils.CharactersFakeData
import io.mockk.mockk
import io.mockk.verify
import org.junit.Rule
import org.junit.Test

class CharacterInfoTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    private val fakeCharacter = CharactersFakeData.getFakeCharacterInfoEntity()

    @Test
    fun app_bar_should_be_displayed_in_detail_screen() {
        val uiState = CharacterInfoState.InitialState

        composeTestRule.setContent {
            rickAndMortyTheme {
                characterDetailScreen(
                    paddingValues = PaddingValues(0.dp),
                    uiState = uiState,
                    onBackButtonPressed = {},
                    onRetry = {},
                )
            }
        }

        composeTestRule.waitUntil(timeoutMillis = 5_000) {
            composeTestRule.onAllNodesWithTag(HOME_APP_BAR_TITLE).fetchSemanticsNodes().isNotEmpty()
        }
        composeTestRule.onNodeWithTag(HOME_APP_BAR_TITLE).assertIsDisplayed()
    }

    @Test
    fun loading_item_should_be_shown_when_state_is_loading() {
        val uiState = CharacterInfoState.LoadingState

        composeTestRule.setContent {
            rickAndMortyTheme {
                characterDetailScreen(
                    paddingValues = PaddingValues(0.dp),
                    uiState = uiState,
                    onBackButtonPressed = {},
                    onRetry = {},
                )
            }
        }

        composeTestRule.waitUntil(timeoutMillis = 5_000) {
            composeTestRule.onAllNodesWithTag(LOADING_ITEM).fetchSemanticsNodes().size == 1
        }
        composeTestRule.onAllNodesWithTag(LOADING_ITEM).assertCountEquals(1)
    }

    @Test
    fun character_info_should_be_shown_when_state_has_data() {
        val uiState = CharacterInfoState.CharacterInfoData(characterDetail = fakeCharacter)
        val context = InstrumentationRegistry.getInstrumentation().targetContext

        composeTestRule.setContent {
            rickAndMortyTheme {
                characterDetailScreen(
                    paddingValues = PaddingValues(0.dp),
                    uiState = uiState,
                    onBackButtonPressed = {},
                    onRetry = {},
                )
            }
        }

        composeTestRule.waitUntil(timeoutMillis = 5_000) {
            composeTestRule.onAllNodesWithTag(CHARACTER_DETAILS).fetchSemanticsNodes().isNotEmpty()
        }
        composeTestRule.onNodeWithTag(CHARACTER_DETAILS).assertIsDisplayed()

        composeTestRule
            .onNodeWithContentDescription(context.getString(R.string.content_description_personal_info_block_type_value))
            .assertIsDisplayed()
        composeTestRule
            .onNodeWithContentDescription(context.getString(R.string.content_description_personal_info_block_gender_value))
            .assertIsDisplayed()
        composeTestRule
            .onNodeWithContentDescription(context.getString(R.string.content_description_personal_info_block_status_value))
            .assertIsDisplayed()
        composeTestRule
            .onNodeWithContentDescription(context.getString(R.string.content_description_personal_info_block_species_value))
            .assertIsDisplayed()
    }

    @Test
    fun back_button_should_invoke_onBackButtonPressed_callback() {
        val uiState = CharacterInfoState.CharacterInfoData(characterDetail = fakeCharacter)
        val onBack = mockk<() -> Unit>(relaxed = true)

        composeTestRule.setContent {
            rickAndMortyTheme {
                characterDetailScreen(
                    paddingValues = PaddingValues(0.dp),
                    uiState = uiState,
                    onBackButtonPressed = onBack,
                    onRetry = {},
                )
            }
        }

        composeTestRule.waitUntil(timeoutMillis = 5_000) {
            composeTestRule.onAllNodesWithTag(CHARACTER_DETAIL_BACK_BUTTON).fetchSemanticsNodes().isNotEmpty()
        }
        composeTestRule.onNodeWithTag(CHARACTER_DETAIL_BACK_BUTTON).performClick()

        verify(exactly = 1) { onBack.invoke() }
    }
}
