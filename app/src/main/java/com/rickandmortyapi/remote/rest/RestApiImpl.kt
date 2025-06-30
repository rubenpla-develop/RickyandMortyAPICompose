package com.rickandmortyapi.remote.rest

import com.rickandmortyapi.characterInfo.remote.request.GetCharacterInfoRequest
import com.rickandmortyapi.characterInfo.remote.response.CharacterInfoResponse
import com.rickandmortyapi.characterList.remote.request.GetAllCharactersRequest
import com.rickandmortyapi.characterList.remote.response.CharacterListResponse
import com.rickandmortyapi.remote.RemoteException
import com.rickandmortyapi.remote.retrofit.RetrofitApi
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

class RestApiImpl @Inject constructor(private val retrofitApi: RetrofitApi) : RestApi {

    override suspend fun getCharacters(getAllCharactersRequest: GetAllCharactersRequest): CharacterListResponse {
        return try {
            return retrofitApi.getCharactersList(offset = getAllCharactersRequest.nextPage)
        } catch (e: HttpException) {
            when (e.code()) {
                in 400..499 -> throw RemoteException.ClientError(e.message())
                in 500..599 -> throw RemoteException.ServerError(e.message())
                else -> throw RemoteException.GenericError(e.message())
            }
        } catch (e: IOException) {
            throw RemoteException.NoNetworkError(e.message ?: "Generic Error")
        }
    }

    override suspend fun getCharacterInfo(getCharacterInfoRequest: GetCharacterInfoRequest): CharacterInfoResponse {
        return try {
            return retrofitApi.getCharactersInfo(id = getCharacterInfoRequest.id)
        } catch (e: HttpException) {
            when (e.code()) {
                in 400..499 -> throw RemoteException.ClientError(e.message())
                in 500..599 -> throw RemoteException.ServerError(e.message())
                else -> throw RemoteException.GenericError(e.message())
            }
        } catch (e: IOException) {
            throw RemoteException.NoNetworkError(e.message ?: "Generic Error")
        }
    }
}
