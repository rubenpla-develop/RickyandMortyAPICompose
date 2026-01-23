package com.rickandmortyapi.characterInfo.data.repository

import com.rickandmortyapi.characterInfo.data.mapper.CharacterInfoMapper
import com.rickandmortyapi.characterInfo.domain.entity.CharacterInfoEntity
import com.rickandmortyapi.characterInfo.domain.repository.CharacterInfoRepository
import com.rickandmortyapi.characterInfo.remote.request.GetCharacterInfoRequest
import com.rickandmortyapi.data.DataSource
import com.rickandmortyapi.data.mapper.ErrorMapper
import com.rickandmortyapi.domain.entities.base.Record
import com.rickandmortyapi.remote.RemoteException
import javax.inject.Inject

class CharacterInfoRepositoryImpl @Inject constructor(
    private val dataSource: DataSource,
    private val characterDetailMapper: CharacterInfoMapper,
    private val errorMapper: ErrorMapper,
) :
    CharacterInfoRepository {

    override suspend fun getCharacterInfo(characterId: Int): Record<CharacterInfoEntity> {
        return try {
            dataSource.api().restApi().getCharacterInfo(GetCharacterInfoRequest(characterId)).run {
                characterDetailMapper.mapCharacterDetailResponse(this)
            }
        } catch (remoteException: RemoteException) {
            errorMapper.mapRemoteErrorRecord(remoteException)
        } catch (throwable: Throwable) {
            errorMapper.mapUnexpectedThrowableErrorRecord(throwable)
        }
    }
}
