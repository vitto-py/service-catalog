package com.kotlinspring.service

import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Service
/*
Stereotype annotations are special annotations in Spring used to auto-detect and register beans in the application context. The base annotation is @Component, and other annotations are meta-annotations derived from it:

@Component: Generic annotation for any Spring-managed component.
@Service: Marks a class as a service provider holding business logic. It is a specialization of @Component.
@Repository: Marks a class as a data access component (CRUD operations).
@Controller: Marks a class as a web controller handling HTTP requests.
* */

@Service
class GreetingService {

    // try to reference to the message var in the yml file
    //how you get the message variable from yml? use annotation @value
    // it takes the value and populates it into the variable
    @Value("\${message}")
    lateinit var message: String
    //A lateinit var in Kotlin is a non-null mutable property (var) that you promise to initialize later



    fun retrieveGreeting(name: String) = "Hello $name, $message"
}