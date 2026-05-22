package com.nammapustaka.ui.borrow

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import com.google.zxing.BarcodeFormat
import com.journeyapps.barcodescanner.BarcodeEncoder
import com.nammapustaka.databinding.ActivityQrGenerateBinding
import com.nammapustaka.viewmodel.BookViewModel
import kotlinx.coroutines.launch

class QRGenerateActivity : AppCompatActivity() {

    private lateinit var binding: ActivityQrGenerateBinding
    private lateinit var bookViewModel: BookViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityQrGenerateBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        bookViewModel = ViewModelProvider(this)[BookViewModel::class.java]

        val bookId = intent.getLongExtra("BOOK_ID", -1L)
        if (bookId == -1L) { finish(); return }

        lifecycleScope.launch {
            val book = bookViewModel.getBookById(bookId) ?: return@launch
            supportActionBar?.title = "QR: ${book.title}"
            binding.tvBookTitle.text = book.title
            binding.tvBookAuthor.text = book.author
            binding.tvQrCode.text = book.qrCode

            try {
                val encoder = BarcodeEncoder()
                val bitmap = encoder.encodeBitmap(book.qrCode, BarcodeFormat.QR_CODE, 500, 500)
                binding.ivQrCode.setImageBitmap(bitmap)
            } catch (e: Exception) {
                Toast.makeText(this@QRGenerateActivity, "Error generating QR", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}
