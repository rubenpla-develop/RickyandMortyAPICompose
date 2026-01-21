package com.rickandmortyapi.core.di

import com.rickandmortyapi.data.DataSource
import com.rickandmortyapi.data.DataSourceImpl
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

//    @Provides
//    fun providesContext(@ApplicationContext context: Context) = context

    @Singleton
    @Provides
    fun providesRestApi(retrofitApi: RetrofitApi): RestApi = RestApiImpl(retrofitApi = retrofitApi)

    @Singleton
    @Provides
    fun providesDataSource(restApi: RestApi): DataSource = DataSourceImpl(restApi = restApi)

    @Provides
    @Singleton
    @IODispatcher
    fun providesDispatcher() = Dispatchers.IO
}
