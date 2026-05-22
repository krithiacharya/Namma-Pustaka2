package com.nammapustaka.data.dao;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0014\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\t0\bH\'J\u000e\u0010\n\u001a\u00020\u000bH\u00a7@\u00a2\u0006\u0002\u0010\fJ\u0014\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\t0\bH\'J\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000f\u001a\u00020\u0010H\u00a7@\u00a2\u0006\u0002\u0010\u0011J\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0013\u001a\u00020\u0014H\u00a7@\u00a2\u0006\u0002\u0010\u0015J\u001c\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\t0\b2\u0006\u0010\u0017\u001a\u00020\u0018H\'J\u000e\u0010\u0019\u001a\u00020\u000bH\u00a7@\u00a2\u0006\u0002\u0010\fJ\u0016\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u001c\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\t0\b2\u0006\u0010\u001c\u001a\u00020\u0014H\'J\u001e\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020 H\u00a7@\u00a2\u0006\u0002\u0010!J\u0016\u0010\"\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006#"}, d2 = {"Lcom/nammapustaka/data/dao/BookDao;", "", "deleteBook", "", "book", "Lcom/nammapustaka/data/entity/Book;", "(Lcom/nammapustaka/data/entity/Book;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllBooks", "Landroidx/lifecycle/LiveData;", "", "getAvailableBookCount", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAvailableBooks", "getBookById", "id", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getBookByQRCode", "qrCode", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getBooksByCategory", "category", "Lcom/nammapustaka/data/entity/BookCategory;", "getTotalBookCount", "insertBook", "searchBooks", "query", "updateAvailability", "bookId", "available", "", "(JZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateBook", "app_debug"})
@androidx.room.Dao()
public abstract interface BookDao {
    
    @androidx.room.Query(value = "SELECT * FROM books ORDER BY addedDate DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract androidx.lifecycle.LiveData<java.util.List<com.nammapustaka.data.entity.Book>> getAllBooks();
    
    @androidx.room.Query(value = "SELECT * FROM books WHERE category = :category ORDER BY title ASC")
    @org.jetbrains.annotations.NotNull()
    public abstract androidx.lifecycle.LiveData<java.util.List<com.nammapustaka.data.entity.Book>> getBooksByCategory(@org.jetbrains.annotations.NotNull()
    com.nammapustaka.data.entity.BookCategory category);
    
    @androidx.room.Query(value = "SELECT * FROM books WHERE isAvailable = 1 ORDER BY title ASC")
    @org.jetbrains.annotations.NotNull()
    public abstract androidx.lifecycle.LiveData<java.util.List<com.nammapustaka.data.entity.Book>> getAvailableBooks();
    
    @androidx.room.Query(value = "\n        SELECT * FROM books\n        WHERE title LIKE \'%\' || :query || \'%\'\n        OR author LIKE \'%\' || :query || \'%\'\n        ORDER BY title ASC\n    ")
    @org.jetbrains.annotations.NotNull()
    public abstract androidx.lifecycle.LiveData<java.util.List<com.nammapustaka.data.entity.Book>> searchBooks(@org.jetbrains.annotations.NotNull()
    java.lang.String query);
    
    @androidx.room.Query(value = "SELECT * FROM books WHERE id = :id")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getBookById(long id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.nammapustaka.data.entity.Book> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM books WHERE qrCode = :qrCode LIMIT 1")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getBookByQRCode(@org.jetbrains.annotations.NotNull()
    java.lang.String qrCode, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.nammapustaka.data.entity.Book> $completion);
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertBook(@org.jetbrains.annotations.NotNull()
    com.nammapustaka.data.entity.Book book, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion);
    
    @androidx.room.Update()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateBook(@org.jetbrains.annotations.NotNull()
    com.nammapustaka.data.entity.Book book, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Delete()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteBook(@org.jetbrains.annotations.NotNull()
    com.nammapustaka.data.entity.Book book, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "UPDATE books SET isAvailable = :available WHERE id = :bookId")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateAvailability(long bookId, boolean available, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "SELECT COUNT(*) FROM books")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getTotalBookCount(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion);
    
    @androidx.room.Query(value = "SELECT COUNT(*) FROM books WHERE isAvailable = 1")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getAvailableBookCount(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.Integer> $completion);
}