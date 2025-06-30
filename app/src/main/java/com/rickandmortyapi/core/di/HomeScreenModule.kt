package com.rickandmortyapi.core.di

import com.rickandmortyapi.characterList.domain.CharactersSource
import com.rickandmortyapi.characterList.domain.repository.CharacterRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object HomeScreenModule {

    @Provides
    fun providesCharactersSource(characterRepository: CharacterRepository) =
        CharactersSource(characterRepository)
}
