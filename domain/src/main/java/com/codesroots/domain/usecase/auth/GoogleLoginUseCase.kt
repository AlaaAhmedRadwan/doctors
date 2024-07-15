package com.codesroots.domain.usecase.auth

import com.codesroots.data.models.request.auth.google.GoogleLoginRequest
import com.codesroots.data.models.request.auth.login.LoginRequest
import com.codesroots.data.repo.auth.IAuthRepository


class GoogleLoginUseCase(private val repository: IAuthRepository) {
    suspend operator fun invoke(requestBody: GoogleLoginRequest) = repository.googleLogin(requestBody)
}