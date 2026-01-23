package com.rickandmortyapi.data

import com.rickandmortyapi.remote.NetworkManager
import javax.inject.Inject

class DataSourceImpl @Inject constructor(
    private val networkManager: NetworkManager,
) : DataSource {
    override fun api(): NetworkManager = networkManager
}
