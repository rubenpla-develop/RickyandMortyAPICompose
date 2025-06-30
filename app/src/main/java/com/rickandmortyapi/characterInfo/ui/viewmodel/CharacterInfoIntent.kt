package com.rickandmortyapi.characterInfo.ui.viewmodel

import com.rickandmortyapi.ui.base.ViewIntent

sealed class CharacterInfoIntent : ViewIntent {
    data object CharacterInfo : CharacterInfoIntent()
}
