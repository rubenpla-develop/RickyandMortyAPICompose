package com.rickandmortyapi.domain.paging.util

import com.rickandmortyapi.characterList.domain.entity.CharacterResultsEntity
import com.rickandmortyapi.characterList.domain.entity.CharactersEntity

object FakeData {
    fun getCharactersFakeList(pages: Int?) =
        CharactersEntity(
            characterEntities = getCharactersListEntity(),
            pages = pages ?: 1,
        )

    private fun getCharactersListEntity(count: Int = 8): List<CharacterResultsEntity> =
        (1..count).map { i ->
            CharacterResultsEntity(
                id = i,
                name = "Rick and Morty Character $i",
                image = "https://rickandmortyapi.com/api/character/avatar/13.jpeg",
                species = "Human",
                status = "Alive",
            )
        }
}
