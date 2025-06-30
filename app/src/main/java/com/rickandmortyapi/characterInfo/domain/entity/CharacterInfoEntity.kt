package com.rickandmortyapi.characterInfo.domain.entity

data class CharacterInfoEntity(
    val id: Int,
    val type: String,
    val gender: String,
    val name: String,
    val status: String,
    val species: String,
    val origin: String,
    val location: String,
    val image: String,
)
