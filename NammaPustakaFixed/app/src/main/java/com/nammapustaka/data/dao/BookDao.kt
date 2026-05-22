package com.nammapustaka.data.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.nammapustaka.data.entity.Book
import com.nammapustaka.data.entity.BookCategory

@Dao
interface BookDao {

    @Query("SELECT * FROM books ORDER BY addedDate DESC")
    fun getAllBooks(): LiveData<List<Book>>

    @Query("SELECT * FROM books WHERE category = :category ORDER BY title ASC")
    fun getBooksByCategory(category: BookCategory): LiveData<List<Book>>

    @Query("SELECT * FROM books WHERE isAvailable = 1 ORDER BY title ASC")
    fun getAvailableBooks(): LiveData<List<Book>>

    @Query("""
        SELECT * FROM books
        WHERE title LIKE '%' || :query || '%'
        OR author LIKE '%' || :query || '%'
        ORDER BY title ASC
    """)
    fun searchBooks(query: String): LiveData<List<Book>>

    @Query("SELECT * FROM books WHERE id = :id")
    suspend fun getBookById(id: Long): Book?

    @Query("SELECT * FROM books WHERE qrCode = :qrCode LIMIT 1")
    suspend fun getBookByQRCode(qrCode: String): Book?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBook(book: Book): Long

    @Update
    suspend fun updateBook(book: Book)

    @Delete
    suspend fun deleteBook(book: Book)

    @Query("UPDATE books SET isAvailable = :available WHERE id = :bookId")
    suspend fun updateAvailability(bookId: Long, available: Boolean)

    @Query("SELECT COUNT(*) FROM books")
    suspend fun getTotalBookCount(): Int

    @Query("SELECT COUNT(*) FROM books WHERE isAvailable = 1")
    suspend fun getAvailableBookCount(): Int
}
