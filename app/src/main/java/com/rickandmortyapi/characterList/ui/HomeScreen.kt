package com.rickandmortyapi.characterList.ui

import android.annotation.SuppressLint
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import androidx.paging.LoadState
import androidx.paging.PagingData
import androidx.paging.compose.collectAsLazyPagingItems
import coil.compose.SubcomposeAsyncImage
import coil.request.ImageRequest
import com.rickandmortyapi.R
import com.rickandmortyapi.characterList.domain.entity.CharacterResultsEntity
import com.rickandmortyapi.characterList.ui.viewModel.CharactersListViewModel
import com.rickandmortyapi.characterList.ui.viewModel.HomeIntent
import com.rickandmortyapi.characterList.ui.viewModel.HomeState
import com.rickandmortyapi.ui.common.homeAppBar
import com.rickandmortyapi.ui.common.loadingItem
import com.rickandmortyapi.ui.navigation.Routes
import com.rickandmortyapi.ui.testtags.TestTags.CHARACTER_GRID
import com.rickandmortyapi.ui.testtags.TestTags.CHARACTER_ITEM
import com.rickandmortyapi.ui.testtags.TestTags.CHARACTER_NAME
import com.rickandmortyapi.ui.testtags.TestTags.CHARACTER_STATUS
import com.rickandmortyapi.ui.theme.PurpleGrey40
import com.rickandmortyapi.ui.theme.rickAndMortyTheme
import kotlinx.coroutines.flow.flowOf

@SuppressLint("ComposableNaming")
@Composable
fun homeRoute(
    navigationController: NavHostController,
    viewModel: CharactersListViewModel = hiltViewModel(),
) {
    LaunchedEffect(Unit) {
        viewModel.dispatchIntent(HomeIntent.AllCharacters)
    }

    val uiState = viewModel.state.collectAsStateWithLifecycle()

    homeScreen(
        uiState = uiState.value,
        onCharacterClicked = { id ->
            navigationController.navigate(Routes.CharacterInfo.createRoute(id)) {
                launchSingleTop = true
            }
        },
    )
}

@SuppressLint("ComposableNaming")
@Composable
fun homeScreen(
    uiState: HomeState,
    onCharacterClicked: (Int) -> Unit,
) {
    Scaffold(
        topBar = {
            homeAppBar(
                title = stringResource(R.string.app_name),
                modifier = Modifier,
                contextualActions = {},
            )
        },
        content = { innerPadding ->
            characterItemsList(
                paddingValues = innerPadding,
                uiState = uiState,
                onCharacterClicked = onCharacterClicked,
            )
        },
    )
}

@SuppressLint("ComposableNaming")
@Composable
fun characterItemsList(
    uiState: HomeState,
    paddingValues: PaddingValues,
    onCharacterClicked: (Int) -> Unit,
) {
    when (uiState) {
        is HomeState.InitialState -> Unit
        is HomeState.CharactersListData -> {
            val characterItems =
                uiState.characters.collectAsLazyPagingItems()
            when (val refreshState = characterItems.loadState.refresh) {
                is LoadState.Loading -> {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(top = paddingValues.calculateTopPadding()),
                        contentAlignment = Alignment.Center,
                    ) {
                        loadingItem()
                    }
                    return
                }

                is LoadState.Error -> {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(top = paddingValues.calculateTopPadding()),
                        contentAlignment = Alignment.Center,
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(text = refreshState.error.message ?: "Error loading characters")
                            Button(onClick = { characterItems.retry() }) {
                                Text("Retry")
                            }
                        }
                    }
                    return
                }

                else -> LazyVerticalGrid(
                    modifier = Modifier
                        .fillMaxWidth()
                        .fillMaxHeight()
                        .padding(top = paddingValues.calculateTopPadding())
                        .background(color = PurpleGrey40)
                        .testTag(CHARACTER_GRID),
                    columns = GridCells.Fixed(2),
                    verticalArrangement = Arrangement.spacedBy(2.dp),
                ) {
                    items(characterItems.itemCount) { itemIndex ->
                        val item = characterItems[itemIndex]
                        if (item != null) {
                            characterItem(character = item) { id ->
                                onCharacterClicked(id)
                            }
                        } else {
                            loadingItem()
                        }
                    }

                    when (val appendState = characterItems.loadState.append) {
                        is LoadState.Loading -> {
                            item(span = { GridItemSpan(maxLineSpan) }) {
                                loadingItem()
                            }
                        }

                        is LoadState.Error -> {
                            item(span = { GridItemSpan(maxLineSpan) }) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(16.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                ) {
                                    Text(text = appendState.error.message ?: "Error loading more")
                                    Button(onClick = { characterItems.retry() }) {
                                        Text("Retry")
                                    }
                                }
                            }
                        }

                        else -> Unit
                    }
                }
            }
        }
    }
}

