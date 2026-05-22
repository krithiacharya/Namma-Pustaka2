package com.nammapustaka.repository

import androidx.lifecycle.LiveData
import com.nammapustaka.data.dao.TransactionDao
import com.nammapustaka.data.dao.TransactionWithDetails
import com.nammapustaka.data.entity.Transaction

class TransactionRepository(private val transactionDao: TransactionDao) {

    val allTransactions: LiveData<List<TransactionWithDetails>> =
        transactionDao.getAllTransactionsWithDetails()

    val activeTransactions: LiveData<List<TransactionWithDetails>> =
        transactionDao.getActiveTransactionsWithDetails()

    val overdueTransactions: LiveData<List<TransactionWithDetails>> =
        transactionDao.getOverdueTransactions()

    val overdueCount: LiveData<Int> = transactionDao.getOverdueCount()

    fun getTransactionsByStudent(studentId: Long): LiveData<List<Transaction>> =
        transactionDao.getTransactionsByStudent(studentId)

    suspend fun getActiveTransactionForBook(bookId: Long): Transaction? =
        transactionDao.getActiveTransactionForBook(bookId)

    suspend fun issueBook(transaction: Transaction): Long =
        transactionDao.insertTransaction(transaction)

    suspend fun returnBook(transactionId: Long) =
        transactionDao.markAsReturned(transactionId)

    suspend fun updateTransaction(transaction: Transaction) =
        transactionDao.updateTransaction(transaction)
}
