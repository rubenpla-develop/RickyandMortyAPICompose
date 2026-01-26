// app/src/test/java/com/rickandmortyapi/characterList/ui/viewModel/CharactersListViewModelTest.kt
package com.rickandmortyapi.characterList.ui.viewModel

import com.rickandmortyapi.characterList.domain.CharactersSource
import com.rickandmortyapi.characterList.domain.repository.CharacterRepository
import io.kotest.matchers.types.shouldBeInstanceOf
import io.mockk.mockk
import org.junit.jupiter.api.Test

class CharactersListViewModelTest {

    private val repository: CharacterRepository = mockk()

    private val sut = CharactersListViewModel(
        charactersSourceFactory = { CharactersSource(repository) },
    )

    @Test
    fun `dispatchIntent AllCharacters sets CharactersListData state`() {
        sut.dispatchIntent(HomeIntent.AllCharacters)

        sut.state.value.shouldBeInstanceOf<HomeState.CharactersListData>()
    }

    @Test
    fun `dispatchIntent AllCharacters called twice keeps CharactersListData state`() {
        sut.dispatchIntent(HomeIntent.AllCharacters)
        sut.dispatchIntent(HomeIntent.AllCharacters)

        sut.state.value.shouldBeInstanceOf<HomeState.CharactersListData>()
    }
}
