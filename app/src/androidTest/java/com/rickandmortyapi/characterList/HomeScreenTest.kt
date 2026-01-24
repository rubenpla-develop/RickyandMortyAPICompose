package com.rickandmortyapi.characterList

import android.content.Context
import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.navigation.NavHostController
import androidx.test.core.app.ApplicationProvider
import androidx.test.platform.app.InstrumentationRegistry
import com.rickandmortyapi.R
import com.rickandmortyapi.characterList.ui.homeRoute
import com.rickandmortyapi.characterList.ui.viewModel.CharactersListViewModel
import com.rickandmortyapi.characterList.ui.viewModel.HomeIntent
import com.rickandmortyapi.characterList.ui.viewModel.HomeState
import com.rickandmortyapi.ui.navigation.Routes
import com.rickandmortyapi.ui.testtags.TestTags.CHARACTER_GRID
import com.rickandmortyapi.ui.testtags.TestTags.CHARACTER_ITEM
import com.rickandmortyapi.ui.testtags.TestTags.HOME_APP_BAR_TITLE
import com.rickandmortyapi.ui.theme.rickAndMortyTheme
import com.rickandmortyapi.utils.CharactersFakeData
import com.rickandmortyapi.utils.ComposeIdlingResource
import io.mockk.MockKAnnotations
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.flowOn
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.Test

class HomeScreenTest {
    @get:Rule
    val composeTestRule = createComposeRule()

    private val characterListViewModel = mockk<CharactersListViewModel>()

    private val composeIdlingResource = ComposeIdlingResource()

    private val context: Context = InstrumentationRegistry.getInstrumentation().targetContext

    @Before
    fun init() {
        composeTestRule.registerIdlingResource(composeIdlingResource)
        MockKAnnotations.init(this, true)

        every { characterListViewModel.dispatchIntent(HomeIntent.AllCharacters) } returns Unit
        every { characterListViewModel.createInitialState() } returns HomeState.InitialState

        every { characterListViewModel.dispatchIntent(HomeIntent.AllCharacters) } answers {
            composeIdlingResource.isAppIdle(true)
        }
    }

    @After
    fun tearDown() {
        composeTestRule.unregisterIdlingResource(composeIdlingResource)
    }

    @Test
    fun app_bar_should_be_displayed_in_home_screen() {
        val navController = NavHostController(ApplicationProvider.getApplicationContext())

        every { characterListViewModel.state } returns MutableStateFlow(HomeState.InitialState)

        composeTestRule.setContent {
            rickAndMortyTheme {
                homeRoute(
                    navigationController = navController,
                    viewModel = characterListViewModel,
                )
            }
        }

        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag(HOME_APP_BAR_TITLE).assertIsDisplayed()
    }

    @Test
    fun loading_items_should_be_called_when_characters_list_is_loading() {
        val mockNavController = mockk<NavHostController>(relaxed = true)
        val fakePagingItems = CharactersFakeData.getFakeLoadingPagingItems()

        every { characterListViewModel.state } returns MutableStateFlow(
            HomeState.CharactersListData(characters = fakePagingItems),
        )

        composeTestRule.setContent {
            rickAndMortyTheme {
                homeRoute(
                    navigationController = mockNavController,
                    viewModel = characterListViewModel,
                )
            }
        }

        composeTestRule.waitForIdle()
        composeTestRule.onAllNodesWithTag(context.getString(R.string.test_tag_loading_item)).assertCountEquals(2)
    }

    @Test
    fun characters_list_should_be_shown_on_vertical_grid() {
        val mockNavController = mockk<NavHostController>(relaxed = true)
        val fakePagingData = CharactersFakeData.getFakePagingData().flowOn(Dispatchers.IO)

        every { characterListViewModel.state } returns MutableStateFlow(
            HomeState.CharactersListData(characters = fakePagingData),
        )

        composeTestRule.setContent {
            rickAndMortyTheme {
                homeRoute(
                    navigationController = mockNavController,
                    viewModel = characterListViewModel,
                )
            }
        }

        every { characterListViewModel.state } returns MutableStateFlow(
            HomeState.CharactersListData(characters = fakePagingData),
        )

        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag(CHARACTER_GRID).assertIsDisplayed()
    }

    @Test
    fun character_item_should_show_all_character_data() {
        val mockNavController = mockk<NavHostController>(relaxed = true)

        val fakeCharacter = CharactersFakeData.getFakeCharacterItem()
        val fakePagingData =
            CharactersFakeData.getFakePagingDataWithSingleCharacter(fakeCharacter)
                .flowOn(Dispatchers.IO)

        every { characterListViewModel.state } returns MutableStateFlow(
            HomeState.CharactersListData(characters = fakePagingData),
        )

        composeTestRule.setContent {
            rickAndMortyTheme {
                homeRoute(
                    navigationController = mockNavController,
                    viewModel = characterListViewModel,
                )
            }
        }

        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag(CHARACTER_ITEM).assertIsDisplayed()
    }

    @Test
    fun character_item_clicked_should_navigate_to_profile_screen() {
        val mockNavController = mockk<NavHostController>(relaxed = true)
        val fakeCharacter = CharactersFakeData.getFakeCharacterItem()
        val fakePagingData = CharactersFakeData.getFakePagingDataWithSingleCharacter(fakeCharacter)
            .flowOn(Dispatchers.IO)
        val expectedRoute = Routes.CharacterInfo.createRoute(fakeCharacter.id)

        every { characterListViewModel.state } returns MutableStateFlow(
            HomeState.CharactersListData(characters = fakePagingData),
        )

        composeTestRule.setContent {
            rickAndMortyTheme {
                homeRoute(
                    navigationController = mockNavController,
                    viewModel = characterListViewModel,
                )
            }
        }

        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag(CHARACTER_ITEM).performClick()
        verify { mockNavController.navigate(expectedRoute) }
    }
}
