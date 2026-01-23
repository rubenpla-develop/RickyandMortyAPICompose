package com.rickandmortyapi.characterInfo.domain.usecase

import com.rickandmortyapi.characterInfo.domain.entity.CharacterInfoEntity
import com.rickandmortyapi.characterInfo.domain.repository.CharacterInfoRepository
import com.rickandmortyapi.characterInfo.remote.request.GetCharacterInfoRequest
import com.rickandmortyapi.domain.base.BaseUseCase
import com.rickandmortyapi.domain.entities.base.Record
import javax.inject.Inject

class GetCharacterInfoUseCase @Inject constructor(private val characterInfoRepository: CharacterInfoRepository) :
    BaseUseCase<GetCharacterInfoRequest, CharacterInfoEntity>() {

    override suspend fun run(request: GetCharacterInfoRequest): Record<CharacterInfoEntity> {
        return characterInfoRepository.getCharacterInfo(request.id)
    }
}
