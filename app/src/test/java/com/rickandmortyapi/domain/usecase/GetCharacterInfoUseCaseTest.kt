package com.rickandmortyapi.domain.usecase

import com.rickandmortyapi.characterInfo.domain.repository.CharacterInfoRepository
import com.rickandmortyapi.characterInfo.domain.usecase.GetCharacterInfoUseCase
import com.rickandmortyapi.characterInfo.remote.request.GetCharacterInfoRequest
import com.rickandmortyapi.dispatcher.MainDispatcherRule
import com.rickandmortyapi.domain.entities.base.Record
import com.rickandmortyapi.remote.util.CharactersFakeData
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Assert
import org.junit.Rule
import org.junit.Test

@ExperimentalCoroutinesApi
class GetCharacterInfoUseCaseTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val repository = mockk<CharacterInfoRepository>()
    private val sut = GetCharacterInfoUseCase(repository)

    @Test
    fun should_get_character_details_entity_from_repository() = runTest(mainDispatcherRule.dispatcher) {
        coEvery { repository.getCharacterInfo(2) } returns Record(
            data = CharactersFakeData.getFakeCharacterDetailEntity(),
            error = null,
        )

        val result = sut(GetCharacterInfoRequest(2))

        coVerify(exactly = 1) { repository.getCharacterInfo(2) }
        Assert.assertNotNull(result.data)
        Assert.assertNull(result.error)
    }

//    @Test
//    fun should_get_employee_details_entity_from_repository() = coroutinesTestRule.testDispatcher.runBlockingTest {
//        coEvery { mockCharacterDetailRepository.getCharacterInfo(2) } answers {
//            Record(CharactersFakeData.getFakeCharacterDetailEntity(), null)
//        }
//        getCharacterDetailsUseCase.invoke(
//            coroutinesTestRule.testCoroutineScope,
//            coroutinesTestRule.testDispatcher,
//            GetCharacterInfoUseCase.RequestValue(2),
//        ) {
//            coVerify { mockCharacterDetailRepository.getCharacterInfo(2) }
//            confirmVerified(mockCharacterDetailRepository)
//            Assert.assertTrue(it?.data != null)
//            Assert.assertTrue(it?.error == null)
//        }
//    }
}
