package com.rickandmortyapi.characterInfo

import android.content.Context
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.test.platform.app.InstrumentationRegistry
import com.rickandmortyapi.R
import com.rickandmortyapi.characterInfo.ui.characterDetailScreen
import com.rickandmortyapi.characterInfo.ui.viewmodel.CharacterInfoIntent
import com.rickandmortyapi.characterInfo.ui.viewmodel.CharacterInfoState
import com.rickandmortyapi.characterInfo.ui.viewmodel.CharacterInfoViewModel
import com.rickandmortyapi.ui.navigation.Routes
import com.rickandmortyapi.ui.testtags.TestTags.CHARACTER_DETAILS
import com.rickandmortyapi.ui.testtags.TestTags.CHARACTER_DETAIL_BACK_BUTTON
import com.rickandmortyapi.ui.testtags.TestTags.HOME_APP_BAR_TITLE
import com.rickandmortyapi.ui.theme.rickAndMortyTheme
import com.rickandmortyapi.utils.CharactersFakeData
import com.rickandmortyapi.utils.ComposeIdlingResource
import io.mockk.MockKAnnotations
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import kotlinx.coroutines.flow.MutableStateFlow
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.Test

class CharacterInfoTest {
    @get:Rule
    val composeTestRule = createComposeRule()

    private val fakeCharacter = CharactersFakeData.getFakeCharacterInfoEntity()

    private val characterInfoViewModel = mockk<CharacterInfoViewModel>()

    private val composeIdlingResource = ComposeIdlingResource()

    private val context: Context = InstrumentationRegistry.getInstrumentation().targetContext

    @Before
    fun init() {
        composeTestRule.registerIdlingResource(composeIdlingResource)
        MockKAnnotations.init(this, true)

        every { characterInfoViewModel.state } returns MutableStateFlow(CharacterInfoState.InitialState)
        every { characterInfoViewModel.dispatchIntent(CharacterInfoIntent.CharacterInfo) } returns Unit
        every { characterInfoViewModel.createInitialState() } returns CharacterInfoState.InitialState

        every { characterInfoViewModel.dispatchIntent(CharacterInfoIntent.CharacterInfo) } answers {
            composeIdlingResource.isAppIdle(true)
        }

        every { characterInfoViewModel.setCharacterId(any()) } returns Unit
    }

    @After
    fun tearDown() {
        composeTestRule.unregisterIdlingResource(composeIdlingResource)
    }

    @Test
    fun app_bar_should_be_displayed_in_home_screen() {
        composeTestRule.setContent {
            rickAndMortyTheme {
                characterDetailScreen(
                    paddingValues = PaddingValues(0.dp),
                    viewModel = characterInfoViewModel,
                    characterId = 1,

                ) {}
            }
        }

        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag(HOME_APP_BAR_TITLE).assertIsDisplayed()
    }

    @Test
    fun loading_item_should_be_called_when_characters_comic_list_is_loading() {
        composeTestRule.setContent {
            rickAndMortyTheme {
                characterDetailScreen(
                    paddingValues = PaddingValues(0.dp),
                    viewModel = characterInfoViewModel,
                    characterId = fakeCharacter.id,
                ) {}
            }
        }

        composeTestRule.waitForIdle()
        composeTestRule.onAllNodesWithTag(context.getString(R.string.test_tag_loading_item)).assertCountEquals(1)
    }

    @Test
    fun character_info_should_be_shown() {
        every { characterInfoViewModel.state } returns MutableStateFlow(
            CharacterInfoState.CharacterInfoData(characterDetail = fakeCharacter),
        )

        composeTestRule.setContent {
            rickAndMortyTheme {
                characterDetailScreen(
                    paddingValues = PaddingValues(0.dp),
                    viewModel = characterInfoViewModel,
                    characterId = fakeCharacter.id,
                ) {}
            }
        }

        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag(CHARACTER_DETAILS).assertIsDisplayed()
        composeTestRule.onNodeWithContentDescription(context.getString(R.string.content_description_personal_info_block_type_value))
        composeTestRule.onNodeWithContentDescription(context.getString(R.string.content_description_personal_info_block_gender_value))
        composeTestRule.onNodeWithContentDescription(context.getString(R.string.content_description_personal_info_block_status_value))
        composeTestRule.onNodeWithContentDescription(context.getString(R.string.content_description_personal_info_block_species_value))
    }

    @Test
    fun profile_screen_back_button_should_navigate_to_home_screen() {
        val mockNavController = mockk<NavHostController>(relaxed = true)
        val expectedRoute = Routes.HomeScreen.route

        every { characterInfoViewModel.state } returns MutableStateFlow(
            CharacterInfoState.CharacterInfoData(characterDetail = fakeCharacter),
        )

        composeTestRule.setContent {
            rickAndMortyTheme {
                characterDetailScreen(
                    paddingValues = PaddingValues(0.dp),
                    viewModel = characterInfoViewModel,
                    characterId = fakeCharacter.id,
                ) { mockNavController.navigate(Routes.HomeScreen.route) }
            }
        }

        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag(CHARACTER_DETAIL_BACK_BUTTON).performClick()
        verify { mockNavController.navigate(expectedRoute) }
    }
}
