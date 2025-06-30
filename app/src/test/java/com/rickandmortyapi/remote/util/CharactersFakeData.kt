package com.rickandmortyapi.remote.util

import com.rickandmortyapi.characterInfo.domain.entity.CharacterInfoEntity

object CharactersFakeData {

    fun getFakeCharacterDetailEntity(): CharacterInfoEntity {
        return CharacterInfoEntity(
            id = 123,
            type = "Experiment",
            gender = "Male",
            name = "Ruben",
            status = "Alive",
            species = "Human",
            origin = "Hearth",
            location = "hearth",
            image = "https://rickandmortyapi.com/api/character/avatar/20.jpeg",
        )
    }
}
