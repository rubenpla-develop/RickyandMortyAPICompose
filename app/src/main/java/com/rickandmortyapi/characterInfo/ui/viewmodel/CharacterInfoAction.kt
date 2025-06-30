package com.rickandmortyapi.characterInfo.ui.viewmodel

import com.rickandmortyapi.ui.base.ViewAction

sealed class CharacterInfoAction : ViewAction {
    data object GetCharacterInfo : CharacterInfoAction()
}
