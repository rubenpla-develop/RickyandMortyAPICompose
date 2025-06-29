package com.rickandmortyapi.data

import com.rickandmortyapi.remote.NetworkManager

interface DataSource {
    fun api(): NetworkManager
}
