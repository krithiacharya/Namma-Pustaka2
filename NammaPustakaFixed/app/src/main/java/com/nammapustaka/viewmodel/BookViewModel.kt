package com.nammapustaka.viewmodel

import android.app.Application
import androidx.lifecycle.*
import com.nammapustaka.NammaPustakaApp
import com.nammapustaka.data.entity.Book
import com.nammapustaka.data.entity.BookCategory
import com.nammapustaka.repository.BookRepository
import kotlinx.coroutines.launch

class BookViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: BookRepository =
        (application as NammaPustakaApp).bookRepository

    val allBooks: LiveData<List<Book>> = repository.allBooks
    val availableBooks: LiveData<List<Book>> = repository.availableBooks

    private val _searchQuery = MutableLiveData("")
    private val _selectedCategory = MutableLiveData<BookCategory?>(null)

    val filteredBooks: LiveData<List<Book>> = MediatorLiveData<List<Book>>().apply {
        var currentBooks: List<Book> = emptyList()
        var currentQuery: String = ""
        var currentCategory: BookCategory? = null

        fun update() {
            value = currentBooks.filter { book ->
                val matchesQuery = currentQuery.isBlank() ||
                        book.title.contains(currentQuery, ignoreCase = true) ||
                        book.author.contains(currentQuery, ignoreCase = true)
                val matchesCategory = currentCategory == null || book.category == currentCategory
                matchesQuery && matchesCategory
            }
        }

        addSource(allBooks) { books ->
            currentBooks = books
            update()
        }
        addSource(_searchQuery) { query ->
            currentQuery = query
            update()
        }
        addSource(_selectedCategory) { category ->
            currentCategory = category
            update()
        }
    }

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun setCategory(category: BookCategory?) {
        _selectedCategory.value = category
    }

    fun addBook(book: Book) = viewModelScope.launch {
        repository.addBook(book)
    }

    fun updateBook(book: Book) = viewModelScope.launch {
        repository.updateBook(book)
    }

    fun deleteBook(book: Book) = viewModelScope.launch {
        repository.deleteBook(book)
    }

    suspend fun getBookByQRCode(qrCode: String): Book? = repository.getBookByQRCode(qrCode)

    suspend fun getBookById(id: Long): Book? = repository.getBookById(id)
}
