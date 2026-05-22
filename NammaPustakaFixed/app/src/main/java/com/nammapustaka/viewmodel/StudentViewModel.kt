package com.nammapustaka.viewmodel

import android.app.Application
import androidx.lifecycle.*
import com.nammapustaka.NammaPustakaApp
import com.nammapustaka.data.entity.Student
import com.nammapustaka.repository.StudentRepository
import kotlinx.coroutines.launch

class StudentViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: StudentRepository =
        (application as NammaPustakaApp).studentRepository

    val allStudents: LiveData<List<Student>> = repository.allStudents
    val leaderboard: LiveData<List<Student>> = repository.leaderboard

    fun addStudent(student: Student) = viewModelScope.launch {
        repository.addStudent(student)
    }

    fun updateStudent(student: Student) = viewModelScope.launch {
        repository.updateStudent(student)
    }

    fun deleteStudent(student: Student) = viewModelScope.launch {
        repository.deleteStudent(student)
    }

    suspend fun getStudentById(id: Long): Student? = repository.getStudentById(id)
}
