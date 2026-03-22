package com.lucienvirecourt.hamlet.application.port.`in`

import com.lucienvirecourt.hamlet.model.user.User

interface GetUserUseCase {
  fun getUser(id: Long): User?
  fun getUsers(): List<User>
}
