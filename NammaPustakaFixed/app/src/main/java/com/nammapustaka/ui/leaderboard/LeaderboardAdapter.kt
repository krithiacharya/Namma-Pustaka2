package com.nammapustaka.ui.leaderboard

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.nammapustaka.data.entity.Student
import com.nammapustaka.databinding.ItemLeaderboardBinding

class LeaderboardAdapter : ListAdapter<Student, LeaderboardAdapter.ViewHolder>(DiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemLeaderboardBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position), position + 1)
    }

    class ViewHolder(private val binding: ItemLeaderboardBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(student: Student, rank: Int) {
            binding.tvRank.text = "#$rank"
            binding.tvStudentName.text = student.name
            binding.tvClass.text = student.className
            binding.tvPagesRead.text = "${student.totalPagesRead} pages"
            binding.tvBooksRead.text = "${student.booksRead} books"

            // Medal emoji for top 3
            binding.tvMedal.text = when (rank) {
                1 -> "🥇"
                2 -> "🥈"
                3 -> "🥉"
                else -> ""
            }

            // Highlight top 3
            val bgColor = when (rank) {
                1 -> 0xFFFFF9C4.toInt()
                2 -> 0xFFF5F5F5.toInt()
                3 -> 0xFFFFF3E0.toInt()
                else -> android.graphics.Color.WHITE
            }
            binding.root.setCardBackgroundColor(bgColor)
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<Student>() {
        override fun areItemsTheSame(a: Student, b: Student) = a.id == b.id
        override fun areContentsTheSame(a: Student, b: Student) = a == b
    }
}
