package com.nammapustaka.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "students")
data class Student(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val className: String,      // e.g., "5A", "6B"
    val rollNumber: String,
    val totalPagesRead: Int = 0,
    val booksRead: Int = 0,
    val addedDate: Long = System.currentTimeMillis()
)
