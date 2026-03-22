package com.lucienvirecourt.hamlet.adapter.out.persistence.jpa

import com.lucienvirecourt.hamlet.adapter.out.persistence.jpa.UserPersistenceMapper.toDomain
import com.lucienvirecourt.hamlet.adapter.out.persistence.jpa.UserPersistenceMapper.toEntity
import com.lucienvirecourt.hamlet.application.port.out.persistence.UserRepository
import com.lucienvirecourt.hamlet.model.user.User
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Repository

@Repository
class JpaUserRepository(
  private val springDataRepository: JpaUserSpringDataRepository
) : UserRepository {
  override fun save(user: User): User {
    val entity = user.toEntity()
    val saved = springDataRepository.save(entity)
    return saved.toDomain()
  }

  override fun query(id: Long): User? {
    return springDataRepository.findByIdOrNull(id)?.toDomain()
  }

  override fun query(): List<User> {
    return springDataRepository.findAll().toDomain()
  }
}
