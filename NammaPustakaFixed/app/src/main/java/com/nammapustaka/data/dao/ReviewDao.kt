package com.nammapustaka.data.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.nammapustaka.data.entity.Review

data class ReviewWithDetails(
    val reviewId: Long,
    val bookId: Long,
    val bookTitle: String,
    val studentId: Long,
    val studentName: String,
    val rating: Float,
    val reviewText: String,
    val reviewDate: Long
)

@Dao
interface ReviewDao {

    @Query("""
        SELECT r.id as reviewId, r.bookId, b.title as bookTitle,
               r.studentId, s.name as studentName,
               r.rating, r.reviewText, r.reviewDate
        FROM reviews r
        JOIN books b ON r.bookId = b.id
        JOIN students s ON r.studentId = s.id
        ORDER BY r.reviewDate DESC
    """)
    fun getAllReviewsWithDetails(): LiveData<List<ReviewWithDetails>>

    @Query("""
        SELECT r.id as reviewId, r.bookId, b.title as bookTitle,
               r.studentId, s.name as studentName,
               r.rating, r.reviewText, r.reviewDate
        FROM reviews r
        JOIN books b ON r.bookId = b.id
        JOIN students s ON r.studentId = s.id
        WHERE r.bookId = :bookId
        ORDER BY r.reviewDate DESC
    """)
    fun getReviewsForBook(bookId: Long): LiveData<List<ReviewWithDetails>>

    @Query("SELECT AVG(rating) FROM reviews WHERE bookId = :bookId")
    suspend fun getAverageRating(bookId: Long): Float?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertReview(review: Review): Long

    @Delete
    suspend fun deleteReview(review: Review)
}
