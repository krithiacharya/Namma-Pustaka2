package com.nammapustaka.data.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.nammapustaka.data.entity.Transaction

data class TransactionWithDetails(
    val transactionId: Long,
    val bookId: Long,
    val bookTitle: String,
    val bookAuthor: String,
    val studentId: Long,
    val studentName: String,
    val className: String,
    val issueDate: Long,
    val dueDate: Long,
    val returnDate: Long?,
    val isReturned: Boolean
)

@Dao
interface TransactionDao {

    @Query("""
        SELECT t.id as transactionId, t.bookId, b.title as bookTitle, b.author as bookAuthor,
               t.studentId, s.name as studentName, s.className,
               t.issueDate, t.dueDate, t.returnDate, t.isReturned
        FROM transactions t
        JOIN books b ON t.bookId = b.id
        JOIN students s ON t.studentId = s.id
        ORDER BY t.issueDate DESC
    """)
    fun getAllTransactionsWithDetails(): LiveData<List<TransactionWithDetails>>

    @Query("""
        SELECT t.id as transactionId, t.bookId, b.title as bookTitle, b.author as bookAuthor,
               t.studentId, s.name as studentName, s.className,
               t.issueDate, t.dueDate, t.returnDate, t.isReturned
        FROM transactions t
        JOIN books b ON t.bookId = b.id
        JOIN students s ON t.studentId = s.id
        WHERE t.isReturned = 0
        ORDER BY t.dueDate ASC
    """)
    fun getActiveTransactionsWithDetails(): LiveData<List<TransactionWithDetails>>

    @Query("""
        SELECT t.id as transactionId, t.bookId, b.title as bookTitle, b.author as bookAuthor,
               t.studentId, s.name as studentName, s.className,
               t.issueDate, t.dueDate, t.returnDate, t.isReturned
        FROM transactions t
        JOIN books b ON t.bookId = b.id
        JOIN students s ON t.studentId = s.id
        WHERE t.isReturned = 0 AND t.dueDate < :currentTime
        ORDER BY t.dueDate ASC
    """)
    fun getOverdueTransactions(currentTime: Long = System.currentTimeMillis()): LiveData<List<TransactionWithDetails>>

    @Query("SELECT * FROM transactions WHERE studentId = :studentId ORDER BY issueDate DESC")
    fun getTransactionsByStudent(studentId: Long): LiveData<List<Transaction>>

    @Query("SELECT * FROM transactions WHERE bookId = :bookId AND isReturned = 0 LIMIT 1")
    suspend fun getActiveTransactionForBook(bookId: Long): Transaction?

    @Insert
    suspend fun insertTransaction(transaction: Transaction): Long

    @Update
    suspend fun updateTransaction(transaction: Transaction)

    @Query("UPDATE transactions SET isReturned = 1, returnDate = :returnDate WHERE id = :transactionId")
    suspend fun markAsReturned(transactionId: Long, returnDate: Long = System.currentTimeMillis())

    @Query("SELECT COUNT(*) FROM transactions WHERE isReturned = 0 AND dueDate < :currentTime")
    fun getOverdueCount(currentTime: Long = System.currentTimeMillis()): LiveData<Int>
}
