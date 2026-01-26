package com.rickandmortyapi.characterInfo.data.repository

import com.rickandmortyapi.characterInfo.data.mapper.CharacterInfoMapper
import com.rickandmortyapi.characterInfo.domain.entity.CharacterInfoEntity
import com.rickandmortyapi.characterInfo.remote.request.GetCharacterInfoRequest
import com.rickandmortyapi.characterInfo.remote.response.CharacterInfoResponse
import com.rickandmortyapi.characterInfo.remote.response.LocationReference
import com.rickandmortyapi.characterInfo.remote.response.Origin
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
import io.mockk.verify
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.Test

class CharacterInfoRepositoryImplTest {

    private val dataSource: DataSource = mockk()
    private val networkManager: NetworkManager = mockk()
    private val restApi: RestApi = mockk()

    private val characterInfoMapper: CharacterInfoMapper = mockk()
    private val errorMapper: ErrorMapper = mockk()

    private val sut = CharacterInfoRepositoryImpl(
        dataSource = dataSource,
        characterDetailMapper = characterInfoMapper,
        errorMapper = errorMapper,
    )

    init {
        every { dataSource.api() } returns networkManager
        every { networkManager.restApi() } returns restApi
    }

    @Test
    fun `getCharacterInfo - when RestApi succeeds - returns mapper record and does not call ErrorMapper`() = runTest {
        val characterId = 10
        val response = fakeCharacterInfoResponse(id = characterId)

        val expected = Record(
            data = CharacterInfoEntity(
                id = characterId,
                type = "Scientist",
                gender = "Male",
                name = "Rick",
                status = "Alive",
                species = "Human",
                origin = "Earth",
                location = "Citadel",
                image = "img",
            ),
            error = null,
        )

        coEvery { restApi.getCharacterInfo(GetCharacterInfoRequest(characterId)) } returns response
        every { characterInfoMapper.mapCharacterDetailResponse(response) } returns expected

        val result = sut.getCharacterInfo(characterId)

        result shouldBe expected

        coVerify(exactly = 1) { restApi.getCharacterInfo(GetCharacterInfoRequest(characterId)) }
        verify(exactly = 1) { characterInfoMapper.mapCharacterDetailResponse(response) }
        verify(exactly = 0) { errorMapper.mapRemoteErrorRecord<CharacterInfoEntity>(any()) }
        verify(exactly = 0) { errorMapper.mapUnexpectedThrowableErrorRecord<CharacterInfoEntity>(any()) }
    }

    @Test
    fun `getCharacterInfo - when RestApi throws RemoteException - returns ErrorMapper remote record and does not call mapper`() = runTest {
        val characterId = 1
        val ex = RemoteException.NoNetworkError("no network")

        val expected = Record<CharacterInfoEntity>(
            data = null,
            error = ErrorRecord.NetworkError,
        )

        coEvery { restApi.getCharacterInfo(GetCharacterInfoRequest(characterId)) } throws ex
        every { errorMapper.mapRemoteErrorRecord<CharacterInfoEntity>(ex) } returns expected

        val result = sut.getCharacterInfo(characterId)

        result shouldBe expected

        coVerify(exactly = 1) { restApi.getCharacterInfo(GetCharacterInfoRequest(characterId)) }
        verify(exactly = 1) { errorMapper.mapRemoteErrorRecord<CharacterInfoEntity>(ex) }
        verify(exactly = 0) { characterInfoMapper.mapCharacterDetailResponse(any()) }
        verify(exactly = 0) { errorMapper.mapUnexpectedThrowableErrorRecord<CharacterInfoEntity>(any()) }
    }

    @Test
    fun `getCharacterInfo - when RestApi throws unexpected Throwable - returns ErrorMapper unexpected record and does not call mapper`() = runTest {
        val characterId = 2
        val ex = IllegalStateException("boom")

        val expected = Record<CharacterInfoEntity>(
            data = null,
            error = ErrorRecord.GenericError,
        )

        coEvery { restApi.getCharacterInfo(GetCharacterInfoRequest(characterId)) } throws ex
        every { errorMapper.mapUnexpectedThrowableErrorRecord<CharacterInfoEntity>(ex) } returns expected

        val result = sut.getCharacterInfo(characterId)

        result shouldBe expected

        coVerify(exactly = 1) { restApi.getCharacterInfo(GetCharacterInfoRequest(characterId)) }
        verify(exactly = 1) { errorMapper.mapUnexpectedThrowableErrorRecord<CharacterInfoEntity>(ex) }
        verify(exactly = 0) { characterInfoMapper.mapCharacterDetailResponse(any()) }
        verify(exactly = 0) { errorMapper.mapRemoteErrorRecord<CharacterInfoEntity>(any()) }
    }

    private fun fakeCharacterInfoResponse(id: Int): CharacterInfoResponse =
        CharacterInfoResponse(
            id = id,
            name = "Rick",
            status = "Alive",
            species = "Human",
            type = "Scientist",
            gender = "Male",
            origin = Origin(name = "Earth", url = "origin"),
            location = LocationReference(name = "Citadel", url = "location"),
            image = "img",
            episode = emptyList(),
            url = "url",
            created = "created",
        )
}
