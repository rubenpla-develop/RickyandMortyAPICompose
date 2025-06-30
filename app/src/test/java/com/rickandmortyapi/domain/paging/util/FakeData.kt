package com.rickandmortyapi.domain.paging.util

import com.rickandmortyapi.characterList.domain.entity.CharacterResultsEntity
import com.rickandmortyapi.characterList.domain.entity.CharactersEntity

object FakeData {
    fun getCharactersFakeList() = CharactersEntity(getCharactersListEntity())

    private fun getCharactersListEntity(): List<CharacterResultsEntity> {
        return listOf(
            CharacterResultsEntity(
                id = 2,
                name = " Rick and Morty Character",
                image = "https://rickandmortyapi.com/api/character/avatar/13.jpeg",
                species = "Human",
                status = "Alive",
            ),
            CharacterResultsEntity(
                id = 2,
                name = " Rick and Morty Character",
                image = "https://rickandmortyapi.com/api/character/avatar/13.jpeg",
                species = "Human",
                status = "Alive",
            ),
            CharacterResultsEntity(
                id = 2,
                name = " Rick and Morty Character",
                image = "https://rickandmortyapi.com/api/character/avatar/13.jpeg",
                species = "Human",
                status = "Alive",
            ),
            CharacterResultsEntity(
                id = 2,
                name = " Rick and Morty Character",
                image = "https://rickandmortyapi.com/api/character/avatar/13.jpeg",
                species = "Human",
                status = "Alive",
            ),
            CharacterResultsEntity(
                id = 2,
                name = " Rick and Morty Character",
                image = "https://rickandmortyapi.com/api/character/avatar/13.jpeg",
                species = "Human",
                status = "Alive",
            ),
            CharacterResultsEntity(
                id = 2,
                name = " Rick and Morty Character",
                image = "https://rickandmortyapi.com/api/character/avatar/13.jpeg",
                species = "Human",
                status = "Alive",
            ),
            CharacterResultsEntity(
                id = 2,
                name = " Rick and Morty Character",
                image = "https://rickandmortyapi.com/api/character/avatar/13.jpeg",
                species = "Human",
                status = "Alive",
            ),
            CharacterResultsEntity(
                id = 2,
                name = " Rick and Morty Character",
                image = "https://rickandmortyapi.com/api/character/avatar/13.jpeg",
                species = "Human",
                status = "Alive",
            ),
        )
    }
}
