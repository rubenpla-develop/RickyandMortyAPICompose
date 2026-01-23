package com.rickandmortyapi.characterList.data.mapper

import com.rickandmortyapi.characterList.domain.entity.CharactersEntity
import com.rickandmortyapi.characterList.remote.response.CharacterListResponse
import com.rickandmortyapi.characterList.remote.response.toEntity
import com.rickandmortyapi.domain.entities.base.Record

class CharactersMapper {

    fun mapCharactersResponse(charactersResponse: CharacterListResponse): Record<CharactersEntity> {
        return Record(
            CharactersEntity(
                charactersResponse.results.toEntity(),
                pages = charactersResponse.info.pages,
            ),
            null,
        )
    }
}
