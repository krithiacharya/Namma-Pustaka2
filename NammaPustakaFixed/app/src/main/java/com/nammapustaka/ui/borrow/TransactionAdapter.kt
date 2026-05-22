package com.nammapustaka.ui.borrow

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.nammapustaka.data.dao.TransactionWithDetails
import com.nammapustaka.databinding.ItemTransactionBinding
import java.text.SimpleDateFormat
import java.util.*

class TransactionAdapter(
    private val onReturnClick: (TransactionWithDetails) -> Unit
) : ListAdapter<TransactionWithDetails, TransactionAdapter.ViewHolder>(DiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemTransactionBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class ViewHolder(private val binding: ItemTransactionBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(tx: TransactionWithDetails) {
            val sdf = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
            val isOverdue = !tx.isReturned && System.currentTimeMillis() > tx.dueDate

            binding.tvBookTitle.text = tx.bookTitle
            binding.tvStudentName.text = "${tx.studentName} · ${tx.className}"
            binding.tvIssueDate.text = "Issued: ${sdf.format(Date(tx.issueDate))}"
            binding.tvDueDate.text = "Due: ${sdf.format(Date(tx.dueDate))}"

            // RED text for overdue — key success criterion
            if (isOverdue) {
                binding.tvDueDate.setTextColor(Color.RED)
                binding.tvOverdue.visibility = android.view.View.VISIBLE
                binding.root.setCardBackgroundColor(0xFFFFEBEB.toInt())
            } else {
                binding.tvDueDate.setTextColor(Color.DKGRAY)
                binding.tvOverdue.visibility = android.view.View.GONE
                binding.root.setCardBackgroundColor(Color.WHITE)
            }

            binding.btnReturn.setOnClickListener { onReturnClick(tx) }
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<TransactionWithDetails>() {
        override fun areItemsTheSame(a: TransactionWithDetails, b: TransactionWithDetails) =
            a.transactionId == b.transactionId
        override fun areContentsTheSame(a: TransactionWithDetails, b: TransactionWithDetails) =
            a == b
    }
}
