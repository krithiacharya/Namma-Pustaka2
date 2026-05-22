package com.nammapustaka.ui.addbook

import android.Manifest
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import android.os.Environment
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import androidx.lifecycle.ViewModelProvider
import com.bumptech.glide.Glide
import com.nammapustaka.R
import com.nammapustaka.data.entity.Book
import com.nammapustaka.data.entity.BookCategory
import com.nammapustaka.databinding.ActivityAddBookBinding
import com.nammapustaka.viewmodel.BookViewModel
import java.io.File
import java.text.SimpleDateFormat
import java.util.*

class AddBookActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddBookBinding
    private lateinit var bookViewModel: BookViewModel
    private var coverImagePath: String? = null
    private var photoUri: Uri? = null

    // Camera launcher
    private val takePicture = registerForActivityResult(
        ActivityResultContracts.TakePicture()
    ) { success ->
        if (success && photoUri != null) {
            coverImagePath = photoUri!!.path
            Glide.with(this).load(photoUri).into(binding.ivCoverPreview)
        }
    }

    // Gallery picker
    private val pickImage = registerForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri ->
        uri?.let {
            coverImagePath = it.toString()
            Glide.with(this).load(it).into(binding.ivCoverPreview)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddBookBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        bookViewModel = ViewModelProvider(this)[BookViewModel::class.java]

        setupCategorySpinner()

        // Camera button
        binding.btnTakePhoto.setOnClickListener {
            if (hasCameraPermission()) {
                launchCamera()
            } else {
                ActivityCompat.requestPermissions(
                    this, arrayOf(Manifest.permission.CAMERA), 101
                )
            }
        }

        // Gallery button
        binding.btnPickGallery.setOnClickListener {
            pickImage.launch("image/*")
        }

        // Save button
        binding.btnSaveBook.setOnClickListener {
            saveBook()
        }
    }

    private fun setupCategorySpinner() {
        val categories = BookCategory.values().map { it.name }
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, categories)
        binding.spinnerCategory.adapter = adapter
    }

    private fun launchCamera() {
        val timeStamp = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(Date())
        val storageDir = getExternalFilesDir(Environment.DIRECTORY_PICTURES)
        val photoFile = File.createTempFile("COVER_${timeStamp}_", ".jpg", storageDir)
        photoUri = FileProvider.getUriForFile(this, "${packageName}.fileprovider", photoFile)
        takePicture.launch(photoUri)
    }

    private fun saveBook() {
        val title = binding.etTitle.text.toString().trim()
        val author = binding.etAuthor.text.toString().trim()
        val pages = binding.etPages.text.toString().toIntOrNull() ?: 0
        val description = binding.etDescription.text.toString().trim()
        val categoryIndex = binding.spinnerCategory.selectedItemPosition
        val category = BookCategory.values()[categoryIndex]

        if (title.isBlank()) {
            binding.etTitle.error = "Title is required"
            return
        }
        if (author.isBlank()) {
            binding.etAuthor.error = "Author is required"
            return
        }

        val book = Book(
            title = title,
            author = author,
            category = category,
            coverImagePath = coverImagePath,
            totalPages = pages,
            description = description
        )

        bookViewModel.addBook(book)
        Toast.makeText(this, "Book '$title' added!", Toast.LENGTH_SHORT).show()
        finish()
    }

    private fun hasCameraPermission() =
        ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) ==
                PackageManager.PERMISSION_GRANTED

    override fun onRequestPermissionsResult(
        requestCode: Int, permissions: Array<out String>, grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == 101 && grantResults.firstOrNull() == PackageManager.PERMISSION_GRANTED) {
            launchCamera()
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}
