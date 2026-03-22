package com.lucienvirecourt.bootstrap

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.persistence.autoconfigure.EntityScan
import org.springframework.boot.runApplication
import org.springframework.data.jpa.repository.config.EnableJpaRepositories

@SpringBootApplication(scanBasePackages = ["com.lucienvirecourt.hamlet"])
@EnableJpaRepositories(basePackages = ["com.lucienvirecourt.hamlet"])
@EntityScan(basePackages = ["com.lucienvirecourt.hamlet"])
class BootstrapApplication

fun main(args: Array<String>) {
  runApplication<BootstrapApplication>(*args)
}
