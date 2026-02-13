package com.kotlinspring.controller

import com.kotlinspring.service.GreetingService
import mu.KLogging
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController


@RestController //make a class to exposing point
@RequestMapping("/v1/greetings") //to provide the end point
class GreetingController(val greetingService: GreetingService) {
    // create an instance of the Logger
    companion object : KLogging()

    @GetMapping("/{name}")
    fun retrieveGreeting(@PathVariable("name") name: String): String {
        // print logging in the console
        logger.info("Name is $name")
        return greetingService.retrieveGreeting(name)
        //return "hello $name"
    }
}
