package com.nammapustaka.ui.catalog

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.nammapustaka.R
import com.nammapustaka.data.entity.Book
import com.nammapustaka.databinding.ItemBookBinding
import java.io.File

class BookAdapter(
    private val onBookClick: (Book) -> Unit
) : ListAdapter<Book, BookAdapter.BookViewHolder>(BookDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BookViewHolder {
        val binding = ItemBookBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return BookViewHolder(binding)
    }

    override fun onBindViewHolder(holder: BookViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class BookViewHolder(private val binding: ItemBookBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(book: Book) {
            binding.tvBookTitle.text = book.title
            binding.tvBookAuthor.text = book.author
            binding.tvCategory.text = book.category.name

            // Availability badge
            if (book.isAvailable) {
                binding.tvAvailability.text = "Available"
                binding.tvAvailability.setBackgroundResource(R.drawable.bg_available)
            } else {
                binding.tvAvailability.text = "Issued"
                binding.tvAvailability.setBackgroundResource(R.drawable.bg_issued)
            }

            // Cover image
            if (!book.coverImagePath.isNullOrBlank()) {
                Glide.with(binding.root.context)
                    .load(File(book.coverImagePath))
                    .placeholder(R.drawable.ic_book_placeholder)
                    .centerCrop()
                    .into(binding.ivBookCover)
            } else {
                binding.ivBookCover.setImageResource(R.drawable.ic_book_placeholder)
            }

            binding.root.setOnClickListener { onBookClick(book) }
        }
    }

    class BookDiffCallback : DiffUtil.ItemCallback<Book>() {
        override fun areItemsTheSame(oldItem: Book, newItem: Book) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Book, newItem: Book) = oldItem == newItem
    }
}
