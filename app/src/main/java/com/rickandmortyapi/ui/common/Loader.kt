package com.rickandmortyapi.ui.common

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.rickandmortyapi.ui.testtags.TestTags.LOADING_ITEM
import com.rickandmortyapi.ui.theme.PinkA400

@SuppressLint("ComposableNaming")
@Composable
fun loadingItem() {
    CircularProgressIndicator(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .wrapContentSize(Alignment.Center)
            .testTag(
                LOADING_ITEM,
            ),
        color = PinkA400,
    )
}
