package com.rickandmortyapi.ui.common

import android.annotation.SuppressLint
import android.widget.Toast
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import com.rickandmortyapi.R
import com.rickandmortyapi.ui.theme.PinkA400
import com.rickandmortyapi.ui.theme.White

@SuppressLint("ComposableNaming")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun homeAppBar(title: String, contextualActions: () -> Unit, modifier: Modifier) {
    val context = LocalContext.current
    TopAppBar(
        title = {
            Text(
                text = title,
                modifier = Modifier.testTag(
                    stringResource(R.string.HomeAppBarTitle),
                ),
            )
        },
        actions = {
            IconButton(
                onClick = {
                    Toast.makeText(context, "Contextual Actions click", Toast.LENGTH_SHORT).show()
                    contextualActions()
                },
                modifier = Modifier.testTag(stringResource(R.string.HomeAppBarFilterButton)),
            ) {
                Icon(
                    imageVector = Icons.Filled.FilterList,
                    contentDescription = "Filter",
                    tint = White,
                )
            }
        },
        modifier = modifier.testTag(stringResource(R.string.HomeAppBar)),
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = PinkA400,
            titleContentColor = White,
        ),
    )
}
