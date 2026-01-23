package com.rickandmortyapi.characterList.ui.viewModel

import androidx.lifecycle.viewModelScope
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.cachedIn
import com.rickandmortyapi.characterList.domain.CharactersSource
import com.rickandmortyapi.remote.ApiConstants
import com.rickandmortyapi.ui.base.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class CharactersListViewModel @Inject constructor(
    private val charactersSourceFactory: () -> CharactersSource,
) :
    BaseViewModel<HomeIntent, HomeAction, HomeState>() {

    val characters = Pager(
        config = PagingConfig(
            pageSize = ApiConstants.PAGE_SIZE,
            initialLoadSize = ApiConstants.PAGE_SIZE * 2,
            prefetchDistance = ApiConstants.PAGE_SIZE,
            enablePlaceholders = false,
        ),
    ) {
        charactersSourceFactory()
    }.flow
        .cachedIn(viewModelScope)

    override fun createInitialState(): HomeState = HomeState.InitialState

    override fun handleAction(action: HomeAction) {
        when (action) {
            is HomeAction.GetAllCharacters -> getAllCharacters()
            else -> {}
        }
    }

    override fun mapIntentToAction(intent: HomeIntent): HomeAction {
        return when (intent) {
            is HomeIntent.AllCharacters -> HomeAction.GetAllCharacters
            else -> HomeAction.GetAllCharacters
        }
    }

    private fun getAllCharacters() {
        setState(HomeState.CharactersListData(characters = characters))
    }
}
