package com.lucienvirecourt.hamlet.adapter.`in`.graphql.user

import com.lucienvirecourt.hamlet.adapter.`in`.graphql.user.UserMapper.toResponse
import com.lucienvirecourt.hamlet.application.port.`in`.GetUserUseCase
import com.netflix.graphql.dgs.DgsComponent
import com.netflix.graphql.dgs.DgsQuery
import com.netflix.graphql.dgs.InputArgument

@DgsComponent
class GetUserEndpoint(
  private val useCase: GetUserUseCase
) {

  @DgsQuery(field = "user")
  fun getUser(
    @InputArgument id: Long
  ): UserResponse {
    return useCase.getUser(id)?.toResponse() ?: UserResponse()
  }

  @DgsQuery(field = "users")
  fun getUsers(): List<UserResponse> {
    return useCase.getUsers()
      .toResponse()
  }
}
