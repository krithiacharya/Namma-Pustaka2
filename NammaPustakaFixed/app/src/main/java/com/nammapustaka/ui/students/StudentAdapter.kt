package com.nammapustaka.ui.students

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.nammapustaka.data.entity.Student
import com.nammapustaka.databinding.ItemStudentBinding

class StudentAdapter(
    private val onDelete: (Student) -> Unit
) : ListAdapter<Student, StudentAdapter.ViewHolder>(DiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemStudentBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) =
        holder.bind(getItem(position))

    inner class ViewHolder(private val binding: ItemStudentBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(student: Student) {
            binding.tvStudentName.text = student.name
            binding.tvClassRoll.text = "Class ${student.className} · Roll ${student.rollNumber}"
            binding.tvStats.text = "${student.booksRead} books · ${student.totalPagesRead} pages"
            binding.btnDelete.setOnClickListener { onDelete(student) }
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<Student>() {
        override fun areItemsTheSame(a: Student, b: Student) = a.id == b.id
        override fun areContentsTheSame(a: Student, b: Student) = a == b
    }
}
