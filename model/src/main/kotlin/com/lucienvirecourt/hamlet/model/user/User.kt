package com.lucienvirecourt.hamlet.model.user

import java.time.LocalDateTime

data class User(
  val id: Long = 0,
  val username: String = "",
  val email: String = "",
  val createdAt: LocalDateTime = LocalDateTime.now(),
  val updatedAt: LocalDateTime = LocalDateTime.now()
)
