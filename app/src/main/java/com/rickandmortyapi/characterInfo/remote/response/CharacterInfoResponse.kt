package com.rickandmortyapi.characterInfo.remote.response

import com.google.gson.annotations.SerializedName
import com.rickandmortyapi.characterInfo.domain.entity.CharacterInfoEntity

data class CharacterInfoResponse(
    @SerializedName("id") val id: Int,
    @SerializedName("name") val name: String,
    @SerializedName("status") val status: String,
    @SerializedName("species") val species: String,
    @SerializedName("type") val type: String,
    @SerializedName("gender") val gender: String,
    @SerializedName("origin") val origin: Origin,
    @SerializedName("location") val location: LocationReference,
    @SerializedName("image") val image: String,
    @SerializedName("episode") val episode: List<String>,
    @SerializedName("url") val url: String,
    @SerializedName("created") val created: String,
)

data class Origin(
    @SerializedName("name") val name: String,
    @SerializedName("url") val url: String,
)

data class LocationReference(
    @SerializedName("name") val name: String,
    @SerializedName("url") val url: String,
)

fun CharacterInfoResponse.toEntity() = CharacterInfoEntity(
    id = id,
    type = type,
    gender = gender,
    name = name,
    status = status,
    species = species,
    origin = origin.name,
    location = location.name,
    image = image,
)
