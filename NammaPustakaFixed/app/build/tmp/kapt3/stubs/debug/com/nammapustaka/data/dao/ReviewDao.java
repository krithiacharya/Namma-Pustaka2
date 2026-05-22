package com.nammapustaka.data.dao;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0014\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\bH\'J\u0018\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000eH\u00a7@\u00a2\u0006\u0002\u0010\u000fJ\u001c\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b2\u0006\u0010\r\u001a\u00020\u000eH\'J\u0016\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\u0012"}, d2 = {"Lcom/nammapustaka/data/dao/ReviewDao;", "", "deleteReview", "", "review", "Lcom/nammapustaka/data/entity/Review;", "(Lcom/nammapustaka/data/entity/Review;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllReviewsWithDetails", "Landroidx/lifecycle/LiveData;", "", "Lcom/nammapustaka/data/dao/ReviewWithDetails;", "getAverageRating", "", "bookId", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getReviewsForBook", "insertReview", "app_debug"})
@androidx.room.Dao()
public abstract interface ReviewDao {
    
    @androidx.room.Query(value = "\n        SELECT r.id as reviewId, r.bookId, b.title as bookTitle,\n               r.studentId, s.name as studentName,\n               r.rating, r.reviewText, r.reviewDate\n        FROM reviews r\n        JOIN books b ON r.bookId = b.id\n        JOIN students s ON r.studentId = s.id\n        ORDER BY r.reviewDate DESC\n    ")
    @org.jetbrains.annotations.NotNull()
    public abstract androidx.lifecycle.LiveData<java.util.List<com.nammapustaka.data.dao.ReviewWithDetails>> getAllReviewsWithDetails();
    
    @androidx.room.Query(value = "\n        SELECT r.id as reviewId, r.bookId, b.title as bookTitle,\n               r.studentId, s.name as studentName,\n               r.rating, r.reviewText, r.reviewDate\n        FROM reviews r\n        JOIN books b ON r.bookId = b.id\n        JOIN students s ON r.studentId = s.id\n        WHERE r.bookId = :bookId\n        ORDER BY r.reviewDate DESC\n    ")
    @org.jetbrains.annotations.NotNull()
    public abstract androidx.lifecycle.LiveData<java.util.List<com.nammapustaka.data.dao.ReviewWithDetails>> getReviewsForBook(long bookId);
    
    @androidx.room.Query(value = "SELECT AVG(rating) FROM reviews WHERE bookId = :bookId")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getAverageRating(long bookId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Float> $completion);
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertReview(@org.jetbrains.annotations.NotNull()
    com.nammapustaka.data.entity.Review review, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion);
    
    @androidx.room.Delete()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteReview(@org.jetbrains.annotations.NotNull()
    com.nammapustaka.data.entity.Review review, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
}