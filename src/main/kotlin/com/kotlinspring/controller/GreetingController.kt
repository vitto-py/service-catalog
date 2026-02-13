package com.kotlinspring.controller

import com.kotlinspring.service.GreetingService
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController


@RestController //make a class to exposing point
@RequestMapping("/v1/greetings") //to provide the end point
// for lesson 2, INJECTION
// expand the class with (val greetingService: GreetingService)
class GreetingController(val greetingService: GreetingService) {

    @GetMapping("/{name}")
    fun retrieveGreeting(@PathVariable("name") name: String): String {
        return greetingService.retrieveGreeting(name)
        //return "hello $name"
    }
}