package com.foodmarket

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class FoodMarketApplication

fun main(args: Array<String>) {
    runApplication<FoodMarketApplication>(*args)
}
