package com.nammapustaka.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

enum class BookCategory { STORY, SCIENCE, HISTORY, KANNADA, MATHEMATICS, OTHER }

@Entity(tableName = "books")
data class Book(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String,
    val author: String,
    val category: BookCategory = BookCategory.OTHER,
    val coverImagePath: String? = null,   // Local file path for cover photo
    val totalPages: Int = 0,
    val qrCode: String = "",              // Unique QR identifier
    val isAvailable: Boolean = true,
    val addedDate: Long = System.currentTimeMillis(),
    val description: String = ""
)
