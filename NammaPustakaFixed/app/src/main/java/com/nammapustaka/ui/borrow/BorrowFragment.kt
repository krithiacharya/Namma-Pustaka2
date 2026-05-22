package com.nammapustaka.ui.borrow

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.nammapustaka.databinding.FragmentBorrowBinding
import com.nammapustaka.viewmodel.TransactionViewModel

class BorrowFragment : Fragment() {

    private var _binding: FragmentBorrowBinding? = null
    private val binding get() = _binding!!
    private lateinit var transactionViewModel: TransactionViewModel
    private lateinit var transactionAdapter: TransactionAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentBorrowBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        transactionViewModel = ViewModelProvider(requireActivity())[TransactionViewModel::class.java]

        transactionAdapter = TransactionAdapter(
            onReturnClick = { tx ->
                transactionViewModel.returnBook(
                    tx.transactionId, tx.bookId, tx.studentId, 0
                )
            }
        )
        binding.rvTransactions.layoutManager = LinearLayoutManager(requireContext())
        binding.rvTransactions.adapter = transactionAdapter

        // Toggle between Active & Overdue
        binding.chipActive.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) observeActive() else observeOverdue()
        }
        binding.chipOverdue.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) observeOverdue()
        }

        observeActive()

        transactionViewModel.overdueCount.observe(viewLifecycleOwner) { count ->
            binding.chipOverdue.text = "Overdue ($count)"
        }
    }

    private fun observeActive() {
        transactionViewModel.activeTransactions.observe(viewLifecycleOwner) { list ->
            transactionAdapter.submitList(list)
            binding.tvEmpty.visibility = if (list.isEmpty()) View.VISIBLE else View.GONE
        }
    }

    private fun observeOverdue() {
        transactionViewModel.overdueTransactions.observe(viewLifecycleOwner) { list ->
            transactionAdapter.submitList(list)
            binding.tvEmpty.visibility = if (list.isEmpty()) View.VISIBLE else View.GONE
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
