package com.rickandmortyapi.core.di

import com.rickandmortyapi.characterList.data.repository.CharacterRepositoryImpl
import com.rickandmortyapi.characterList.domain.repository.CharacterRepository
import com.rickandmortyapi.data.DataSource
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Provides
    fun providesCharacterRepository(dataSource: DataSource): CharacterRepository =
        CharacterRepositoryImpl(dataSource = dataSource)
}
