package com.nammapustaka.ui.review

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.nammapustaka.data.dao.ReviewWithDetails
import com.nammapustaka.databinding.ItemReviewBinding
import java.text.SimpleDateFormat
import java.util.*

class ReviewAdapter : ListAdapter<ReviewWithDetails, ReviewAdapter.ViewHolder>(DiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemReviewBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) =
        holder.bind(getItem(position))

    class ViewHolder(private val binding: ItemReviewBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(review: ReviewWithDetails) {
            val sdf = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
            binding.tvBookTitle.text = review.bookTitle
            binding.tvStudentName.text = review.studentName
            binding.tvReviewText.text = "\"${review.reviewText}\""
            binding.ratingBar.rating = review.rating
            binding.tvDate.text = sdf.format(Date(review.reviewDate))
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<ReviewWithDetails>() {
        override fun areItemsTheSame(a: ReviewWithDetails, b: ReviewWithDetails) =
            a.reviewId == b.reviewId
        override fun areContentsTheSame(a: ReviewWithDetails, b: ReviewWithDetails) = a == b
    }
}
