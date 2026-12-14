package com.devoam27.footbook

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class FootbookApplication

fun main(args: Array<String>) {
	runApplication<FootbookApplication>(*args)
}
