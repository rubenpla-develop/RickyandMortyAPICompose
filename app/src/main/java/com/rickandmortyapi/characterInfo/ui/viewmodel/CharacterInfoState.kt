package com.rickandmortyapi.characterInfo.ui.viewmodel

import com.rickandmortyapi.characterInfo.domain.entity.CharacterInfoEntity
import com.rickandmortyapi.ui.base.ViewState

sealed class CharacterInfoState : ViewState {

    data object InitialState : CharacterInfoState()
    data object LoadingState : CharacterInfoState()
    class CharacterInfoData(val characterDetail: CharacterInfoEntity?) : CharacterInfoState()
}
