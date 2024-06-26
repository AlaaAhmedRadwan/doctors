package com.codesroots.domain.usecase.auth

import com.codesroots.data.models.request.auth.forgotpassword.ForgotPasswordRequest
import com.codesroots.data.models.request.auth.signup.SignupRequest
import com.codesroots.data.repo.auth.IAuthRepository



class ForgotPasswordUseCase(private val repository: IAuthRepository) {
    suspend operator fun invoke(requestBody: ForgotPasswordRequest) = repository.forgotPassword(requestBody)
}