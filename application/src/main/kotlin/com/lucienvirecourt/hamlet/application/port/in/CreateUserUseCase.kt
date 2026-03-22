package com.lucienvirecourt.hamlet.application.port.`in`

import com.lucienvirecourt.hamlet.model.user.User

interface CreateUserUseCase {
  fun createUser(user: User): User
}
