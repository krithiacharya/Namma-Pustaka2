package com.nammapustaka.repository

import androidx.lifecycle.LiveData
import com.nammapustaka.data.dao.ReviewDao
import com.nammapustaka.data.dao.ReviewWithDetails
import com.nammapustaka.data.entity.Review

class ReviewRepository(private val reviewDao: ReviewDao) {

    val allReviews: LiveData<List<ReviewWithDetails>> = reviewDao.getAllReviewsWithDetails()

    fun getReviewsForBook(bookId: Long): LiveData<List<ReviewWithDetails>> =
        reviewDao.getReviewsForBook(bookId)

    suspend fun getAverageRating(bookId: Long): Float? = reviewDao.getAverageRating(bookId)

    suspend fun addReview(review: Review): Long = reviewDao.insertReview(review)

    suspend fun deleteReview(review: Review) = reviewDao.deleteReview(review)
}
