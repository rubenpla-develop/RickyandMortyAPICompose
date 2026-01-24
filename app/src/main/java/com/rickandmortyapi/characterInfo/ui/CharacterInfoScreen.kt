package com.rickandmortyapi.characterInfo.ui

import android.annotation.SuppressLint
import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import com.rickandmortyapi.R
import com.rickandmortyapi.characterInfo.domain.entity.CharacterInfoEntity
import com.rickandmortyapi.characterInfo.ui.compose.mainHeader
import com.rickandmortyapi.characterInfo.ui.compose.personalInfoBlock
import com.rickandmortyapi.characterInfo.ui.viewmodel.CharacterInfoIntent
import com.rickandmortyapi.characterInfo.ui.viewmodel.CharacterInfoState
import com.rickandmortyapi.characterInfo.ui.viewmodel.CharacterInfoViewModel
import com.rickandmortyapi.ui.common.homeAppBar
import com.rickandmortyapi.ui.common.loadingItem
import com.rickandmortyapi.ui.navigation.Routes
import com.rickandmortyapi.ui.testtags.TestTags.CHARACTER_DETAILS
import com.rickandmortyapi.ui.testtags.TestTags.CHARACTER_DETAIL_BACK_BUTTON
import com.rickandmortyapi.ui.theme.PinkA400
import com.rickandmortyapi.ui.theme.White

@SuppressLint("ComposableNaming")
@Composable
fun characterInfoRoute(
    characterId: Int,
    navController: NavHostController,
    viewModel: CharacterInfoViewModel = hiltViewModel(),
) {
    LaunchedEffect(characterId) {
        viewModel.setCharacterId(characterId)
        viewModel.dispatchIntent(CharacterInfoIntent.CharacterInfo)
    }

    val uiState = viewModel.state.collectAsStateWithLifecycle()

    characterInfoScreen(
        uiState = uiState.value,
        onBackButtonPressed = {
            if (!navController.popBackStack()) {
                navController.navigate(Routes.HomeScreen.route) {
                    popUpTo(Routes.HomeScreen.route) { inclusive = true }
                    launchSingleTop = true
                }
            }
        },
        onRetry = {
            viewModel.setCharacterId(characterId)
            viewModel.dispatchIntent(CharacterInfoIntent.CharacterInfo)
        },
    )
}

@SuppressLint("ComposableNaming")
@Composable
fun characterInfoScreen(
    uiState: CharacterInfoState,
    onBackButtonPressed: () -> Unit,
    onRetry: () -> Unit,
) {
    Scaffold(
        topBar = {
            homeAppBar(
                title = stringResource(R.string.character_info_screen_title),
                modifier = Modifier,
                contextualActions = {},
            )
        },
        content = { innerPadding ->
            characterDetailScreen(
                uiState = uiState,
                onBackButtonPressed = onBackButtonPressed,
                paddingValues = innerPadding,
                onRetry = onRetry,
            )
        },
    )
}

@SuppressLint("ComposableNaming")
@Composable
fun characterDetailScreen(
    paddingValues: PaddingValues,
    uiState: CharacterInfoState,
    onBackButtonPressed: () -> Unit,
    onRetry: () -> Unit,
) {
    when (uiState) {
        is CharacterInfoState.InitialState -> Unit

        is CharacterInfoState.LoadingState -> {
            loadingItem()
        }

        is CharacterInfoState.CharacterInfoData -> {
            val characterDetail = uiState.characterDetail

            drawCharacterInfo(
                paddingValues,
                onBackButtonPressed,
                characterDetail,
            )
        }

        is CharacterInfoState.ErrorState -> {
            Log.e("CharacterDetail", "ErrorState")
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(text = uiState.message)
                    Spacer(Modifier.height(12.dp))
                    Button(
                        onClick = {
                            onRetry()
                        },
                    ) {
                        Text("Retry")
                    }
                }
            }
        }
    }
}

@SuppressLint("ComposableNaming")
@Composable
private fun drawCharacterInfo(
    paddingValues: PaddingValues,
    onBackButtonPressed: () -> Unit,
    characterDetail: CharacterInfoEntity?,
) {
    Log.i("CharacterDetail", "Get character detail State")

    characterDetails(
        characterDetail,
        onBackButtonPressed = onBackButtonPressed,
        paddingValues = paddingValues,
    )
}

@SuppressLint("ComposableNaming")
@Composable
fun characterDetails(
    characterDetail: CharacterInfoEntity?,
    paddingValues: PaddingValues,
    onBackButtonPressed: () -> Unit,
) {
    val context = LocalContext.current
    val scrollState = rememberScrollState()

    ConstraintLayout(modifier = Modifier.verticalScroll(scrollState)) {
        val (characterDetailsView, backButton) = createRefs()

        Column(
            modifier = Modifier.semantics {
                contentDescription = context.getString(R.string.content_description_character_details_screen)
            }
                .background(color = Color.White)
                .wrapContentHeight()
                .padding(top = paddingValues.calculateTopPadding())
                .constrainAs(characterDetailsView) {
                    top.linkTo(parent.top)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                }
                .testTag(CHARACTER_DETAILS),
        ) {
            mainHeader(characterDetail)
            personalInfoBlock(characterDetail)
        }

        IconButton(
            onClick = { onBackButtonPressed() },
            modifier = Modifier
                .background(PinkA400, shape = CircleShape)
                .border(1.dp, White, shape = CircleShape)
                .size(48.dp)
                .constrainAs(backButton) {
                    start.linkTo(parent.start, margin = 16.dp)
                    top.linkTo(characterDetailsView.top, margin = 128.dp)
                }
                .testTag(CHARACTER_DETAIL_BACK_BUTTON),
        ) {
            Icon(
                imageVector = Icons.Filled.ArrowBack,
                contentDescription = context.getString(R.string.content_description_character_details_screen_back_button),
                tint = White,
            )
        }
    }
}

@SuppressLint("ComposableNaming")
@Preview(showBackground = true)
@Composable
fun characterInfoPreviewLoading() {
    characterInfoScreen(
        uiState = CharacterInfoState.LoadingState,
        onBackButtonPressed = {},
        onRetry = {},
    )
}

@SuppressLint("ComposableNaming")
@Preview(showBackground = true)
@Composable
fun characterInfoPreviewError() {
    characterInfoScreen(
        uiState = CharacterInfoState.ErrorState("Network error"),
        onBackButtonPressed = {},
        onRetry = {},
    )
}

@SuppressLint("ComposableNaming")
@Preview(showBackground = true)
@Composable
fun characterInfoPreview() {
    drawCharacterInfo(
        paddingValues = PaddingValues(0.dp),
        onBackButtonPressed = {},
        CharacterInfoEntity(
            id = 123,
            type = "Experiment",
            gender = "Male",
            name = "Ruben",
            status = "Alive",
            species = "Human",
            origin = "Hearth",
            location = "hearth",
            image = "https://rickandmortyapi.com/api/character/avatar/20.jpeg",
        ),
    )
}
