package com.rickandmortyapi.characterInfo.data.mapper

import com.rickandmortyapi.characterInfo.remote.response.CharacterInfoResponse
import com.rickandmortyapi.characterInfo.remote.response.LocationReference
import com.rickandmortyapi.characterInfo.remote.response.Origin
import io.kotest.matchers.nulls.shouldBeNull
import io.kotest.matchers.shouldBe
import org.junit.jupiter.api.Test

class CharacterInfoMapperTest {

    private val sut = CharacterInfoMapper()

    @Test
    fun `mapCharacterDetailResponse maps response to CharacterInfoEntity`() {
        val response = CharacterInfoResponse(
            id = 7,
            name = "Rick",
            status = "Alive",
            species = "Human",
            type = "Scientist",
            gender = "Male",
            origin = Origin(name = "Earth", url = "origin-url"),
            location = LocationReference(name = "Citadel", url = "location-url"),
            image = "img",
            episode = listOf("ep1", "ep2"),
            url = "url",
            created = "created",
        )

        val record = sut.mapCharacterDetailResponse(response)

        record.error.shouldBeNull()

        val data = record.data!!
        data.id shouldBe 7
        data.name shouldBe "Rick"
        data.status shouldBe "Alive"
        data.species shouldBe "Human"
        data.type shouldBe "Scientist"
        data.gender shouldBe "Male"
        data.origin shouldBe "Earth"
        data.location shouldBe "Citadel"
        data.image shouldBe "img"
    }
}
