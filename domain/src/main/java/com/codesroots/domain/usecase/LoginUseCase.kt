package com.codesroots.domain.usecase

import com.codesroots.data.models.request.auth.login.LoginRequest
import com.codesroots.data.repo.IAuthRepository


class LoginUseCase(private val repository: IAuthRepository) {
    suspend operator fun invoke(requestBody: LoginRequest) = repository.login(requestBody)
}