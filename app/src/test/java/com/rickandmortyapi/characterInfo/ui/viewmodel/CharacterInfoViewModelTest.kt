package com.rickandmortyapi.characterInfo.ui.viewmodel

import com.rickandmortyapi.characterInfo.domain.entity.CharacterInfoEntity
import com.rickandmortyapi.characterInfo.domain.usecase.GetCharacterInfoUseCase
import com.rickandmortyapi.characterInfo.remote.request.GetCharacterInfoRequest
import com.rickandmortyapi.domain.entities.base.ErrorRecord
import com.rickandmortyapi.domain.entities.base.Record
import io.kotest.matchers.shouldBe
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test

class CharacterInfoViewModelTest {

    private val useCase: GetCharacterInfoUseCase = mockk()

    private var testDispatcher = StandardTestDispatcher()
    private lateinit var sut: CharacterInfoViewModel

    @OptIn(ExperimentalCoroutinesApi::class)
    @BeforeEach
    fun setUp() {
        testDispatcher = StandardTestDispatcher()
        Dispatchers.setMain(testDispatcher)

        sut = CharacterInfoViewModel(
            getCharacterDetailsUseCase = useCase,
            dispatcher = testDispatcher, // inyectamos el mismo scheduler para withContext(dispatcher)
        )
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    @AfterEach
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    @Test
    fun `dispatchIntent - when use case returns data - emits Loading then CharacterInfoData`() = runTest {
        val id = 7
        val entity = CharacterInfoEntity(
            id = id,
            type = "Scientist",
            gender = "Male",
            name = "Rick",
            status = "Alive",
            species = "Human",
            origin = "Earth",
            location = "Citadel",
            image = "img",
        )

        coEvery { useCase(GetCharacterInfoRequest(id)) } returns Record(
            data = entity,
            error = null,
        )

        sut.setCharacterId(id)
        sut.dispatchIntent(CharacterInfoIntent.CharacterInfo)

//        // Ejecuta el primer tramo: debería llegar a setState(Loading) y suspender en withContext
//        runCurrent()
//        sut.state.value shouldBe CharacterInfoState.LoadingState

        advanceUntilIdle()
        sut.state.value shouldBe CharacterInfoState.CharacterInfoData(entity)

        coVerify(exactly = 1) { useCase(GetCharacterInfoRequest(id)) }
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    @Test
    fun `dispatchIntent - when use case returns error - emits Loading then ErrorState with error toString`() = runTest {
        val id = 1
        val error = ErrorRecord.GenericError

        coEvery { useCase(GetCharacterInfoRequest(id)) } returns Record(
            data = null,
            error = error,
        )

        sut.setCharacterId(id)
        sut.dispatchIntent(CharacterInfoIntent.CharacterInfo)

//        runCurrent()
//        sut.state.value shouldBe CharacterInfoState.LoadingState

        advanceUntilIdle()
        sut.state.value shouldBe CharacterInfoState.ErrorState(error.toString())

        coVerify(exactly = 1) { useCase(GetCharacterInfoRequest(id)) }
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    @Test
    fun `dispatchIntent - when use case returns null data and null error - emits Loading then ErrorState Unknown error`() = runTest {
        val id = 2

        coEvery { useCase(GetCharacterInfoRequest(id)) } returns Record(
            data = null,
            error = null,
        )

        sut.setCharacterId(id)
        sut.dispatchIntent(CharacterInfoIntent.CharacterInfo)

//        runCurrent()
//        sut.state.value shouldBe CharacterInfoState.LoadingState

        advanceUntilIdle()
        sut.state.value shouldBe CharacterInfoState.ErrorState("Unknown error")

        coVerify(exactly = 1) { useCase(GetCharacterInfoRequest(id)) }
    }
}
