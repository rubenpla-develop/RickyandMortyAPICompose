package com.rickandmortyapi.characterList.domain

import androidx.paging.PagingConfig
import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.rickandmortyapi.characterList.domain.entity.CharacterResultsEntity
import com.rickandmortyapi.characterList.domain.entity.CharactersEntity
import com.rickandmortyapi.characterList.domain.repository.CharacterRepository
import com.rickandmortyapi.domain.entities.base.ErrorRecord
import com.rickandmortyapi.domain.entities.base.Record
import io.kotest.matchers.shouldBe
import io.kotest.matchers.types.shouldBeInstanceOf
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.jupiter.api.Test

class CharactersSourceTest {

    private val repository: CharacterRepository = mockk()
    private val sut = CharactersSource(repository)

    @Test
    fun `load - when first page succeeds - prevKey is null and nextKey is 2`() = runTest {
        coEvery { repository.getCharacters(1) } returns successRecord(
            pageCount = 5,
            items = fakeItems(count = 2),
        )

        val result = sut.load(
            PagingSource.LoadParams.Refresh(
                key = null,
                loadSize = 20,
                placeholdersEnabled = false,
            ),
        )

        val page = result.shouldBeInstanceOf<PagingSource.LoadResult.Page<Int, CharacterResultsEntity>>()
        page.prevKey shouldBe null
        page.nextKey shouldBe 2

        coVerify(exactly = 1) { repository.getCharacters(1) }
    }

    @Test
    fun `load - when middle page succeeds - prevKey is page-1 and nextKey is page+1`() = runTest {
        coEvery { repository.getCharacters(2) } returns successRecord(
            pageCount = 5,
            items = fakeItems(count = 3),
        )

        val result = sut.load(
            PagingSource.LoadParams.Append(
                key = 2,
                loadSize = 20,
                placeholdersEnabled = false,
            ),
        )

        val page = result.shouldBeInstanceOf<PagingSource.LoadResult.Page<Int, CharacterResultsEntity>>()
        page.prevKey shouldBe 1
        page.nextKey shouldBe 3

        coVerify(exactly = 1) { repository.getCharacters(2) }
    }

    @Test
    fun `load - when last page succeeds - nextKey is null`() = runTest {
        coEvery { repository.getCharacters(5) } returns successRecord(
            pageCount = 5,
            items = fakeItems(count = 1),
        )

        val result = sut.load(
            PagingSource.LoadParams.Append(
                key = 5,
                loadSize = 20,
                placeholdersEnabled = false,
            ),
        )

        val page = result.shouldBeInstanceOf<PagingSource.LoadResult.Page<Int, CharacterResultsEntity>>()
        page.prevKey shouldBe 4
        page.nextKey shouldBe null

        coVerify(exactly = 1) { repository.getCharacters(5) }
    }

    @Test
    fun `load - when repository returns null data - returns LoadResult_Error`() = runTest {
        coEvery { repository.getCharacters(1) } returns Record(
            data = null,
            error = ErrorRecord.GenericError,
        )

        val result = sut.load(
            PagingSource.LoadParams.Refresh(
                key = null,
                loadSize = 20,
                placeholdersEnabled = false,
            ),
        )

        val error = result.shouldBeInstanceOf<PagingSource.LoadResult.Error<Int, CharacterResultsEntity>>()
        // Optional (si quieres assert del mensaje):
        error.throwable.message shouldBe ErrorRecord.GenericError.toString()

        coVerify(exactly = 1) { repository.getCharacters(1) }
    }

    @Test
    fun `getRefreshKey - when anchor is within page - returns closest prevKey plus one`() {
        val pagingState = PagingState(
            pages = listOf(
                PagingSource.LoadResult.Page(
                    data = fakeItems(count = 2),
                    prevKey = 1,
                    nextKey = 3,
                ),
            ),
            anchorPosition = 0,
            config = PagingConfig(pageSize = 20),
            leadingPlaceholderCount = 0,
        )

        sut.getRefreshKey(pagingState) shouldBe 2
    }

    private fun successRecord(pageCount: Int, items: List<CharacterResultsEntity>): Record<CharactersEntity> =
        Record(
            data = CharactersEntity(characterEntities = items, pages = pageCount),
            error = null,
        )

    private fun fakeItems(count: Int): List<CharacterResultsEntity> =
        (1..count).map { i ->
            CharacterResultsEntity(
                id = i,
                name = "Name $i",
                species = "Human",
                status = "Alive",
                image = "https://img/$i.png",
            )
        }
}
