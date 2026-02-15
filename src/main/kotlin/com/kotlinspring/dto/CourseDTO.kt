package com.kotlinspring.dto

// DTO > data transfer object
// in dto we will represent the JSON REST Body
data class CourseDTO(
    val id: Int?,
    val name: String,
    val category: String
)

