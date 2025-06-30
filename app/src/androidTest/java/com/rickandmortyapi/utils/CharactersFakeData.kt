package com.rickandmortyapi.utils

import androidx.paging.PagingData
import com.rickandmortyapi.characterInfo.domain.entity.CharacterInfoEntity
import com.rickandmortyapi.characterList.domain.entity.CharacterResultsEntity
import com.rickandmortyapi.characterList.remote.response.toEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

object CharactersFakeData {

    fun getFakePagingData(): Flow<PagingData<CharacterResultsEntity>> {
        return flow {
            emit(
                PagingData.from(characters()),
            )
        }
    }

    fun getFakeLoadingPagingItems(): Flow<PagingData<CharacterResultsEntity>> {
        return flow {
            val emptyPagingData = PagingData.empty<CharacterResultsEntity>()

            // Emitimos el pagingData como si estuviera cargando
            emit(emptyPagingData) // El loadState real será aplicado por Compose internamente
        }
    }

    fun getFakePagingDataWithSingleCharacter(fakeCharacter: CharacterResultsEntity): Flow<PagingData<CharacterResultsEntity>> {
        return flow {
            emit(
                PagingData.from(listOf(fakeCharacter)),
            )
        }
    }

    fun getFakeCharacterItem(): CharacterResultsEntity {
        return characters().first()
    }

    private fun characters() = FakeCharacterListGenerator.loadCharactersList().results.toEntity()

    fun getFakeCharacterInfoEntity(): CharacterInfoEntity {
        return CharacterInfoEntity(
            id = 123,
            type = "Experiment",
            gender = "Male",
            name = "Ruben",
            status = "Alive",
            species = "Human",
            origin = "Hearth",
            location = "hearth",
            image = "https://rickandmortyapi.com/api/character/avatar/20.jpeg",
        )
    }
}
