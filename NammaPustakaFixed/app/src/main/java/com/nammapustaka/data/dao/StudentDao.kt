package com.nammapustaka.data.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.nammapustaka.data.entity.Student

@Dao
interface StudentDao {

    @Query("SELECT * FROM students ORDER BY name ASC")
    fun getAllStudents(): LiveData<List<Student>>

    @Query("SELECT * FROM students ORDER BY totalPagesRead DESC LIMIT 20")
    fun getLeaderboard(): LiveData<List<Student>>

    @Query("SELECT * FROM students WHERE id = :id")
    suspend fun getStudentById(id: Long): Student?

    @Query("SELECT * FROM students WHERE name LIKE '%' || :query || '%' OR rollNumber LIKE '%' || :query || '%'")
    fun searchStudents(query: String): LiveData<List<Student>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertStudent(student: Student): Long

    @Update
    suspend fun updateStudent(student: Student)

    @Delete
    suspend fun deleteStudent(student: Student)

    @Query("UPDATE students SET totalPagesRead = totalPagesRead + :pages, booksRead = booksRead + 1 WHERE id = :studentId")
    suspend fun addPagesRead(studentId: Long, pages: Int)
}
