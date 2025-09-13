package com.example.subscriptionserver

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
open class SubscriptionServerApplication

fun main(args: Array<String>) {
    runApplication<SubscriptionServerApplication>(*args)
}