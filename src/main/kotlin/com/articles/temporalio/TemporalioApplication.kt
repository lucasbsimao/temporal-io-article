package com.articles.temporalio

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class TemporalioApplication

fun main(args: Array<String>) {
	runApplication<TemporalioApplication>(*args)
}
