package com.rickandmortyapi.characterList.ui.viewModel

import androidx.paging.PagingData
import com.rickandmortyapi.characterList.domain.entity.CharacterResultsEntity
import com.rickandmortyapi.ui.base.ViewState
import kotlinx.coroutines.flow.Flow

sealed class HomeState : ViewState {

    data object InitialState : HomeState()
    data class CharactersListData(val characters: Flow<PagingData<CharacterResultsEntity>>) : HomeState()
}
