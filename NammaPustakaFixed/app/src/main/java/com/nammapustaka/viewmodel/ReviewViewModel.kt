package com.nammapustaka.viewmodel

import android.app.Application
import androidx.lifecycle.*
import com.nammapustaka.NammaPustakaApp
import com.nammapustaka.data.dao.ReviewWithDetails
import com.nammapustaka.data.entity.Review
import com.nammapustaka.repository.ReviewRepository
import kotlinx.coroutines.launch

class ReviewViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: ReviewRepository =
        (application as NammaPustakaApp).reviewRepository

    val allReviews: LiveData<List<ReviewWithDetails>> = repository.allReviews

    fun getReviewsForBook(bookId: Long): LiveData<List<ReviewWithDetails>> =
        repository.getReviewsForBook(bookId)

    fun addReview(review: Review) = viewModelScope.launch {
        repository.addReview(review)
    }

    fun deleteReview(review: Review) = viewModelScope.launch {
        repository.deleteReview(review)
    }
}
