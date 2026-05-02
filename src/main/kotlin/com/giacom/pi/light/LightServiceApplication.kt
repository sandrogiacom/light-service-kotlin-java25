package com.giacom.pi.light

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.scheduling.annotation.EnableScheduling

@SpringBootApplication
@EnableScheduling
class LightServiceApplication

fun main(args: Array<String>) {
    System.setProperty("user.timezone", "America/Sao_Paulo")
    runApplication<LightServiceApplication>(*args)
}
