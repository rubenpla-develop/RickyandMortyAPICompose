package com.rickandmortyapi.core.di

import com.rickandmortyapi.characterList.domain.CharactersSource
import com.rickandmortyapi.characterList.domain.repository.CharacterRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent

@Module
@InstallIn(ViewModelComponent::class)
object HomeScreenModule {

    @Provides
    fun providesCharactersSourceFactory(characterRepository: CharacterRepository): () -> CharactersSource = {
        CharactersSource(characterRepository)
    }
}
