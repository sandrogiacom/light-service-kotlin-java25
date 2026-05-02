package com.giacom.pi.light_service

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class LightServiceApplication

fun main(args: Array<String>) {
	runApplication<LightServiceApplication>(*args)
}
