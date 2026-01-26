package com.rickandmortyapi.characterList.data.repository

import com.rickandmortyapi.characterList.data.mapper.CharactersMapper
import com.rickandmortyapi.characterList.domain.entity.CharacterResultsEntity
import com.rickandmortyapi.characterList.domain.entity.CharactersEntity
import com.rickandmortyapi.characterList.remote.request.GetAllCharactersRequest
import com.rickandmortyapi.characterList.remote.response.CharacterInfo
import com.rickandmortyapi.characterList.remote.response.CharacterListResponse
import com.rickandmortyapi.characterList.remote.response.Info
import com.rickandmortyapi.characterList.remote.response.LocationReference
import com.rickandmortyapi.data.DataSource
import com.rickandmortyapi.data.mapper.ErrorMapper
import com.rickandmortyapi.domain.entities.base.ErrorRecord
import com.rickandmortyapi.domain.entities.base.Record
import com.rickandmortyapi.remote.NetworkManager
import com.rickandmortyapi.remote.RemoteException
import com.rickandmortyapi.remote.rest.RestApi
import io.kotest.matchers.shouldBe
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.Test

class CharacterRepositoryImplTest {

    private val dataSource: DataSource = mockk()
    private val networkManager: NetworkManager = mockk()
    private val restApi: RestApi = mockk()

    private val charactersMapper: CharactersMapper = mockk()
    private val errorMapper: ErrorMapper = mockk()

    private val sut = CharacterRepositoryImpl(
        dataSource = dataSource,
        charactersMapper = charactersMapper,
        errorMapper = errorMapper,
    )

    init {
        every { dataSource.api() } returns networkManager
        every { networkManager.restApi() } returns restApi
    }

    @Test
    fun `getCharacters - when RestApi succeeds - returns mapper record and does not call ErrorMapper`() = runTest {
        val page = 3
        val response = fakeCharacterListResponse()

        val expected = Record(
            data = CharactersEntity(
                characterEntities = listOf(
                    CharacterResultsEntity(1, "Rick", "Human", "Alive", "img"),
                ),
                pages = 42,
            ),
            error = null,
        )

        coEvery { restApi.getCharacters(GetAllCharactersRequest(page)) } returns response
        every { charactersMapper.mapCharactersResponse(response) } returns expected

        val result = sut.getCharacters(page)

        result shouldBe expected

        coVerify(exactly = 1) { restApi.getCharacters(GetAllCharactersRequest(page)) }
        coVerify(exactly = 0) { errorMapper.mapRemoteErrorRecord<CharactersEntity>(any()) }
        coVerify(exactly = 0) { errorMapper.mapUnexpectedThrowableErrorRecord<CharactersEntity>(any()) }
    }

    @Test
    fun `getCharacters - when RestApi throws RemoteException - returns ErrorMapper remote record and does not call mapper`() = runTest {
        val page = 1
        val ex = RemoteException.NoNetworkError("no network")

        val expected = Record<CharactersEntity>(
            data = null,
            error = ErrorRecord.NetworkError,
        )

        coEvery { restApi.getCharacters(GetAllCharactersRequest(page)) } throws ex
        every { errorMapper.mapRemoteErrorRecord<CharactersEntity>(ex) } returns expected

        val result = sut.getCharacters(page)

        result shouldBe expected

        coVerify(exactly = 1) { restApi.getCharacters(GetAllCharactersRequest(page)) }
        coVerify(exactly = 1) { errorMapper.mapRemoteErrorRecord<CharactersEntity>(ex) }
        coVerify(exactly = 0) { charactersMapper.mapCharactersResponse(any()) }
    }

    @Test
    fun `getCharacters - when RestApi throws unexpected Throwable - returns ErrorMapper unexpected record and does not call mapper`() = runTest {
        val page = 2
        val ex = IllegalStateException("boom")

        val expected = Record<CharactersEntity>(
            data = null,
            error = ErrorRecord.GenericError,
        )

        coEvery { restApi.getCharacters(GetAllCharactersRequest(page)) } throws ex
        every { errorMapper.mapUnexpectedThrowableErrorRecord<CharactersEntity>(ex) } returns expected

        val result = sut.getCharacters(page)

        result shouldBe expected

        coVerify(exactly = 1) { restApi.getCharacters(GetAllCharactersRequest(page)) }
        coVerify(exactly = 1) { errorMapper.mapUnexpectedThrowableErrorRecord<CharactersEntity>(ex) }
        coVerify(exactly = 0) { charactersMapper.mapCharactersResponse(any()) }
    }

    private fun fakeCharacterListResponse(): CharacterListResponse =
        CharacterListResponse(
            info = Info(count = 1, pages = 1, next = null, prev = null),
            results = listOf(
                CharacterInfo(
                    id = 1,
                    name = "Rick",
                    status = "Alive",
                    species = "Human",
                    type = "",
                    gender = "Male",
                    origin = LocationReference("Earth", "origin"),
                    location = LocationReference("Earth", "location"),
                    image = "img",
                    episode = emptyList(),
                    url = "url",
                    created = "created",
                ),
            ),
        )
}
