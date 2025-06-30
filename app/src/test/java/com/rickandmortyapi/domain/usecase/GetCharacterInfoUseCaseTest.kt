package com.rickandmortyapi.domain.usecase

import com.rickandmortyapi.characterInfo.domain.repository.CharacterInfoRepository
import com.rickandmortyapi.characterInfo.domain.usecase.GetCharacterInfoUseCase
import com.rickandmortyapi.domain.entities.base.Record
import com.rickandmortyapi.domain.usecase.util.CoroutinesTestRule
import com.rickandmortyapi.remote.util.CharactersFakeData
import io.mockk.MockKAnnotations
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.confirmVerified
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runBlockingTest
import org.junit.Assert
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@ExperimentalCoroutinesApi
class GetCharacterInfoUseCaseTest {

    @get:Rule
    val coroutinesTestRule = CoroutinesTestRule()

    private val mockCharacterDetailRepository = mockk<CharacterInfoRepository>()
    private val getCharacterDetailsUseCase = GetCharacterInfoUseCase(mockCharacterDetailRepository)

    @Before
    fun init() {
        MockKAnnotations.init(this, true)
    }

    @Test
    fun should_get_employee_details_entity_from_repository() = coroutinesTestRule.testDispatcher.runBlockingTest {
        coEvery { mockCharacterDetailRepository.getCharacterInfo(2) } answers {
            Record(CharactersFakeData.getFakeCharacterDetailEntity(), null)
        }
        getCharacterDetailsUseCase.invoke(
            coroutinesTestRule.testCoroutineScope,
            coroutinesTestRule.testDispatcher,
            GetCharacterInfoUseCase.RequestValue(2),
        ) {
            coVerify { mockCharacterDetailRepository.getCharacterInfo(2) }
            confirmVerified(mockCharacterDetailRepository)
            Assert.assertTrue(it?.data != null)
            Assert.assertTrue(it?.error == null)
        }
    }
}
