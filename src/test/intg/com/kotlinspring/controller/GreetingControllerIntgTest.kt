package com.kotlinspring.controller


import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient
// import org.springframework.test.web.reactive.server.WebTestClient
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.test.context.ActiveProfiles
import org.springframework.test.web.servlet.client.RestTestClient
import org.springframework.test.web.servlet.client.expectBody

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
@AutoConfigureRestTestClient
class GreetingControllerIntgTest {

    @Autowired
    lateinit var webTestClient2: RestTestClient

    @Test
    fun retrieveGreeting() {
        val name = "Danieli"
        val result =
            webTestClient2.get() //inits a GET HTTP request > this returns a REQ Object which can be configured further before execution
                .uri("/v1/greetings/{name}", name) //Sets the URI path with a path variable placeholder.
                .exchange() //Executes the HTTP request and returns a response object
                .expectStatus().is2xxSuccessful //Asserts that the HTTP response status, If the status is anything else, the test fails immediately
                // .expectBody(String::class.java) 
                .expectBody<String>() // a more Kotlinish syntax Specifies the expected response body type, 
                .returnResult() // Returns object containing the complete response details, including the response body accessible via result.responseBody
        Assertions.assertEquals("Hello ${name}, Hello from test profile", result.responseBody)
    }
}
