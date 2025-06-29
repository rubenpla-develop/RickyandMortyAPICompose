package com.rickandmortyapi.characterList.ui.viewModel

import com.rickandmortyapi.ui.base.ViewAction

sealed class HomeAction : ViewAction {
    data object GetAllCharacters : HomeAction()
    data object GetFilteredCharacters : HomeAction()
}
