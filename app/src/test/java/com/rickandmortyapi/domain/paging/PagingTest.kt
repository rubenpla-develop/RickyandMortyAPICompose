package com.rickandmortyapi.domain.paging

import androidx.paging.PagingSource
import com.rickandmortyapi.characterList.domain.CharactersSource
import com.rickandmortyapi.characterList.domain.repository.CharacterRepository
import com.rickandmortyapi.domain.entities.base.ErrorRecord
import com.rickandmortyapi.domain.entities.base.Record
import com.rickandmortyapi.domain.paging.util.FakeData
import io.mockk.MockKAnnotations
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert
import org.junit.Before
import org.junit.Test

class PagingTest {

    private val mockRepository = mockk<CharacterRepository>()

    @Before
    fun init() {
        MockKAnnotations.init(this, true)
    }

    @Test
    fun should_return_page_with_data_when_repository_returns_success() = runTest {
        val characters = FakeData.getCharactersFakeList(pages = 5)

        coEvery { mockRepository.getCharacters(any()) } returns Record(characters, null)

        val pagingSource = CharactersSource(mockRepository)

        val result = pagingSource.load(
            PagingSource.LoadParams.Refresh(
                key = null,
                loadSize = 2,
                placeholdersEnabled = false,
            ),
        )

        Assert.assertEquals(
            PagingSource.LoadResult.Page(
                data = characters.characterEntities,
                prevKey = null,
                nextKey = 2,
            ),
            result,
        )
    }

    @Test
    fun should_get_error_if_repository_returns_error_record() = runTest {
        coEvery { mockRepository.getCharacters(any()) } returns Record(null, ErrorRecord.GenericError)

        val pagingSource = CharactersSource(mockRepository)

        val result = pagingSource.load(
            PagingSource.LoadParams.Refresh(
                key = null,
                loadSize = 8,
                placeholdersEnabled = false,
            ),
        )

        Assert.assertTrue(result is PagingSource.LoadResult.Error)
    }
}
