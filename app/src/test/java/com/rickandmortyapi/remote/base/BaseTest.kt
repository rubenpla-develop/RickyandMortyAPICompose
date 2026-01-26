// app/src/test/java/com/rickandmortyapi/remote/base/BaseTest.kt
package com.rickandmortyapi.remote.base

import com.google.gson.Gson
import com.google.gson.GsonBuilder
import com.rickandmortyapi.remote.rest.RestApi
import com.rickandmortyapi.remote.rest.RestApiImpl
import com.rickandmortyapi.remote.retrofit.RetrofitApi
import com.rickandmortyapi.remote.retrofit.RetrofitInterceptor
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import okhttp3.mockwebserver.SocketPolicy
import org.junit.After
import org.junit.Before
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.io.InputStreamReader
import java.util.concurrent.TimeUnit

abstract class BaseTest {

    protected val server: MockWebServer = MockWebServer()
    protected lateinit var restApi: RestApi

    @Before
    fun setup() {
        server.start()
        restApi = RestApiImpl(configureRetrofitApi())
    }

    fun <T> getExpectedResponse(path: String, response: Class<T>): T =
        Gson().fromJson(getJson(path), response)

    fun getResponse(path: String, responseCode: Int) {
        server.enqueue(MockResponse().setBody(getJson(path)).setResponseCode(responseCode))
    }

    fun getTimeout() {
        server.enqueue(MockResponse().setSocketPolicy(SocketPolicy.NO_RESPONSE))
    }

    private fun getJson(path: String): String {
        val stream = this.javaClass.classLoader?.getResourceAsStream(path)
            ?: throw IllegalArgumentException("File not found: $path")
        return InputStreamReader(stream).use { it.readText() }
    }

    private fun configureRetrofitApi(): RetrofitApi =
        Retrofit.Builder()
            .baseUrl(server.url("/"))
            .addConverterFactory(GsonConverterFactory.create(GsonBuilder().create()))
            .client(getOkHttpClient())
            .build()
            .create(RetrofitApi::class.java)

    private fun getOkHttpClient(): OkHttpClient =
        OkHttpClient.Builder()
            .readTimeout(10, TimeUnit.SECONDS)
            .writeTimeout(10, TimeUnit.SECONDS)
            .connectTimeout(10, TimeUnit.SECONDS)
            .addInterceptor(RetrofitInterceptor())
            .addNetworkInterceptor(
                HttpLoggingInterceptor().apply { level = HttpLoggingInterceptor.Level.BODY },
            )
            .build()

    @After
    fun tearDown() {
        server.shutdown()
    }
}
