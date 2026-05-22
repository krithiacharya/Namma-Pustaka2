package com.nammapustaka.ui.students

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.nammapustaka.data.entity.Student
import com.nammapustaka.databinding.ActivityStudentBinding
import com.nammapustaka.viewmodel.StudentViewModel

class StudentActivity : AppCompatActivity() {

    private lateinit var binding: ActivityStudentBinding
    private lateinit var studentViewModel: StudentViewModel
    private lateinit var studentAdapter: StudentAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityStudentBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Manage Students"

        studentViewModel = ViewModelProvider(this)[StudentViewModel::class.java]

        studentAdapter = StudentAdapter(
            onDelete = { student -> studentViewModel.deleteStudent(student) }
        )
        binding.rvStudents.layoutManager = LinearLayoutManager(this)
        binding.rvStudents.adapter = studentAdapter

        studentViewModel.allStudents.observe(this) { students ->
            studentAdapter.submitList(students)
            binding.tvEmpty.visibility = if (students.isEmpty()) View.VISIBLE else View.GONE
        }

        binding.btnAddStudent.setOnClickListener { addStudent() }
    }

    private fun addStudent() {
        val name = binding.etStudentName.text.toString().trim()
        val className = binding.etClassName.text.toString().trim()
        val roll = binding.etRollNumber.text.toString().trim()

        if (name.isBlank()) { binding.etStudentName.error = "Required"; return }
        if (className.isBlank()) { binding.etClassName.error = "Required"; return }
        if (roll.isBlank()) { binding.etRollNumber.error = "Required"; return }

        studentViewModel.addStudent(Student(name = name, className = className, rollNumber = roll))
        binding.etStudentName.setText("")
        binding.etClassName.setText("")
        binding.etRollNumber.setText("")
        Toast.makeText(this, "$name added!", Toast.LENGTH_SHORT).show()
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}
