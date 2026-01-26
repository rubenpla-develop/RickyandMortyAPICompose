package com.rickandmortyapi.characterList.data.mapper

import android.util.Log
import com.rickandmortyapi.data.mapper.ErrorMapper
import com.rickandmortyapi.domain.entities.base.ErrorRecord
import com.rickandmortyapi.remote.RemoteException
import io.kotest.matchers.nulls.shouldBeNull
import io.kotest.matchers.shouldBe
import io.mockk.every
import io.mockk.mockkStatic
import io.mockk.unmockkStatic
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test

class ErrorMapperTest {

    private val sut = ErrorMapper()

    @BeforeEach
    fun setUp() {
        // Mock android.util.Log static calls for JVM unit tests
        mockkStatic(Log::class)

        // Cover common overloads used in production code
        every { Log.e(any(), any<String>()) } returns 0
        every { Log.e(any(), any<String>(), any()) } returns 0
    }

    @AfterEach
    fun tearDown() {
        unmockkStatic(Log::class)
    }

    @Test
    fun `mapRemoteErrorRecord maps ClientError to ErrorRecord_ClientError`() {
        val record = sut.mapRemoteErrorRecord<Any>(RemoteException.ClientError("401"))

        record.data.shouldBeNull()
        record.error shouldBe ErrorRecord.ClientError
    }

    @Test
    fun `mapRemoteErrorRecord maps ServerError to ErrorRecord_ServerError`() {
        val record = sut.mapRemoteErrorRecord<Any>(RemoteException.ServerError("500"))

        record.data.shouldBeNull()
        record.error shouldBe ErrorRecord.ServerError
    }

    @Test
    fun `mapRemoteErrorRecord maps NoNetworkError to ErrorRecord_NetworkError`() {
        val record = sut.mapRemoteErrorRecord<Any>(RemoteException.NoNetworkError("no network"))

        record.data.shouldBeNull()
        record.error shouldBe ErrorRecord.NetworkError
    }

    @Test
    fun `mapRemoteErrorRecord maps GenericError to ErrorRecord_GenericError`() {
        val record = sut.mapRemoteErrorRecord<Any>(RemoteException.GenericError("unknown"))

        record.data.shouldBeNull()
        record.error shouldBe ErrorRecord.GenericError
    }

    @Test
    fun `mapRemoteErrorRecord maps non RemoteException to ErrorRecord_GenericError`() {
        val record = sut.mapRemoteErrorRecord<Any>(IllegalStateException("boom"))

        record.data.shouldBeNull()
        record.error shouldBe ErrorRecord.GenericError
    }

    @Test
    fun `mapUnexpectedThrowableErrorRecord always maps to ErrorRecord_GenericError`() {
        val record = sut.mapUnexpectedThrowableErrorRecord<Any>(RuntimeException("boom"))

        record.data.shouldBeNull()
        record.error shouldBe ErrorRecord.GenericError
    }
}
