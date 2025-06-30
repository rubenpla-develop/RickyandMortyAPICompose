package com.rickandmortyapi.core.di

import com.rickandmortyapi.characterInfo.domain.repository.CharacterInfoRepository
import com.rickandmortyapi.characterInfo.domain.usecase.GetCharacterInfoUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent

@Module
@InstallIn(ViewModelComponent::class)
object CharacterInfoModule {

    @Provides
    fun providesGetCharacterInfoUseCase(characterInfoRepository: CharacterInfoRepository) =
        GetCharacterInfoUseCase(characterInfoRepository)
}
