package com.lucienvirecourt.hamlet.adapter.`in`.rest

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/v1/name")
class SomeController {

  @GetMapping
  fun getName(): String {
    return "kil-bil"
  }
}
