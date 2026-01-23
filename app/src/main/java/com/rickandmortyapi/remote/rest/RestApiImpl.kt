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

    override suspend fun getCharacters(getAllCharactersRequest: GetAllCharactersRequest): CharacterListResponse =
        safeApiCall {
            retrofitApi.getCharactersList(page = getAllCharactersRequest.nextPage)
        }

    override suspend fun getCharacterInfo(getCharacterInfoRequest: GetCharacterInfoRequest): CharacterInfoResponse =
        safeApiCall {
            retrofitApi.getCharacterInfo(getCharacterInfoRequest.id)
        }

    private suspend fun <T> safeApiCall(apiCall: suspend () -> T): T {
        return try {
            apiCall()
        } catch (httpException: HttpException) {
            throw when (httpException.code()) {
                in 400..499 -> RemoteException.ClientError(httpException.message())
                in 500..599 -> RemoteException.ServerError(httpException.message())
                else -> RemoteException.GenericError(httpException.message())
            }
        } catch (ioError: IOException) {
            throw RemoteException.NoNetworkError(ioError.message ?: "Network error")
        } catch (throwable: Throwable) {
            throw RemoteException.GenericError(throwable.message ?: "Unknown error")
        }
    }
}
