package com.rickandmortyapi.data

import com.rickandmortyapi.remote.NetworkManager
import com.rickandmortyapi.remote.NetworkManagerImpl
import com.rickandmortyapi.remote.rest.RestApi
import javax.inject.Inject

class DataSourceImpl @Inject constructor(private val restApi: RestApi) : DataSource {
    override fun api(): NetworkManager = NetworkManagerImpl(restApi = restApi)
}
