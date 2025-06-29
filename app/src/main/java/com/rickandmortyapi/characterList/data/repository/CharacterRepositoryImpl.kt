package com.rickandmortyapi.characterList.data.repository

import com.rickandmortyapi.characterList.data.mapper.CharactersMapper
import com.rickandmortyapi.characterList.domain.entity.CharactersEntity
import com.rickandmortyapi.characterList.domain.repository.CharacterRepository
import com.rickandmortyapi.characterList.remote.request.GetAllCharactersRequest
import com.rickandmortyapi.data.DataSource
import com.rickandmortyapi.data.mapper.ErrorMapper
import com.rickandmortyapi.domain.entities.base.Record
import com.rickandmortyapi.remote.RemoteException
import javax.inject.Inject

class CharacterRepositoryImpl @Inject constructor(private val dataSource: DataSource) :
    CharacterRepository {

    private val charactersMapper = CharactersMapper()
    private val errorMapper = ErrorMapper()

    override suspend fun getCharacters(nextPage: Int): Record<CharactersEntity> {
        return try {
            dataSource.api().restApi()
                .getCharacters(getAllCharactersRequest = GetAllCharactersRequest(nextPage)).run {
                    charactersMapper.mapCharactersResponse(this)
                }
        } catch (error: RemoteException) {
            errorMapper.mapErrorRecord(error)
        }
    }
}
