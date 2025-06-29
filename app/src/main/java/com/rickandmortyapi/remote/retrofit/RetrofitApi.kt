package com.rickandmortyapi.remote.retrofit

import com.rickandmortyapi.characterList.remote.response.CharacterListResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface RetrofitApi {
    @GET("character")
    suspend fun getCharactersList(
        @Query("page") offset: Int,
    ): CharacterListResponse
}
