package com.nammapustaka.repository

import androidx.lifecycle.LiveData
import com.nammapustaka.data.dao.BookDao
import com.nammapustaka.data.entity.Book
import com.nammapustaka.data.entity.BookCategory
import java.util.UUID

class BookRepository(private val bookDao: BookDao) {

    val allBooks: LiveData<List<Book>> = bookDao.getAllBooks()
    val availableBooks: LiveData<List<Book>> = bookDao.getAvailableBooks()

    fun getBooksByCategory(category: BookCategory): LiveData<List<Book>> =
        bookDao.getBooksByCategory(category)

    fun searchBooks(query: String): LiveData<List<Book>> =
        bookDao.searchBooks(query)

    suspend fun getBookById(id: Long): Book? = bookDao.getBookById(id)

    suspend fun getBookByQRCode(qrCode: String): Book? = bookDao.getBookByQRCode(qrCode)

    suspend fun addBook(book: Book): Long {
        // Auto-generate QR code if not provided
        val bookWithQR = if (book.qrCode.isBlank()) {
            book.copy(qrCode = "PUSTAKA-${UUID.randomUUID()}")
        } else book
        return bookDao.insertBook(bookWithQR)
    }

    suspend fun updateBook(book: Book) = bookDao.updateBook(book)

    suspend fun deleteBook(book: Book) = bookDao.deleteBook(book)

    suspend fun setAvailability(bookId: Long, available: Boolean) =
        bookDao.updateAvailability(bookId, available)

    suspend fun getTotalCount(): Int = bookDao.getTotalBookCount()
    suspend fun getAvailableCount(): Int = bookDao.getAvailableBookCount()
}
