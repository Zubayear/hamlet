package com.lucienvirecourt.hamlet.adapter.`in`.graphql.user

import com.lucienvirecourt.hamlet.model.user.User
import java.time.LocalDateTime

object UserMapper {
  fun CreateUserRequest.toUser(): User {
    return User(
      username = username,
      email = email,
      createdAt = LocalDateTime.now(),
      updatedAt = LocalDateTime.now()
    )
  }

  fun User.toResponse(): UserResponse {
    return UserResponse(
      id = this.id,
      username = this.username,
      email = this.email,
      createdAt = this.createdAt.toString()
    )
  }

  fun List<User>.toResponse() = map { it.toResponse() }
}
