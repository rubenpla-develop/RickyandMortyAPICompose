package com.rickandmortyapi.remote.rest

import com.rickandmortyapi.characterInfo.remote.request.GetCharacterInfoRequest
import com.rickandmortyapi.characterInfo.remote.response.CharacterInfoResponse
import com.rickandmortyapi.characterList.remote.request.GetAllCharactersRequest
import com.rickandmortyapi.characterList.remote.response.CharacterListResponse

interface RestApi {
    suspend fun getCharacters(getAllCharactersRequest: GetAllCharactersRequest): CharacterListResponse
    suspend fun getCharacterInfo(getCharacterInfoRequest: GetCharacterInfoRequest): CharacterInfoResponse
}
