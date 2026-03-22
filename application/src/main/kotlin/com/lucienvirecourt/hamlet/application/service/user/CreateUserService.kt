package com.lucienvirecourt.hamlet.application.service.user

import com.lucienvirecourt.hamlet.application.port.`in`.CreateUserUseCase
import com.lucienvirecourt.hamlet.application.port.out.persistence.UserRepository
import com.lucienvirecourt.hamlet.model.user.User

class CreateUserService(
  private val userRepository: UserRepository
) : CreateUserUseCase {
  override fun createUser(user: User): User {
    userRepository.save(user)
    return user
  }
}
