package com.nammapustaka.ui.borrow

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.camera.core.*
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import com.google.mlkit.vision.barcode.BarcodeScanning
import com.google.mlkit.vision.common.InputImage
import com.nammapustaka.data.entity.Student
import com.nammapustaka.databinding.ActivityQrBorrowBinding
import com.nammapustaka.viewmodel.StudentViewModel
import com.nammapustaka.viewmodel.TransactionViewModel
import kotlinx.coroutines.launch
import java.util.concurrent.ExecutorService
import java.util.concurrent.Executors

@androidx.annotation.OptIn(ExperimentalGetImage::class)
class QRBorrowActivity : AppCompatActivity() {

    private lateinit var binding: ActivityQrBorrowBinding
    private lateinit var transactionViewModel: TransactionViewModel
    private lateinit var studentViewModel: StudentViewModel
    private lateinit var cameraExecutor: ExecutorService

    private var scannedQRCode: String? = null
    private var isProcessing = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityQrBorrowBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        transactionViewModel = ViewModelProvider(this)[TransactionViewModel::class.java]
        studentViewModel = ViewModelProvider(this)[StudentViewModel::class.java]
        cameraExecutor = Executors.newSingleThreadExecutor()

        observeResults()
        setupStudentSpinner()

        if (hasCameraPermission()) {
            startCamera()
        } else {
            ActivityCompat.requestPermissions(this, arrayOf(Manifest.permission.CAMERA), 100)
        }

        binding.btnIssue.setOnClickListener { issueBook() }
        binding.btnReset.setOnClickListener { resetScan() }
    }

    private fun setupStudentSpinner() {
        studentViewModel.allStudents.observe(this) { students ->
            val names = students.map { "${it.name} (${it.className})" }
            val adapter = android.widget.ArrayAdapter(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                names
            )
            binding.spinnerStudent.adapter = adapter
            binding.spinnerStudent.tag = students
        }
    }

    private fun startCamera() {
        val cameraProviderFuture = ProcessCameraProvider.getInstance(this)
        cameraProviderFuture.addListener({
            val cameraProvider = cameraProviderFuture.get()
            val preview = Preview.Builder().build().also {
                it.setSurfaceProvider(binding.cameraPreview.surfaceProvider)
            }
            val imageAnalysis = ImageAnalysis.Builder()
                .setBackpressureStrategy(ImageAnalysis.STRATEGY_KEEP_ONLY_LATEST)
                .build()
                .also {
                    it.setAnalyzer(cameraExecutor) { imageProxy ->
                        processQRCode(imageProxy)
                    }
                }
            try {
                cameraProvider.unbindAll()
                cameraProvider.bindToLifecycle(
                    this, CameraSelector.DEFAULT_BACK_CAMERA, preview, imageAnalysis
                )
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }, ContextCompat.getMainExecutor(this))
    }

    private fun processQRCode(imageProxy: ImageProxy) {
        if (isProcessing || scannedQRCode != null) {
            imageProxy.close()
            return
        }
        val mediaImage = imageProxy.image ?: run { imageProxy.close(); return }
        val image = InputImage.fromMediaImage(mediaImage, imageProxy.imageInfo.rotationDegrees)
        val scanner = BarcodeScanning.getClient()
        scanner.process(image)
            .addOnSuccessListener { barcodes ->
                for (barcode in barcodes) {
                    val value = barcode.rawValue
                    if (!value.isNullOrBlank() && scannedQRCode == null) {
                        scannedQRCode = value
                        runOnUiThread { onQRScanned(value) }
                        break
                    }
                }
            }
            .addOnCompleteListener { imageProxy.close() }
    }

    private fun onQRScanned(qrCode: String) {
        binding.tvScannedCode.text = "Scanned: $qrCode"
        binding.tvScannedCode.visibility = View.VISIBLE
        binding.layoutIssuePanel.visibility = View.VISIBLE
        binding.btnIssue.isEnabled = true
        Toast.makeText(this, "QR Code detected!", Toast.LENGTH_SHORT).show()
    }

    private fun issueBook() {
        val qr = scannedQRCode ?: return
        val students = binding.spinnerStudent.tag as? List<Student> ?: return
        val selectedIndex = binding.spinnerStudent.selectedItemPosition
        if (selectedIndex < 0 || selectedIndex >= students.size) return

        isProcessing = true
        transactionViewModel.issueBookByQR(qr, students[selectedIndex].id)
    }

    private fun observeResults() {
        transactionViewModel.issueResult.observe(this) { result ->
            result ?: return@observe
            isProcessing = false
            when (result) {
                is TransactionViewModel.IssueResult.Success -> {
                    Toast.makeText(this, result.message, Toast.LENGTH_LONG).show()
                    transactionViewModel.clearIssueResult()
                    finish()
                }
                is TransactionViewModel.IssueResult.Error -> {
                    Toast.makeText(this, result.message, Toast.LENGTH_LONG).show()
                    transactionViewModel.clearIssueResult()
                    resetScan()
                }
            }
        }
    }

    private fun resetScan() {
        scannedQRCode = null
        isProcessing = false
        binding.tvScannedCode.visibility = View.GONE
        binding.layoutIssuePanel.visibility = View.GONE
    }

    private fun hasCameraPermission() =
        ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) ==
                PackageManager.PERMISSION_GRANTED

    override fun onRequestPermissionsResult(
        requestCode: Int, permissions: Array<out String>, grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == 100 && grantResults.firstOrNull() == PackageManager.PERMISSION_GRANTED) {
            startCamera()
        } else {
            Toast.makeText(this, "Camera permission required for QR scanning", Toast.LENGTH_LONG).show()
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        cameraExecutor.shutdown()
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}
