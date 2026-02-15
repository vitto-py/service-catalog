package com.kotlinspring.controller

import com.kotlinspring.service.GreetingService
import com.ninjasquad.springmockk.MockkBean
import io.mockk.every
import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.Test

import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest
import org.springframework.test.context.ActiveProfiles
import org.springframework.test.web.servlet.client.RestTestClient
import org.springframework.test.web.servlet.client.expectBody

// UNit test is a kind of test which test only the class and method of interest 
// we want to interact with GreetingController > @RequestMapping("/v1/greetings") > "{name}"

/*
 * Mocking a service layer involves creating a simulated version of a service that 
 * mimics the behavior of a real service
 * Why This? well the GreetingController interacts with the class GreetingService > you need a copy of it
 *
 *
 * */

@WebMvcTest(controllers = [GreetingController::class])
@AutoConfigureRestTestClient
@ActiveProfiles("test")
class GreetingControllerUnitTest {

    @Autowired
    lateinit var webTestClient2: RestTestClient

    @MockkBean
    lateinit var greetingServiceMocked: GreetingService // this class must be imitated


    @Test
    fun retrieveGreeting() {
        val name = "Danieli"
        // now "every" time" GreetingService is called, it gets mocked by 
        every { greetingServiceMocked.retrieveGreeting(any()) } returns "Hello ${name}, Hello from test profile"
        val result =
            webTestClient2.get() //inits a GET HTTP request > this returns a REQ Object which can be configured further before execution
                .uri("/v1/greetings/{name}", name) //Sets the URI path with a path variable placeholder.
                .exchange() //Executes the HTTP request and returns a response object
                .expectStatus().is2xxSuccessful //Asserts that the HTTP response status, If the status is anything else, the test fails immediately
                .expectBody<String>() // a more Kotlinish syntax Specifies the expected response body type, 
                .returnResult() // Returns object containing the complete response details, including the response body accessible via result.responseBody
        Assertions.assertEquals("Hello ${name}, Hello from test profile", result.responseBody)
    }
}

