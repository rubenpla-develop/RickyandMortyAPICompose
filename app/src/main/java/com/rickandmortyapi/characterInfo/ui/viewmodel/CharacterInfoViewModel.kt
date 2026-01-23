package com.rickandmortyapi.characterInfo.ui.viewmodel

import androidx.lifecycle.viewModelScope
import com.rickandmortyapi.characterInfo.domain.usecase.GetCharacterInfoUseCase
import com.rickandmortyapi.characterInfo.remote.request.GetCharacterInfoRequest
import com.rickandmortyapi.core.di.IODispatcher
import com.rickandmortyapi.ui.base.BaseViewModel
import com.rickandmortyapi.ui.navigation.DEFAULT_CHARACTER_ID
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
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
                loadCharacter(characterId)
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

    private fun loadCharacter(characterId: Int) {
        viewModelScope.launch {
            setState(CharacterInfoState.LoadingState)

            val record = withContext(dispatcher) {
                getCharacterDetailsUseCase(GetCharacterInfoRequest(characterId))
            }

            val data = record.data
            if (data != null) {
                setState(CharacterInfoState.CharacterInfoData(data))
            } else {
                val message = record.error ?: "Unknown error"
                setState(CharacterInfoState.ErrorState(message.toString()))
            }
        }
    }

//    private fun getCharacterInfo(characterId: Int) {
//        getCharacterDetailsUseCase.invoke(
//            viewModelScope,
//            dispatcher,
//            GetCharacterInfoUseCase.RequestValue(characterId = characterId),
//        ) { record ->
//            setState(CharacterInfoState.CharacterInfoData(characterDetail = record?.data))
//        }
//    }
}
