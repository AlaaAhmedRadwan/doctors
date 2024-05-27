package com.codesroots.domain.usecase.auth

import com.codesroots.data.models.request.auth.signup.SignupRequest
import com.codesroots.data.repo.auth.IAuthRepository



class SignupUseCase(private val repository: IAuthRepository) {
    suspend operator fun invoke(requestBody: SignupRequest) = repository.signup(requestBody)
}