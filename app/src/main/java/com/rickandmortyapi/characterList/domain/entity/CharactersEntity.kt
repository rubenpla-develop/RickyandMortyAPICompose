package com.rickandmortyapi.characterList.domain.entity

data class CharactersEntity(
    val characterEntities: List<CharacterResultsEntity>,
    val pages: Int,
)

data class CharacterResultsEntity(
    val id: Int,
    val name: String,
    val species: String,
    val status: String,
    val image: String,
)
