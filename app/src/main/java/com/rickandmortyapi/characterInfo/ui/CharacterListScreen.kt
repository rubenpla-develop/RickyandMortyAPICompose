package com.rickandmortyapi.characterInfo.ui

import android.annotation.SuppressLint
import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.State
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.hilt.navigation.compose.hiltViewModel
import com.rickandmortyapi.R
import com.rickandmortyapi.characterInfo.domain.entity.CharacterInfoEntity
import com.rickandmortyapi.characterInfo.ui.compose.mainHeader
import com.rickandmortyapi.characterInfo.ui.viewmodel.CharacterInfoIntent
import com.rickandmortyapi.characterInfo.ui.viewmodel.CharacterInfoState
import com.rickandmortyapi.characterInfo.ui.viewmodel.CharacterInfoViewModel
import com.rickandmortyapi.ui.common.homeAppBar
import com.rickandmortyapi.ui.common.loadingItem
import com.rickandmortyapi.ui.navigation.DEFAULT_CHARACTER_ID
import com.rickandmortyapi.ui.theme.PinkA400
import com.rickandmortyapi.ui.theme.White

@SuppressLint("ComposableNaming")
@Composable
fun characterInfoScreen(
    characterId: Int?,
    onBackButtonPressed: () -> Unit,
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
                characterId = characterId ?: DEFAULT_CHARACTER_ID,
                onBackButtonPressed = onBackButtonPressed,
                paddingValues = innerPadding,
            )
        },
    )
}

@SuppressLint("ComposableNaming")
@Composable
fun characterDetailScreen(
    paddingValues: PaddingValues,
    viewModel: CharacterInfoViewModel = hiltViewModel(),
    characterId: Int,
    onBackButtonPressed: () -> Unit,
) {
    LaunchedEffect(Unit) {
        viewModel.setCharacterId(characterId)
        viewModel.dispatchIntent(CharacterInfoIntent.CharacterInfo)
    }

    val uiState = viewModel.state.collectAsState()

    when (uiState.value) {
        is CharacterInfoState.InitialState -> {
            Log.i("CharacterDetail", "InitialState")
            loadingItem()
        }

        is CharacterInfoState.LoadingState -> {
            Log.i("CharacterDetail", "LoadingState")
        }

        is CharacterInfoState.CharacterInfoData -> {
            drawCharacterInfo(
                paddingValues,
                onBackButtonPressed,
                uiState,
            )
        }
    }
}

@SuppressLint("ComposableNaming")
@Composable
private fun drawCharacterInfo(
    paddingValues: PaddingValues,
    onBackButtonPressed: () -> Unit,
    uiState: State<CharacterInfoState>,
) {
    Log.i("CharacterDetail", "Get character detail State")
    val characterDetail =
        (uiState.value as CharacterInfoState.CharacterInfoData).characterDetail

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
    val scrollState = rememberScrollState()

    ConstraintLayout(modifier = Modifier.verticalScroll(scrollState)) {
        val (characterDetailsView, backButton, comicListBlock) = createRefs()

        Column(
            modifier = Modifier
                .background(color = Color.White)
                .wrapContentHeight()
                .padding(top = paddingValues.calculateTopPadding())
                .constrainAs(characterDetailsView) {
                    top.linkTo(parent.top)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                }
                .testTag("profileCharacterDetails"),
        ) {
            mainHeader(characterDetail)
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
                .testTag("profileBackButton"),
        ) {
            Icon(
                imageVector = Icons.Filled.ArrowBack,
                contentDescription = "Back Button",
                tint = White,
            )
        }
    }
}
