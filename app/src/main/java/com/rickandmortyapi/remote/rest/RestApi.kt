package com.rickandmortyapi.remote.rest

import com.rickandmortyapi.characterList.remote.request.GetAllCharactersRequest
import com.rickandmortyapi.characterList.remote.response.CharacterListResponse

interface RestApi {
    suspend fun getCharacters(getAllCharactersRequest: GetAllCharactersRequest): CharacterListResponse
}
