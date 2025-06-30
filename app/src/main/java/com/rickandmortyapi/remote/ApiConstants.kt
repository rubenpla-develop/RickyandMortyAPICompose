package com.rickandmortyapi.remote

object ApiConstants {
    const val BASE_URL = "https://rickandmortyapi.com/api/"
    const val TIMEOUT = 30L
    const val PAGE_SIZE = 20

    const val STATUS_CODE_500_INTERNAL_ERROR = 500
    const val STATUS_CODE_409_MISSING_QUERY_PARAM = 409 // Missing API/Hash/Timestamp query param
    const val STATUS_CODE_401_INVALID = 401 // Invalid Referrer

    // Invalid Hash: Occurs when a ts, hash, and apikey parameter are sent but the hash is not valid per the above hash generation rule..
    const val STATUS_CODE_405_METHOD_NOT_ALLOWED = 405 // Method Not Allowed: Occurs when an API endpoint is accessed using an HTTP verb which is not allowed for that endpoint.
    const val STATUS_CODE_403_FORBIDDEN = 403 // Forbidden: Occurs when a user with an otherwise authenticated request attempts to access an endpoint which they do not have access to.
}