@SuppressLint("ComposableNaming")
@Composable
fun characterItem(
    character: CharacterResultsEntity,
    onCharacterClicked: (id: Int) -> Unit,
) {
    Card(
        elevation = CardDefaults.cardElevation(defaultElevation = 20.dp),
        border = BorderStroke(2.dp, Color.DarkGray),
        modifier = Modifier
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .clip(RoundedCornerShape(10.dp))
            .height(200.dp)
            .fillMaxWidth()
            .clickable {
                onCharacterClicked(character.id)
            }
            .testTag(CHARACTER_ITEM),
    ) {
        ConstraintLayout {
            val (
                name, species, status, photo, spacerTop, spacerStart,
                spacerBottom, spacerEnd,
            ) = createRefs()

            SubcomposeAsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(character.image)
                    .crossfade(true)
                    .build(),
                contentDescription = "Avatar",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .constrainAs(photo) {
                        top.linkTo(parent.top)
                        bottom.linkTo(parent.bottom)
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                    },
                loading = {
                    Image(
                        painter = painterResource(R.drawable.item_place_holder),
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize(),
                    )
                },
                error = {
                    Image(
                        painter = painterResource(R.drawable.item_place_holder_error),
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize(),
                    )
                },
            )

            Spacer(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .constrainAs(spacerTop) {
                        top.linkTo(parent.top)
                    },
            )

            Spacer(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .constrainAs(spacerBottom) {
                        bottom.linkTo(parent.bottom)
                    },
            )

            Spacer(
                modifier = Modifier
                    .fillMaxHeight()
                    .width(6.dp)
                    .constrainAs(spacerStart) {
                        start.linkTo(parent.start)
                    },
            )

            Spacer(
                modifier = Modifier
                    .fillMaxHeight()
                    .width(6.dp)
                    .constrainAs(spacerEnd) {
                        end.linkTo(parent.end)
                    },
            )

            Text(
                text = character.name,
                color = Color.White,
                fontSize = 10.sp,
                modifier = Modifier
                    .background(Color.DarkGray, RoundedCornerShape(4.dp))
                    .border(1.dp, Color.LightGray, RoundedCornerShape(4.dp))
                    .padding(top = 1.dp, start = 3.dp, bottom = 1.dp, end = 3.dp)
                    .constrainAs(name) {
                        top.linkTo(spacerTop.bottom)
                        start.linkTo(spacerStart.end)
                    }
                    .testTag(CHARACTER_NAME),
            )
            Text(
                text = character.status,
                color = Color.White,
                fontSize = 10.sp,
                modifier = Modifier
                    .background(Color.DarkGray, RoundedCornerShape(4.dp))
                    .border(1.dp, Color.LightGray, RoundedCornerShape(4.dp))
                    .padding(top = 1.dp, start = 3.dp, bottom = 1.dp, end = 3.dp)
                    .constrainAs(status) {
                        bottom.linkTo(spacerBottom.top)
                        start.linkTo(spacerStart.end)
                    }
                    .testTag(CHARACTER_STATUS),
            )

            Text(
                text = character.species,
                color = Color.White,
                fontSize = 10.sp,
                modifier = Modifier
                    .background(Color.DarkGray, RoundedCornerShape(4.dp))
                    .border(1.dp, Color.LightGray, RoundedCornerShape(4.dp))
                    .padding(top = 1.dp, start = 3.dp, bottom = 1.dp, end = 3.dp)
                    .constrainAs(species) {
                        end.linkTo(spacerEnd.start)
                        bottom.linkTo(spacerBottom.top)
                    },
            )
        }
    }
}

@SuppressLint("ComposableNaming")
@Preview(showBackground = true)
@Composable
fun homeRoutePreview() {
    val fakeCharacters = listOf(
        CharacterResultsEntity(
            id = 1,
            name = "Rick Sanchez",
            species = "Human",
            status = "Alive",
            image = "https://rickandmortyapi.com/api/character/avatar/20.jpeg",
        ),
        CharacterResultsEntity(
            id = 2,
            name = "Morty Smith",
            species = "Human",
            status = "Alive",
            image = "https://rickandmortyapi.com/api/character/avatar/20.jpeg",
        ),
    )

    val fakeState = HomeState.CharactersListData(
        characters = flowOf(PagingData.from(fakeCharacters)),
    )

    rickAndMortyTheme {
        homeScreen(
            uiState = fakeState,
            onCharacterClicked = {},
        )
    }
}
