package com.lucienvirecourt.hamlet.config

import com.lucienvirecourt.hamlet.application.port.`in`.CreateUserUseCase
import com.lucienvirecourt.hamlet.application.port.`in`.GetUserUseCase
import com.lucienvirecourt.hamlet.application.port.out.persistence.UserRepository
import com.lucienvirecourt.hamlet.application.service.user.CreateUserService
import com.lucienvirecourt.hamlet.application.service.user.FindUserService
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class BeanConfiguration(
  // These are implemented by your JPA adapters
  // (annotated with @Repository in the adapter module)
  private val userRepository: UserRepository,
) {

  @Bean
  fun createUserUseCase(): CreateUserUseCase {
    return CreateUserService(userRepository)
  }

  @Bean
  fun getUserUseCase(): GetUserUseCase {
    return FindUserService(userRepository)
  }
}
