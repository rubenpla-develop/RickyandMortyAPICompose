package com.rickandmortyapi.remote.rest

import com.rickandmortyapi.characterInfo.remote.request.GetCharacterInfoRequest
import com.rickandmortyapi.characterInfo.remote.response.CharacterInfoResponse
import com.rickandmortyapi.characterList.remote.request.GetAllCharactersRequest
import com.rickandmortyapi.characterList.remote.response.CharacterListResponse
import com.rickandmortyapi.remote.RemoteException
import com.rickandmortyapi.remote.base.BaseTest
import kotlinx.coroutines.runBlocking
import org.junit.Assert
import org.junit.Assert.assertThrows
import org.junit.Test
import java.net.HttpURLConnection

class RestApiTest : BaseTest() {

    @Test
    fun should_get_all_characters_when_server_gives_success_response() = runBlocking {
        val expectedResponse = getExpectedResponse("characters_list_json_template.json", CharacterListResponse::class.java)
        getResponse("characters_list_json_template.json", HttpURLConnection.HTTP_OK)
        val result = restApi.getCharacters(GetAllCharactersRequest(1))
        Assert.assertEquals(expectedResponse.results.size, result.results.size)
    }

    @Test
    fun should_get_character_details_when_server_gives_success_response() = runBlocking {
        val expectedResponse = getExpectedResponse("character_by_id_json_template.json", CharacterInfoResponse::class.java)
        getResponse("character_by_id_json_template.json", HttpURLConnection.HTTP_OK)
        val result = restApi.getCharacterInfo(GetCharacterInfoRequest(123))
        Assert.assertEquals(expectedResponse.id, result.id)
    }

    @Test
    fun should_throw_client_exception_when_server_sends_4xx_response() {
        assertThrows(RemoteException.ClientError::class.java) {
            runBlocking {
                getResponse("characters_list_json_template.json", HttpURLConnection.HTTP_BAD_REQUEST)
                restApi.getCharacters(GetAllCharactersRequest(1))
            }
        }
    }

    @Test
    fun should_throw_server_exception_when_server_sends_5xx_response() {
        assertThrows(RemoteException.ServerError::class.java) {
            runBlocking {
                getResponse("characters_list_json_template.json", HttpURLConnection.HTTP_BAD_GATEWAY)
                restApi.getCharacters(GetAllCharactersRequest(1))
            }
        }
    }

    @Test
    fun should_throw_no_network_exception_in_case_of_timeout() {
        assertThrows(RemoteException.NoNetworkError::class.java) {
            runBlocking {
                getTimeout()
                restApi.getCharacters(GetAllCharactersRequest(1))
            }
        }
    }
}
