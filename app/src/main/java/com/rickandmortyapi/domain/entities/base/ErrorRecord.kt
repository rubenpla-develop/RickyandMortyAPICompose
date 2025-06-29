package com.rickandmortyapi.domain.entities.base

sealed class ErrorRecord {
    data object ClientError : ErrorRecord()
    data object ServerError : ErrorRecord()
    data object NetworkError : ErrorRecord()
    data object GenericError : ErrorRecord()
}
