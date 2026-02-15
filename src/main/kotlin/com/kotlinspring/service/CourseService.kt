package com.kotlinspring.service

import com.kotlinspring.dto.CourseDTO
import com.kotlinspring.entity.Course
import mu.KLogging
import org.springframework.stereotype.Service


//1. Annotate it as a Service
@Service
//3. Inject the repository 
class CourseService(val courseRepository: com.kotlinspring.repository.CourseRepository) {
    //4. Add a Logger
    companion object : KLogging()

    //2.a get the body of the request
    fun addCourse(courseDTO: CourseDTO): CourseDTO {

        // convert the courseDTO into an courseEntity (database) object
        val courseEntity = courseDTO.let {
            // here it is null because it will generated when inserted into DB
            Course(null, it.name, it.category)
        }
        //save/store this RECORD
        courseRepository.save(courseEntity)

        // log the courseEntity
        logger.info("Saved course $courseEntity")

        // return a CourseDTO, convert courseEntity inot CourseDTO
        return courseEntity.let {
            CourseDTO(it.id, it.name, it.category)
        }

    }
}
