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
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import com.rickandmortyapi.R
import com.rickandmortyapi.ui.testtags.TestTags.HOME_APP_BAR
import com.rickandmortyapi.ui.testtags.TestTags.HOME_APP_BAR_CONTEXTUAL_ACTIONS
import com.rickandmortyapi.ui.testtags.TestTags.HOME_APP_BAR_TITLE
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
                    HOME_APP_BAR_TITLE,
                ),
            )
        },
        actions = {
            val description = context.getString(R.string.content_description_home_app_bar_title)
            IconButton(
                onClick = {
                    Toast.makeText(context, "Contextual Actions click", Toast.LENGTH_SHORT).show()
                    contextualActions()
                },
                modifier = Modifier.semantics {
                    contentDescription = description
                }.testTag(HOME_APP_BAR_CONTEXTUAL_ACTIONS),
            ) {
                Icon(
                    imageVector = Icons.Filled.FilterList,
                    contentDescription = stringResource(R.string.content_description_home_app_bar_contextual_actions),
                    tint = White,
                )
            }
        },
        modifier = modifier.testTag(HOME_APP_BAR),
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = PinkA400,
            titleContentColor = White,
        ),
    )
}
