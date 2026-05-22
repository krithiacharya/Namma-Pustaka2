package com.nammapustaka.viewmodel

import android.app.Application
import androidx.lifecycle.*
import com.nammapustaka.NammaPustakaApp
import com.nammapustaka.data.dao.TransactionWithDetails
import com.nammapustaka.data.entity.Transaction
import com.nammapustaka.repository.BookRepository
import com.nammapustaka.repository.StudentRepository
import com.nammapustaka.repository.TransactionRepository
import kotlinx.coroutines.launch

class TransactionViewModel(application: Application) : AndroidViewModel(application) {

    private val app = application as NammaPustakaApp
    private val transactionRepo: TransactionRepository = app.transactionRepository
    private val bookRepo: BookRepository = app.bookRepository
    private val studentRepo: StudentRepository = app.studentRepository

    val allTransactions: LiveData<List<TransactionWithDetails>> = transactionRepo.allTransactions
    val activeTransactions: LiveData<List<TransactionWithDetails>> = transactionRepo.activeTransactions
    val overdueTransactions: LiveData<List<TransactionWithDetails>> = transactionRepo.overdueTransactions
    val overdueCount: LiveData<Int> = transactionRepo.overdueCount

    private val _issueResult = MutableLiveData<IssueResult?>()
    val issueResult: LiveData<IssueResult?> = _issueResult

    sealed class IssueResult {
        data class Success(val message: String) : IssueResult()
        data class Error(val message: String) : IssueResult()
    }

    fun issueBookByQR(qrCode: String, studentId: Long) = viewModelScope.launch {
        try {
            val book = bookRepo.getBookByQRCode(qrCode)
            if (book == null) {
                _issueResult.value = IssueResult.Error("Book not found for QR code")
                return@launch
            }
            if (!book.isAvailable) {
                _issueResult.value = IssueResult.Error("Book '${book.title}' is already issued")
                return@launch
            }
            val student = studentRepo.getStudentById(studentId)
            if (student == null) {
                _issueResult.value = IssueResult.Error("Student not found")
                return@launch
            }
            val transaction = Transaction(bookId = book.id, studentId = studentId)
            transactionRepo.issueBook(transaction)
            bookRepo.setAvailability(book.id, false)
            _issueResult.value = IssueResult.Success(
                "'${book.title}' issued to ${student.name} successfully!"
            )
        } catch (e: Exception) {
            _issueResult.value = IssueResult.Error("Error: ${e.message}")
        }
    }

    fun returnBook(transactionId: Long, bookId: Long, studentId: Long, bookPages: Int) =
        viewModelScope.launch {
            transactionRepo.returnBook(transactionId)
            bookRepo.setAvailability(bookId, true)
            if (bookPages > 0) {
                studentRepo.addPagesRead(studentId, bookPages)
            }
        }

    fun clearIssueResult() {
        _issueResult.value = null
    }
}
