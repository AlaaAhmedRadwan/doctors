package com.codesroots.domain.usecase.home


import com.codesroots.data.GraphqlRequest
import com.codesroots.data.models.request.home.userinfo.GetUserInfoRequest
import com.codesroots.data.repo.home.HomeReportsRepository


class UserInfoUseCase(private val repository: HomeReportsRepository) {
    suspend operator fun invoke(body: GraphqlRequest<GetUserInfoRequest>) = repository.getHomeUserInfo(body)

}