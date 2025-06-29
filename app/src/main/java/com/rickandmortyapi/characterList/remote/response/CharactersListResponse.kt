package com.rickandmortyapi.characterList.remote.response

import com.google.gson.annotations.SerializedName
import com.rickandmortyapi.characterList.domain.entity.CharacterResultsEntity

data class CharacterListResponse(
    @SerializedName("info") val info: Info,
    @SerializedName("results") val results: List<CharacterInfo>,
)

data class Info(
    @SerializedName("count") val count: Int,
    @SerializedName("pages") val pages: Int,
    @SerializedName("next") val next: String?,
    @SerializedName("prev") val prev: String?,
)

data class CharacterInfo(
    @SerializedName("id") val id: Int,
    @SerializedName("name") val name: String,
    @SerializedName("status") val status: String,
    @SerializedName("species") val species: String,
    @SerializedName("type") val type: String,
    @SerializedName("gender") val gender: String,
    @SerializedName("origin") val origin: LocationReference,
    @SerializedName("location") val location: LocationReference,
    @SerializedName("image") val image: String,
    @SerializedName("episode") val episode: List<String>,
    @SerializedName("url") val url: String,
    @SerializedName("created") val created: String,
)

data class LocationReference(
    @SerializedName("name") val name: String,
    @SerializedName("url") val url: String,
)

fun CharacterInfo.toEntity() = CharacterResultsEntity(
    id = id,
    name = name,
    status = status,
    species = species,
    image = image,
)

fun List<CharacterInfo>.toEntity() = map { it.toEntity() }
