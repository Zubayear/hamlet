package com.lucienvirecourt.hamlet.bootstrap

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.persistence.autoconfigure.EntityScan
import org.springframework.boot.runApplication
import org.springframework.data.jpa.repository.config.EnableJpaRepositories

@SpringBootApplication
//@EnableJpaRepositories(basePackages = ["com.lucienvirecourt.hamlet"])
//@EntityScan(basePackages = ["com.lucienvirecourt.hamlet"])
open class BootstrapApplication

fun main(args: Array<String>) {
  runApplication<BootstrapApplication>(*args)
}
