package com.rickandmortyapi.domain.base

import com.rickandmortyapi.domain.entities.base.Record

abstract class BaseUseCase<in Request, Result> {

    suspend operator fun invoke(request: Request): Record<Result> {
        return run(request)
    }

    protected abstract suspend fun run(request: Request): Record<Result>
}
