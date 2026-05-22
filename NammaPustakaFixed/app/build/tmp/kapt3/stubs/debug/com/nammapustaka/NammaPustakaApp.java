package com.nammapustaka;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\t\u001a\u00020\n8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u000e\u001a\u00020\u000f8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0012\u0010\b\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0013\u001a\u00020\u00148FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0017\u0010\b\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u0018\u001a\u00020\u00198FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001c\u0010\b\u001a\u0004\b\u001a\u0010\u001b\u00a8\u0006\u001d"}, d2 = {"Lcom/nammapustaka/NammaPustakaApp;", "Landroid/app/Application;", "()V", "bookRepository", "Lcom/nammapustaka/repository/BookRepository;", "getBookRepository", "()Lcom/nammapustaka/repository/BookRepository;", "bookRepository$delegate", "Lkotlin/Lazy;", "database", "Lcom/nammapustaka/data/AppDatabase;", "getDatabase", "()Lcom/nammapustaka/data/AppDatabase;", "database$delegate", "reviewRepository", "Lcom/nammapustaka/repository/ReviewRepository;", "getReviewRepository", "()Lcom/nammapustaka/repository/ReviewRepository;", "reviewRepository$delegate", "studentRepository", "Lcom/nammapustaka/repository/StudentRepository;", "getStudentRepository", "()Lcom/nammapustaka/repository/StudentRepository;", "studentRepository$delegate", "transactionRepository", "Lcom/nammapustaka/repository/TransactionRepository;", "getTransactionRepository", "()Lcom/nammapustaka/repository/TransactionRepository;", "transactionRepository$delegate", "app_debug"})
public final class NammaPustakaApp extends android.app.Application {
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy database$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy bookRepository$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy studentRepository$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy transactionRepository$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy reviewRepository$delegate = null;
    
    public NammaPustakaApp() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.nammapustaka.data.AppDatabase getDatabase() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.nammapustaka.repository.BookRepository getBookRepository() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.nammapustaka.repository.StudentRepository getStudentRepository() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.nammapustaka.repository.TransactionRepository getTransactionRepository() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.nammapustaka.repository.ReviewRepository getReviewRepository() {
        return null;
    }
}