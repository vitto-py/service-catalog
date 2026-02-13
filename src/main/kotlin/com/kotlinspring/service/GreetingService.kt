package com.kotlinspring.service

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
    /*Instead of writting directly in the controller the function
    one can define here the logic and then inject it on GreetingController */
    fun retrieveGreeting(name: String) = "Hello $name"
}