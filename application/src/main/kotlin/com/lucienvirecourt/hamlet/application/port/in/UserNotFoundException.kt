package com.lucienvirecourt.hamlet.application.port.`in`

class UserNotFoundException(id: Long) : RuntimeException("User not found with id $id")
