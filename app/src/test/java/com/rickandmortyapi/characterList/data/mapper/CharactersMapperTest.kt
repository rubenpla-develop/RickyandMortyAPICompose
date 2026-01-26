package com.rickandmortyapi.characterList.data.mapper

import com.rickandmortyapi.characterList.remote.response.CharacterInfo
import com.rickandmortyapi.characterList.remote.response.CharacterListResponse
import com.rickandmortyapi.characterList.remote.response.Info
import com.rickandmortyapi.characterList.remote.response.LocationReference
import io.kotest.matchers.nulls.shouldBeNull
import io.kotest.matchers.nulls.shouldNotBeNull
import io.kotest.matchers.shouldBe
import org.junit.jupiter.api.Test

class CharactersMapperTest {

    private val sut = CharactersMapper()

    @Test
    fun `mapCharactersResponse maps results to CharactersEntity and includes pages`() {
        val response = generateFakeResponse()

        val record = sut.mapCharactersResponse(response)

        // Data assertions
        val data = record.data
        data?.pages shouldBe 42
        data?.characterEntities?.size shouldBe 2

        data?.characterEntities[0]?.id shouldBe 1
        data?.characterEntities[0]?.name shouldBe "Rick Sanchez"
        data?.characterEntities[0]?.status shouldBe "Alive"
        data?.characterEntities[0]?.species shouldBe "Human"
        data?.characterEntities[0]?.image shouldBe "https://img/rick.png"

        data?.characterEntities[1]?.id shouldBe 2
        data?.characterEntities[1]?.name shouldBe "Morty Smith"
        data?.characterEntities[1]?.status shouldBe "Alive"
        data?.characterEntities[1]?.species shouldBe "Human"
        data?.characterEntities[1]?.image shouldBe "https://img/morty.png"

        record.error.shouldBeNull()
        record.data?.shouldNotBeNull()
    }

    private fun generateFakeResponse(): CharacterListResponse {
        return CharacterListResponse(
            info = Info(
                count = 100,
                pages = 42,
                next = "https://rickandmortyapi.com/api/character?page=2",
                prev = null,
            ),
            results = listOf(
                CharacterInfo(
                    id = 1,
                    name = "Rick Sanchez",
                    status = "Alive",
                    species = "Human",
                    type = "Scientist",
                    gender = "Male",
                    origin = LocationReference(name = "Earth", url = "origin-url"),
                    location = LocationReference(name = "Citadel of Ricks", url = "location-url"),
                    image = "https://img/rick.png",
                    episode = listOf("ep1", "ep2"),
                    url = "character-url",
                    created = "2017-11-04T18:48:46.250Z",
                ),
                CharacterInfo(
                    id = 2,
                    name = "Morty Smith",
                    status = "Alive",
                    species = "Human",
                    type = "",
                    gender = "Male",
                    origin = LocationReference(name = "Earth", url = "origin-url"),
                    location = LocationReference(name = "Earth", url = "location-url"),
                    image = "https://img/morty.png",
                    episode = listOf("ep1"),
                    url = "character-url-2",
                    created = "2017-11-04T18:50:21.651Z",
                ),
            ),
        )
    }
}
