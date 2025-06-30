package com.rickandmortyapi.characterInfo.data.mapper

import com.rickandmortyapi.characterInfo.domain.entity.CharacterInfoEntity
import com.rickandmortyapi.characterInfo.remote.response.CharacterInfoResponse
import com.rickandmortyapi.characterInfo.remote.response.toEntity
import com.rickandmortyapi.domain.entities.base.Record

class CharacterInfoMapper {
    fun mapCharacterDetailResponse(characterDetailResponse: CharacterInfoResponse): Record<CharacterInfoEntity> {
        return Record(characterDetailResponse.toEntity(), null)
    }
}
