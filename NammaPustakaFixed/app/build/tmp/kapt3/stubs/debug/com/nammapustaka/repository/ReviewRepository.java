package com.nammapustaka.repository;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0086@\u00a2\u0006\u0002\u0010\u000fJ\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u000eH\u0086@\u00a2\u0006\u0002\u0010\u000fJ\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010\u0015J\u001a\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00062\u0006\u0010\u0014\u001a\u00020\fR\u001d\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0017"}, d2 = {"Lcom/nammapustaka/repository/ReviewRepository;", "", "reviewDao", "Lcom/nammapustaka/data/dao/ReviewDao;", "(Lcom/nammapustaka/data/dao/ReviewDao;)V", "allReviews", "Landroidx/lifecycle/LiveData;", "", "Lcom/nammapustaka/data/dao/ReviewWithDetails;", "getAllReviews", "()Landroidx/lifecycle/LiveData;", "addReview", "", "review", "Lcom/nammapustaka/data/entity/Review;", "(Lcom/nammapustaka/data/entity/Review;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteReview", "", "getAverageRating", "", "bookId", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getReviewsForBook", "app_debug"})
public final class ReviewRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.nammapustaka.data.dao.ReviewDao reviewDao = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.util.List<com.nammapustaka.data.dao.ReviewWithDetails>> allReviews = null;
    
    public ReviewRepository(@org.jetbrains.annotations.NotNull()
    com.nammapustaka.data.dao.ReviewDao reviewDao) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.nammapustaka.data.dao.ReviewWithDetails>> getAllReviews() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.nammapustaka.data.dao.ReviewWithDetails>> getReviewsForBook(long bookId) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getAverageRating(long bookId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Float> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object addReview(@org.jetbrains.annotations.NotNull()
    com.nammapustaka.data.entity.Review review, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object deleteReview(@org.jetbrains.annotations.NotNull()
    com.nammapustaka.data.entity.Review review, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
}