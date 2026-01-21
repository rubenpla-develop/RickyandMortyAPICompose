package com.rickandmortyapi.characterInfo.ui.viewmodel

import androidx.lifecycle.viewModelScope
import com.rickandmortyapi.characterInfo.domain.usecase.GetCharacterInfoUseCase
import com.rickandmortyapi.core.di.IODispatcher
import com.rickandmortyapi.ui.base.BaseViewModel
import com.rickandmortyapi.ui.navigation.DEFAULT_CHARACTER_ID
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineDispatcher
import javax.inject.Inject

@HiltViewModel
class CharacterInfoViewModel @Inject constructor(
    private val getCharacterDetailsUseCase: GetCharacterInfoUseCase,
    @param:IODispatcher private val dispatcher: CoroutineDispatcher,
) :
    BaseViewModel<CharacterInfoIntent, CharacterInfoAction, CharacterInfoState>() {

    private var characterId = DEFAULT_CHARACTER_ID

    override fun createInitialState(): CharacterInfoState = CharacterInfoState.InitialState

    override fun handleAction(action: CharacterInfoAction) {
        when (action) {
            is CharacterInfoAction.GetCharacterInfo -> {
                getCharacterInfo(characterId)
            }
        }
    }

    override fun mapIntentToAction(intent: CharacterInfoIntent): CharacterInfoAction {
        return when (intent) {
            is CharacterInfoIntent.CharacterInfo -> CharacterInfoAction.GetCharacterInfo
        }
    }

    fun setCharacterId(id: Int) {
        characterId = id
    }

    private fun getCharacterInfo(characterId: Int) {
        getCharacterDetailsUseCase.invoke(
            viewModelScope,
            dispatcher,
            GetCharacterInfoUseCase.RequestValue(characterId = characterId),
        ) { record ->
            setState(CharacterInfoState.CharacterInfoData(characterDetail = record?.data))
        }
    }
}
