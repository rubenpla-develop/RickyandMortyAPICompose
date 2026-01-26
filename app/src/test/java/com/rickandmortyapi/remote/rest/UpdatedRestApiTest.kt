package com.rickandmortyapi.remote.rest

import com.rickandmortyapi.characterInfo.remote.request.GetCharacterInfoRequest
import com.rickandmortyapi.characterInfo.remote.response.CharacterInfoResponse
import com.rickandmortyapi.characterList.remote.request.GetAllCharactersRequest
import com.rickandmortyapi.characterList.remote.response.CharacterListResponse
import com.rickandmortyapi.remote.RemoteException
import com.rickandmortyapi.remote.base.BaseTest
import kotlinx.coroutines.test.runTest
import org.junit.Assert
import org.junit.Test
import java.net.HttpURLConnection

class UpdatedRestApiTest : BaseTest() {

    @Test
    fun should_get_all_characters_when_server_gives_success_response() = runTest {
        val expectedResponse =
            getExpectedResponse("characters_list_json_template.json", CharacterListResponse::class.java)

        getResponse("characters_list_json_template.json", HttpURLConnection.HTTP_OK)

        val result = restApi.getCharacters(GetAllCharactersRequest(1))

        Assert.assertEquals(expectedResponse.results.size, result.results.size)
    }

    @Test
    fun should_get_character_details_when_server_gives_success_response() = runTest {
        val expectedResponse =
            getExpectedResponse("character_by_id_json_template.json", CharacterInfoResponse::class.java)

        getResponse("character_by_id_json_template.json", HttpURLConnection.HTTP_OK)

        val result = restApi.getCharacterInfo(GetCharacterInfoRequest(123))

        Assert.assertEquals(expectedResponse.id, result.id)
    }

    @Test
    fun should_throw_client_exception_when_server_sends_4xx_response() = runTest {
        getResponse("characters_list_json_template.json", HttpURLConnection.HTTP_BAD_REQUEST)

        try {
            restApi.getCharacters(GetAllCharactersRequest(1))
            Assert.fail("Expected RemoteException.ClientError")
        } catch (e: RemoteException.ClientError) {
            // expected
        }
    }

    @Test
    fun should_throw_server_exception_when_server_sends_5xx_response() = runTest {
        getResponse("characters_list_json_template.json", HttpURLConnection.HTTP_BAD_GATEWAY)

        try {
            restApi.getCharacters(GetAllCharactersRequest(1))
            Assert.fail("Expected RemoteException.ServerError")
        } catch (e: RemoteException.ServerError) {
            // expected
        }
    }

    @Test
    fun should_throw_no_network_exception_in_case_of_timeout() = runTest {
        getTimeout()

        try {
            restApi.getCharacters(GetAllCharactersRequest(1))
            Assert.fail("Expected RemoteException.NoNetworkError")
        } catch (e: RemoteException.NoNetworkError) {
            // expected
        }
    }
}
