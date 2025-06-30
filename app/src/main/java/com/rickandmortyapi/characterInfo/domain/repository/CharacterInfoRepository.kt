package com.rickandmortyapi.characterInfo.domain.repository

import com.rickandmortyapi.characterInfo.domain.entity.CharacterInfoEntity
import com.rickandmortyapi.domain.entities.base.Record

interface CharacterInfoRepository {
    suspend fun getCharacterInfo(characterId: Int): Record<CharacterInfoEntity>
}
