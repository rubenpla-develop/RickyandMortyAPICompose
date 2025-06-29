package com.rickandmortyapi.remote

import com.rickandmortyapi.remote.rest.RestApi

interface NetworkManager {
    fun restApi(): RestApi
}
