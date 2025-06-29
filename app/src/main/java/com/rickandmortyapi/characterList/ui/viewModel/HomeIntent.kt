package com.rickandmortyapi.characterList.ui.viewModel

import com.rickandmortyapi.ui.base.ViewIntent

sealed class HomeIntent : ViewIntent {
    data object AllCharacters : HomeIntent()
    data object GetFilteredCharacters : HomeIntent()
}
