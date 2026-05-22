package com.nammapustaka.ui.borrow;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u000f\u001a\u00020\bH\u0002J\b\u0010\u0010\u001a\u00020\u0011H\u0002J\b\u0010\u0012\u001a\u00020\u0011H\u0002J\u0012\u0010\u0013\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0014J\b\u0010\u0016\u001a\u00020\u0011H\u0014J\u0010\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\nH\u0002J-\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u001b2\u000e\u0010\u001c\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016\u00a2\u0006\u0002\u0010 J\b\u0010!\u001a\u00020\bH\u0016J\u0010\u0010\"\u001a\u00020\u00112\u0006\u0010#\u001a\u00020$H\u0002J\b\u0010%\u001a\u00020\u0011H\u0002J\b\u0010&\u001a\u00020\u0011H\u0002J\b\u0010\'\u001a\u00020\u0011H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.\u00a2\u0006\u0002\n\u0000\u00a8\u0006("}, d2 = {"Lcom/nammapustaka/ui/borrow/QRBorrowActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lcom/nammapustaka/databinding/ActivityQrBorrowBinding;", "cameraExecutor", "Ljava/util/concurrent/ExecutorService;", "isProcessing", "", "scannedQRCode", "", "studentViewModel", "Lcom/nammapustaka/viewmodel/StudentViewModel;", "transactionViewModel", "Lcom/nammapustaka/viewmodel/TransactionViewModel;", "hasCameraPermission", "issueBook", "", "observeResults", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onQRScanned", "qrCode", "onRequestPermissionsResult", "requestCode", "", "permissions", "", "grantResults", "", "(I[Ljava/lang/String;[I)V", "onSupportNavigateUp", "processQRCode", "imageProxy", "Landroidx/camera/core/ImageProxy;", "resetScan", "setupStudentSpinner", "startCamera", "app_debug"})
@androidx.annotation.OptIn(markerClass = {androidx.camera.core.ExperimentalGetImage.class})
public final class QRBorrowActivity extends androidx.appcompat.app.AppCompatActivity {
    private com.nammapustaka.databinding.ActivityQrBorrowBinding binding;
    private com.nammapustaka.viewmodel.TransactionViewModel transactionViewModel;
    private com.nammapustaka.viewmodel.StudentViewModel studentViewModel;
    private java.util.concurrent.ExecutorService cameraExecutor;
    @org.jetbrains.annotations.Nullable()
    private java.lang.String scannedQRCode;
    private boolean isProcessing = false;
    
    public QRBorrowActivity() {
        super();
    }
    
    @java.lang.Override()
    protected void onCreate(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    private final void setupStudentSpinner() {
    }
    
    private final void startCamera() {
    }
    
    private final void processQRCode(androidx.camera.core.ImageProxy imageProxy) {
    }
    
    private final void onQRScanned(java.lang.String qrCode) {
    }
    
    private final void issueBook() {
    }
    
    private final void observeResults() {
    }
    
    private final void resetScan() {
    }
    
    private final boolean hasCameraPermission() {
        return false;
    }
    
    @java.lang.Override()
    public void onRequestPermissionsResult(int requestCode, @org.jetbrains.annotations.NotNull()
    java.lang.String[] permissions, @org.jetbrains.annotations.NotNull()
    int[] grantResults) {
    }
    
    @java.lang.Override()
    protected void onDestroy() {
    }
    
    @java.lang.Override()
    public boolean onSupportNavigateUp() {
        return false;
    }
}