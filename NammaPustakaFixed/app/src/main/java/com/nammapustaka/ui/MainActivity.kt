package com.nammapustaka.ui

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.google.android.material.badge.BadgeDrawable
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.nammapustaka.R
import com.nammapustaka.databinding.ActivityMainBinding
import com.nammapustaka.ui.addbook.AddBookActivity
import com.nammapustaka.ui.borrow.QRBorrowActivity
import com.nammapustaka.ui.students.StudentActivity
import com.nammapustaka.viewmodel.TransactionViewModel

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var transactionViewModel: TransactionViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)

        // Setup Navigation
        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        val navController = navHostFragment.navController
        binding.bottomNavView.setupWithNavController(navController)

        // Observe overdue count for badge
        transactionViewModel = ViewModelProvider(this)[TransactionViewModel::class.java]
        transactionViewModel.overdueCount.observe(this) { count ->
            val badge: BadgeDrawable = binding.bottomNavView.getOrCreateBadge(R.id.nav_borrow)
            if (count > 0) {
                badge.isVisible = true
                badge.number = count
            } else {
                badge.isVisible = false
            }
        }

        // FAB actions
        binding.fabAddBook.setOnClickListener {
            startActivity(Intent(this, AddBookActivity::class.java))
        }

        binding.btnQrBorrow.setOnClickListener {
            startActivity(Intent(this, QRBorrowActivity::class.java))
        }

        binding.btnStudents.setOnClickListener {
            startActivity(Intent(this, StudentActivity::class.java))
        }
    }
}
