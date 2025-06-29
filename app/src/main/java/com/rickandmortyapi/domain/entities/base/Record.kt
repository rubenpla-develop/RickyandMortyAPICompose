package com.rickandmortyapi.domain.entities.base

data class Record<out R>(
    val data: R?,
    val error: ErrorRecord?,
)
