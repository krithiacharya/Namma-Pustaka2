package com.nammapustaka

import android.app.Application
import com.nammapustaka.data.AppDatabase
import com.nammapustaka.repository.BookRepository
import com.nammapustaka.repository.ReviewRepository
import com.nammapustaka.repository.StudentRepository
import com.nammapustaka.repository.TransactionRepository

class NammaPustakaApp : Application() {

    val database by lazy { AppDatabase.getDatabase(this) }
    val bookRepository by lazy { BookRepository(database.bookDao()) }
    val studentRepository by lazy { StudentRepository(database.studentDao()) }
    val transactionRepository by lazy { TransactionRepository(database.transactionDao()) }
    val reviewRepository by lazy { ReviewRepository(database.reviewDao()) }
}
