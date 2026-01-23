package com.rickandmortyapi.core.di

import com.rickandmortyapi.characterInfo.data.mapper.CharacterInfoMapper
import com.rickandmortyapi.characterInfo.data.repository.CharacterInfoRepositoryImpl
import com.rickandmortyapi.characterInfo.domain.repository.CharacterInfoRepository
import com.rickandmortyapi.characterList.data.mapper.CharactersMapper
import com.rickandmortyapi.characterList.data.repository.CharacterRepositoryImpl
import com.rickandmortyapi.characterList.domain.repository.CharacterRepository
import com.rickandmortyapi.data.DataSource
import com.rickandmortyapi.data.mapper.ErrorMapper
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Singleton
    @Provides
    fun providesCharacterRepository(
        dataSource: DataSource,
        charactersMapper: CharactersMapper,
        errorMapper: ErrorMapper,
    ): CharacterRepository =
        CharacterRepositoryImpl(
            dataSource = dataSource,
            charactersMapper = charactersMapper,
            errorMapper = errorMapper,
        )

    @Singleton
    @Provides
    fun providesCharacterInfoRepository(
        dataSource: DataSource,
        characterDetailMapper: CharacterInfoMapper,
        errorMapper: ErrorMapper,
    ): CharacterInfoRepository =
        CharacterInfoRepositoryImpl(
            dataSource = dataSource,
            characterDetailMapper = characterDetailMapper,
            errorMapper = errorMapper,
        )

    @Provides
    fun provideCharactersMapper(): CharactersMapper = CharactersMapper()

    @Provides
    fun provideCharacterInfoMapper(): CharacterInfoMapper = CharacterInfoMapper()

    @Provides
    fun provideErrorMapper(): ErrorMapper = ErrorMapper()
}
