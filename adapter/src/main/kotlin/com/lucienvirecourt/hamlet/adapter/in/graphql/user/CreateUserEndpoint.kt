package com.lucienvirecourt.hamlet.adapter.`in`.graphql.user

import com.lucienvirecourt.hamlet.adapter.`in`.graphql.user.UserMapper.toUser
import com.lucienvirecourt.hamlet.application.port.`in`.CreateUserUseCase
import com.netflix.graphql.dgs.DgsComponent
import com.netflix.graphql.dgs.DgsMutation
import com.netflix.graphql.dgs.InputArgument

@DgsComponent
class CreateUserEndpoint(
  private val createUserUseCase: CreateUserUseCase,
) {

  @DgsMutation
  fun createUser(
    @InputArgument createUserRequest: CreateUserRequest
  ): UserResponse {
    println(createUserRequest)

    val user = createUserRequest.toUser()
    val created = createUserUseCase.createUser(user)
    return UserResponse(
      id = created.id,
      username = created.username,
      email = created.email,
      createdAt = created.createdAt.toString(),
    )
  }
}
