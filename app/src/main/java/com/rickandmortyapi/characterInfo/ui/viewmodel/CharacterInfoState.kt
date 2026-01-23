package com.rickandmortyapi.characterInfo.ui.viewmodel

import com.rickandmortyapi.characterInfo.domain.entity.CharacterInfoEntity
import com.rickandmortyapi.ui.base.ViewState

sealed class CharacterInfoState : ViewState {

    data object InitialState : CharacterInfoState()
    data object LoadingState : CharacterInfoState()
    data class CharacterInfoData(val characterDetail: CharacterInfoEntity?) : CharacterInfoState()
    data class ErrorState(val message: String) : CharacterInfoState()
}
