package com.codesroots.domain.usecase

import com.codesroots.data.models.request.auth.signup.SignupRequest
import com.codesroots.data.repo.IAuthRepository



class SignupUseCase(private val repository: IAuthRepository) {
    suspend operator fun invoke(requestBody: SignupRequest) = repository.signup(requestBody)
}