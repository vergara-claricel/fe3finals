package com.example.finals.models

import androidx.lifecycle.ViewModel

class StudentViewModel : ViewModel (){
    val students = mutableListOf<Student>()

    fun addStudent(student: Student) {
        students.add(student)
    }
}