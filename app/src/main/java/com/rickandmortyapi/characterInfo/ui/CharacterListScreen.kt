package com.rickandmortyapi.characterInfo.ui

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.sp
import com.rickandmortyapi.R
import com.rickandmortyapi.ui.common.homeAppBar
import com.rickandmortyapi.ui.navigation.DEFAULT_CHARACTER_ID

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
    characterId: Int,
    paddingValues: PaddingValues,
    onBackButtonPressed: () -> Unit,
) {
    Text(
        fontSize = 18.sp,
        text = "Character id $characterId",
    )
}
