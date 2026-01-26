// app/src/test/java/com/rickandmortyapi/characterInfo/domain/usecase/GetCharacterInfoUseCaseTest.kt
package com.rickandmortyapi.characterInfo.domain.usecase

import com.rickandmortyapi.characterInfo.domain.entity.CharacterInfoEntity
import com.rickandmortyapi.characterInfo.domain.repository.CharacterInfoRepository
import com.rickandmortyapi.characterInfo.remote.request.GetCharacterInfoRequest
import com.rickandmortyapi.domain.entities.base.ErrorRecord
import com.rickandmortyapi.domain.entities.base.Record
import io.kotest.matchers.shouldBe
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.Test

class GetCharacterInfoUseCaseTest {

    private val repository: CharacterInfoRepository = mockk()
    private val sut = GetCharacterInfoUseCase(repository)

    @Test
    fun `invoke - when repository returns data - returns same record`() = runTest {
        val request = GetCharacterInfoRequest(id = 7)
        val expected = Record(
            data = CharacterInfoEntity(
                id = 7,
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

        coEvery { repository.getCharacterInfo(7) } returns expected

        val result = sut(request)

        result shouldBe expected
        coVerify(exactly = 1) { repository.getCharacterInfo(7) }
    }

    @Test
    fun `invoke - when repository returns error - returns same record`() = runTest {
        val request = GetCharacterInfoRequest(id = 1)
        val expected = Record<CharacterInfoEntity>(
            data = null,
            error = ErrorRecord.NetworkError,
        )

        coEvery { repository.getCharacterInfo(1) } returns expected

        val result = sut(request)

        result shouldBe expected
        coVerify(exactly = 1) { repository.getCharacterInfo(1) }
    }
}
