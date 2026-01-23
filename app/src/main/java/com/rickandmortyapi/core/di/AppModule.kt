package com.rickandmortyapi.core.di

import com.rickandmortyapi.data.DataSource
import com.rickandmortyapi.data.DataSourceImpl
import com.rickandmortyapi.remote.NetworkManager
import com.rickandmortyapi.remote.NetworkManagerImpl
import com.rickandmortyapi.remote.rest.RestApi
import com.rickandmortyapi.remote.rest.RestApiImpl
import com.rickandmortyapi.remote.retrofit.RetrofitApi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.Dispatchers
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun providesNetworkManager(restApi: RestApi): NetworkManager =
        NetworkManagerImpl(restApi = restApi)

    @Singleton
    @Provides
    fun providesRestApi(retrofitApi: RetrofitApi): RestApi = RestApiImpl(retrofitApi = retrofitApi)

    @Singleton
    @Provides
    fun providesDataSource(networkManager: NetworkManager): DataSource =
        DataSourceImpl(networkManager = networkManager)

    @Provides
    @Singleton
    @IODispatcher
    fun providesDispatcher() = Dispatchers.IO
}
