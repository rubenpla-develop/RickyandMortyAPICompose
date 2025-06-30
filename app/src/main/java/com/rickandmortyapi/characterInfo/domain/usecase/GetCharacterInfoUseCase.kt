package com.rickandmortyapi.characterInfo.domain.usecase

import com.rickandmortyapi.characterInfo.domain.entity.CharacterInfoEntity
import com.rickandmortyapi.characterInfo.domain.repository.CharacterInfoRepository
import com.rickandmortyapi.domain.base.BaseUseCase
import com.rickandmortyapi.domain.entities.base.Record
import javax.inject.Inject

class GetCharacterInfoUseCase @Inject constructor(private val characterInfoRepository: CharacterInfoRepository) :
    BaseUseCase<GetCharacterInfoUseCase.RequestValue, Record<CharacterInfoEntity>>() {

    override suspend fun run(request: RequestValue): Record<CharacterInfoEntity> {
        return characterInfoRepository.getCharacterInfo(request.characterId)
    }

    data class RequestValue(
        val characterId: Int,
    )
}
