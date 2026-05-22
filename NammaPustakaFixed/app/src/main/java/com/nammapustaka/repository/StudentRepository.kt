package com.nammapustaka.repository

import androidx.lifecycle.LiveData
import com.nammapustaka.data.dao.StudentDao
import com.nammapustaka.data.entity.Student

class StudentRepository(private val studentDao: StudentDao) {

    val allStudents: LiveData<List<Student>> = studentDao.getAllStudents()
    val leaderboard: LiveData<List<Student>> = studentDao.getLeaderboard()

    fun searchStudents(query: String): LiveData<List<Student>> =
        studentDao.searchStudents(query)

    suspend fun getStudentById(id: Long): Student? = studentDao.getStudentById(id)

    suspend fun addStudent(student: Student): Long = studentDao.insertStudent(student)

    suspend fun updateStudent(student: Student) = studentDao.updateStudent(student)

    suspend fun deleteStudent(student: Student) = studentDao.deleteStudent(student)

    suspend fun addPagesRead(studentId: Long, pages: Int) =
        studentDao.addPagesRead(studentId, pages)
}
