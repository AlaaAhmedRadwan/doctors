package com.codesroots.domain.usecase.auth

import com.codesroots.data.models.request.auth.forgotpassword.ForgotPasswordRequest
import com.codesroots.data.models.request.auth.resetpassword.ResetPasswordRequest
import com.codesroots.data.models.request.auth.signup.SignupRequest
import com.codesroots.data.repo.auth.IAuthDataSource
import com.codesroots.data.repo.auth.IAuthRepository



class ResetPasswordUseCase(private val repository: IAuthRepository) {
    suspend operator fun invoke(requestBody: ResetPasswordRequest) = repository.resetPassword(requestBody)
}