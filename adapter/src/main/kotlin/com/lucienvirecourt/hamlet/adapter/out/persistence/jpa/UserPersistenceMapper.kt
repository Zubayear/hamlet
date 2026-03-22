package com.lucienvirecourt.hamlet.adapter.out.persistence.jpa

import com.lucienvirecourt.hamlet.model.user.User


object UserPersistenceMapper {
  fun User.toEntity(): UserJpaEntity {
    return UserJpaEntity(
      id = this.id,
      username = this.username,
      email = this.email,
      createdAt = this.createdAt,
      updatedAt = this.updatedAt
    )
  }

  fun UserJpaEntity.toDomain(): User {
    return User(
      id = this.id,
      username = this.username,
      email = this.email,
      createdAt = this.createdAt,
      updatedAt = this.updatedAt
    )
  }

  fun List<UserJpaEntity>.toDomain(): List<User> {
    return this.map { it.toDomain() }
  }
}
