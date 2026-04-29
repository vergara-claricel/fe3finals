package com.example.finals.models
import java.io.Serializable

data class Student(
    val firstName: String,
    val lastName: String,
    val section: String,
    val birthdate: String,
    val address: String,
    val contact: String,
    val dream: String
) : Serializable
