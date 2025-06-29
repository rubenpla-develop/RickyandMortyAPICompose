package com.rickandmortyapi.remote.rest

import com.rickandmortyapi.characterList.remote.request.GetAllCharactersRequest
import com.rickandmortyapi.characterList.remote.response.CharacterListResponse
import com.rickandmortyapi.remote.retrofit.RetrofitApi
import javax.inject.Inject

class RestApiImpl @Inject constructor(private val retrofitApi: RetrofitApi) : RestApi {

    override suspend fun getCharacters(getAllCharactersRequest: GetAllCharactersRequest): CharacterListResponse {
        return retrofitApi.getCharactersList(offset = getAllCharactersRequest.nextPage)
    }
}
