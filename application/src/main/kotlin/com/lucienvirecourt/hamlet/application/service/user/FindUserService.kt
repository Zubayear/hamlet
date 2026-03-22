package com.lucienvirecourt.hamlet.application.service.user

import com.lucienvirecourt.hamlet.application.port.`in`.GetUserUseCase
import com.lucienvirecourt.hamlet.application.port.out.persistence.UserRepository
import com.lucienvirecourt.hamlet.model.user.User

class FindUserService(
  private val userRepository: UserRepository
) : GetUserUseCase {
  override fun getUser(id: Long): User? {
    return userRepository.query(id)
  }

  override fun getUsers(): List<User> {
    return userRepository.query()
  }
}
