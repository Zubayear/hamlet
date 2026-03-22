package com.lucienvirecourt.hamlet.application.port.out.persistence

import com.lucienvirecourt.hamlet.model.user.User

interface UserRepository {
  fun save(user: User): User
  fun query(id: Long): User?
  fun query(): List<User>
}
