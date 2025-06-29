package com.rickandmortyapi.utils

import com.google.gson.Gson
import com.rickandmortyapi.characterList.remote.response.CharacterListResponse
import java.io.InputStreamReader

object FakeCharacterListGenerator {
    fun loadCharactersList(): CharacterListResponse {
        // Leer el archivo JSON desde resources
        val resultsJson = loadCharacters()

        // Devolver la lista envuelta en el nuevo data class
        return CharacterListResponse(
            info = resultsJson.info,
            results = loadCharacters().results,
        )
    }

    private fun loadCharacters(): CharacterListResponse {
        val json = getJson("characters_list_json_template.json")
        return Gson().fromJson(json, CharacterListResponse::class.java)
    }

    private fun getJson(path: String): String {
        val stream = this.javaClass.classLoader?.getResourceAsStream(path)
            ?: throw IllegalArgumentException("File not found: $path")
        val reader = InputStreamReader(stream)
        val content = reader.readText()
        reader.close()
        return content
    }
}
