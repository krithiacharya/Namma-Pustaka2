package com.nammapustaka.ui.catalog

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.bumptech.glide.Glide
import com.google.zxing.BarcodeFormat
import com.journeyapps.barcodescanner.BarcodeEncoder
import com.nammapustaka.R
import com.nammapustaka.data.entity.Review
import com.nammapustaka.databinding.ActivityBookDetailBinding
import com.nammapustaka.ui.review.ReviewAdapter
import com.nammapustaka.viewmodel.BookViewModel
import com.nammapustaka.viewmodel.ReviewViewModel
import com.nammapustaka.viewmodel.TransactionViewModel
import kotlinx.coroutines.launch
import java.io.File
import java.text.SimpleDateFormat
import java.util.*

class BookDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityBookDetailBinding
    private lateinit var bookViewModel: BookViewModel
    private lateinit var reviewViewModel: ReviewViewModel
    private lateinit var transactionViewModel: TransactionViewModel
    private var bookId: Long = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityBookDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        bookId = intent.getLongExtra("BOOK_ID", -1)
        if (bookId == -1L) { finish(); return }

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        bookViewModel = ViewModelProvider(this)[BookViewModel::class.java]
        reviewViewModel = ViewModelProvider(this)[ReviewViewModel::class.java]
        transactionViewModel = ViewModelProvider(this)[TransactionViewModel::class.java]

        loadBookDetails()
        setupReviewSection()
        setupReturnButton()
    }

    private fun loadBookDetails() {
        lifecycleScope.launch {
            val book = bookViewModel.getBookById(bookId) ?: return@launch
            supportActionBar?.title = book.title

            binding.tvTitle.text = book.title
            binding.tvAuthor.text = "by ${book.author}"
            binding.tvCategory.text = book.category.name
            binding.tvPages.text = "${book.totalPages} pages"
            binding.tvDescription.text = book.description.ifBlank { "No description available." }

            val sdf = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
            binding.tvAddedDate.text = "Added: ${sdf.format(Date(book.addedDate))}"

            // Availability
            if (book.isAvailable) {
                binding.tvStatus.text = "✓ Available"
                binding.tvStatus.setTextColor(getColor(R.color.available_green))
                binding.layoutBorrowedBy.visibility = View.GONE
            } else {
                binding.tvStatus.text = "✗ Currently Issued"
                binding.tvStatus.setTextColor(getColor(R.color.overdue_red))
                loadBorrowedByInfo()
            }

            // Cover image
            if (!book.coverImagePath.isNullOrBlank()) {
                Glide.with(this@BookDetailActivity)
                    .load(File(book.coverImagePath))
                    .placeholder(R.drawable.ic_book_placeholder)
                    .into(binding.ivBookCover)
            }

            // Generate QR code for this book
            try {
                val encoder = BarcodeEncoder()
                val bitmap = encoder.encodeBitmap(book.qrCode, BarcodeFormat.QR_CODE, 300, 300)
                binding.ivQrCode.setImageBitmap(bitmap)
            } catch (e: Exception) {
                binding.ivQrCode.visibility = View.GONE
            }
        }
    }

    private fun loadBorrowedByInfo() {
        transactionViewModel.activeTransactions.observe(this) { transactions ->
            val tx = transactions.find { it.bookId == bookId } ?: return@observe
            val sdf = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
            binding.layoutBorrowedBy.visibility = View.VISIBLE
            binding.tvBorrowedBy.text = "Borrowed by: ${tx.studentName} (${tx.className})"
            binding.tvDueDate.text = "Due: ${sdf.format(Date(tx.dueDate))}"
            val isOverdue = System.currentTimeMillis() > tx.dueDate
            if (isOverdue) {
                binding.tvDueDate.setTextColor(getColor(R.color.overdue_red))
                binding.tvOverdueLabel.visibility = View.VISIBLE
            }
            binding.btnReturn.tag = tx.transactionId
            binding.btnReturn.visibility = View.VISIBLE
        }
    }

    private fun setupReturnButton() {
        binding.btnReturn.setOnClickListener {
            val txId = binding.btnReturn.tag as? Long ?: return@setOnClickListener
            lifecycleScope.launch {
                val book = bookViewModel.getBookById(bookId) ?: return@launch
                val tx = transactionViewModel.activeTransactions.value
                    ?.find { it.transactionId == txId } ?: return@launch
                transactionViewModel.returnBook(txId, bookId, tx.studentId, book.totalPages)
                Toast.makeText(
                    this@BookDetailActivity,
                    "Book returned successfully!",
                    Toast.LENGTH_SHORT
                ).show()
                finish()
            }
        }
    }

    private fun setupReviewSection() {
        val adapter = ReviewAdapter()
        binding.rvReviews.layoutManager = LinearLayoutManager(this)
        binding.rvReviews.adapter = adapter

        reviewViewModel.getReviewsForBook(bookId).observe(this) { reviews ->
            adapter.submitList(reviews)
            binding.tvNoReviews.visibility = if (reviews.isEmpty()) View.VISIBLE else View.GONE

            if (reviews.isNotEmpty()) {
                val avg = reviews.map { it.rating }.average().toFloat()
                binding.ratingBarAvg.rating = avg
                binding.tvAvgRating.text = String.format("%.1f / 5.0 (%d reviews)", avg, reviews.size)
            }
        }

        // Add review
        binding.btnAddReview.setOnClickListener {
            val rating = binding.ratingBarNew.rating
            val text = binding.etReviewText.text.toString().trim()
            val studentIdStr = binding.etStudentIdReview.text.toString().trim()

            if (rating == 0f) {
                Toast.makeText(this, "Please give a star rating", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (text.isBlank()) {
                Toast.makeText(this, "Please write a short review", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val studentId = studentIdStr.toLongOrNull() ?: 1L

            reviewViewModel.addReview(
                Review(bookId = bookId, studentId = studentId, rating = rating, reviewText = text)
            )
            binding.etReviewText.setText("")
            binding.ratingBarNew.rating = 0f
            binding.etStudentIdReview.setText("")
            Toast.makeText(this, "Review added!", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}
