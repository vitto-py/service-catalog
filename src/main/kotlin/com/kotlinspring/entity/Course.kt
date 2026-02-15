package com.kotlinspring.entity

import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table

// in ENTITY we will represent the objects inside the DB
/* How to use H2
 * go to http://localhost:8080/h2-console
 * check that the URL field on loging is the same that the on in your application.yml
 * Select the table you would like
*/
@Entity
@Table(name = "Courses")
data class Course(
    @Id //makes it the PRIMARY KEY
    @GeneratedValue(strategy = GenerationType.AUTO) // Generate unique values for this column
    val id: Int?,  //nullable because it is null before persistence (only assigned by H2 when you save the identity)
    val name: String,
    val category: String
)
