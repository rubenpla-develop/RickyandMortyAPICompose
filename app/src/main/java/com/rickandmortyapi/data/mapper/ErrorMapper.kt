package com.rickandmortyapi.data.mapper

import android.util.Log
import com.rickandmortyapi.domain.entities.base.ErrorRecord
import com.rickandmortyapi.domain.entities.base.Record
import com.rickandmortyapi.remote.RemoteException

class ErrorMapper {

    fun <T> mapRemoteErrorRecord(e: Exception): Record<T> {
        Log.e(ErrorMapper::class.simpleName, e.message.toString())
        val errorRecord: ErrorRecord = when (e) {
            is RemoteException.ClientError -> ErrorRecord.ClientError
            is RemoteException.ServerError -> ErrorRecord.ServerError
            is RemoteException.NoNetworkError -> ErrorRecord.NetworkError
            else -> ErrorRecord.GenericError
        }

        return Record(null, errorRecord)
    }

    fun <T> mapUnexpectedThrowableErrorRecord(t: Throwable): Record<T> {
        Log.e(ErrorMapper::class.simpleName, t.message.toString())
        val errorRecord: ErrorRecord = ErrorRecord.GenericError
        return Record(null, errorRecord)
    }
}
