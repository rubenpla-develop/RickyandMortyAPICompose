package com.rickandmortyapi.characterList.domain.repository

import com.rickandmortyapi.characterList.domain.entity.CharactersEntity
import com.rickandmortyapi.domain.entities.base.Record

interface CharacterRepository {
    suspend fun getCharacters(nextPage: Int): Record<CharactersEntity>
}
