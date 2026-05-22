package com.nammapustaka.data.dao;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0005\bg\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0014\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\bH\'J\u0014\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\bH\'J\u0018\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\b2\b\b\u0002\u0010\u000e\u001a\u00020\u0005H\'J\u001e\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b2\b\b\u0002\u0010\u000e\u001a\u00020\u0005H\'J\u001c\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\t0\b2\u0006\u0010\u0011\u001a\u00020\u0005H\'J\u0016\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0003H\u00a7@\u00a2\u0006\u0002\u0010\u0014J \u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00052\b\b\u0002\u0010\u0018\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0019J\u0016\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u0003H\u00a7@\u00a2\u0006\u0002\u0010\u0014\u00a8\u0006\u001b"}, d2 = {"Lcom/nammapustaka/data/dao/TransactionDao;", "", "getActiveTransactionForBook", "Lcom/nammapustaka/data/entity/Transaction;", "bookId", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getActiveTransactionsWithDetails", "Landroidx/lifecycle/LiveData;", "", "Lcom/nammapustaka/data/dao/TransactionWithDetails;", "getAllTransactionsWithDetails", "getOverdueCount", "", "currentTime", "getOverdueTransactions", "getTransactionsByStudent", "studentId", "insertTransaction", "transaction", "(Lcom/nammapustaka/data/entity/Transaction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "markAsReturned", "", "transactionId", "returnDate", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateTransaction", "app_debug"})
@androidx.room.Dao()
public abstract interface TransactionDao {
    
    @androidx.room.Query(value = "\n        SELECT t.id as transactionId, t.bookId, b.title as bookTitle, b.author as bookAuthor,\n               t.studentId, s.name as studentName, s.className,\n               t.issueDate, t.dueDate, t.returnDate, t.isReturned\n        FROM transactions t\n        JOIN books b ON t.bookId = b.id\n        JOIN students s ON t.studentId = s.id\n        ORDER BY t.issueDate DESC\n    ")
    @org.jetbrains.annotations.NotNull()
    public abstract androidx.lifecycle.LiveData<java.util.List<com.nammapustaka.data.dao.TransactionWithDetails>> getAllTransactionsWithDetails();
    
    @androidx.room.Query(value = "\n        SELECT t.id as transactionId, t.bookId, b.title as bookTitle, b.author as bookAuthor,\n               t.studentId, s.name as studentName, s.className,\n               t.issueDate, t.dueDate, t.returnDate, t.isReturned\n        FROM transactions t\n        JOIN books b ON t.bookId = b.id\n        JOIN students s ON t.studentId = s.id\n        WHERE t.isReturned = 0\n        ORDER BY t.dueDate ASC\n    ")
    @org.jetbrains.annotations.NotNull()
    public abstract androidx.lifecycle.LiveData<java.util.List<com.nammapustaka.data.dao.TransactionWithDetails>> getActiveTransactionsWithDetails();
    
    @androidx.room.Query(value = "\n        SELECT t.id as transactionId, t.bookId, b.title as bookTitle, b.author as bookAuthor,\n               t.studentId, s.name as studentName, s.className,\n               t.issueDate, t.dueDate, t.returnDate, t.isReturned\n        FROM transactions t\n        JOIN books b ON t.bookId = b.id\n        JOIN students s ON t.studentId = s.id\n        WHERE t.isReturned = 0 AND t.dueDate < :currentTime\n        ORDER BY t.dueDate ASC\n    ")
    @org.jetbrains.annotations.NotNull()
    public abstract androidx.lifecycle.LiveData<java.util.List<com.nammapustaka.data.dao.TransactionWithDetails>> getOverdueTransactions(long currentTime);
    
    @androidx.room.Query(value = "SELECT * FROM transactions WHERE studentId = :studentId ORDER BY issueDate DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract androidx.lifecycle.LiveData<java.util.List<com.nammapustaka.data.entity.Transaction>> getTransactionsByStudent(long studentId);
    
    @androidx.room.Query(value = "SELECT * FROM transactions WHERE bookId = :bookId AND isReturned = 0 LIMIT 1")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getActiveTransactionForBook(long bookId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.nammapustaka.data.entity.Transaction> $completion);
    
    @androidx.room.Insert()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertTransaction(@org.jetbrains.annotations.NotNull()
    com.nammapustaka.data.entity.Transaction transaction, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion);
    
    @androidx.room.Update()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateTransaction(@org.jetbrains.annotations.NotNull()
    com.nammapustaka.data.entity.Transaction transaction, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "UPDATE transactions SET isReturned = 1, returnDate = :returnDate WHERE id = :transactionId")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object markAsReturned(long transactionId, long returnDate, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "SELECT COUNT(*) FROM transactions WHERE isReturned = 0 AND dueDate < :currentTime")
    @org.jetbrains.annotations.NotNull()
    public abstract androidx.lifecycle.LiveData<java.lang.Integer> getOverdueCount(long currentTime);
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 3, xi = 48)
    public static final class DefaultImpls {
    }
}