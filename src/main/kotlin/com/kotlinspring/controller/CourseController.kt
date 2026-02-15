package com.kotlinspring.controller


import com.kotlinspring.dto.CourseDTO
import com.kotlinspring.service.CourseService
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController


//1. I need to expose the endpoint (exposable)
@RestController
//2. give it an endpoint
@RequestMapping("/v1/courses")
//6. Inject the service CourseService > in service/
class CourseController(val courseService: CourseService) {

    //3. Create the post endpoint
    @PostMapping
    //4. give it a response status
    @ResponseStatus(HttpStatus.CREATED)
    //5. the var comes from the body of the http Request (READ IT)
    fun addCourse(@RequestBody courseDTO: CourseDTO): CourseDTO {
        return courseService.addCourse(courseDTO)

    }
}
