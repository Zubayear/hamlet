package com.lucienvirecourt.hamlet.model.user

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class UserTest {
  @Test
  fun demoUser() {
    val user = User(email = "temp@gmail.com")

    assertThat { user.id == 0L }
    assertThat { user.email == "temp@gmail.com" }
  }
}
