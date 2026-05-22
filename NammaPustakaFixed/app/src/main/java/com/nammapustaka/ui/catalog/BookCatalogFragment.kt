package com.nammapustaka.ui.catalog

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.widget.addTextChangedListener
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.GridLayoutManager
import com.google.android.material.chip.Chip
import com.nammapustaka.R
import com.nammapustaka.data.entity.BookCategory
import com.nammapustaka.databinding.FragmentBookCatalogBinding
import com.nammapustaka.viewmodel.BookViewModel

class BookCatalogFragment : Fragment() {

    private var _binding: FragmentBookCatalogBinding? = null
    private val binding get() = _binding!!

    private lateinit var bookViewModel: BookViewModel
    private lateinit var bookAdapter: BookAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentBookCatalogBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        bookViewModel = ViewModelProvider(requireActivity())[BookViewModel::class.java]

        setupRecyclerView()
        setupSearch()
        setupCategoryChips()
        observeBooks()
    }

    private fun setupRecyclerView() {
        bookAdapter = BookAdapter { book ->
            val intent = Intent(requireContext(), BookDetailActivity::class.java)
            intent.putExtra("BOOK_ID", book.id)
            startActivity(intent)
        }
        binding.rvBooks.apply {
            layoutManager = GridLayoutManager(requireContext(), 2)
            adapter = bookAdapter
        }
    }

    private fun setupSearch() {
        binding.etSearch.addTextChangedListener { text ->
            bookViewModel.setSearchQuery(text.toString())
        }
    }

    private fun setupCategoryChips() {
        // "All" chip
        binding.chipAll.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) bookViewModel.setCategory(null)
        }
        // Category chips
        val chipMap = mapOf(
            binding.chipStory to BookCategory.STORY,
            binding.chipScience to BookCategory.SCIENCE,
            binding.chipHistory to BookCategory.HISTORY,
            binding.chipKannada to BookCategory.KANNADA,
            binding.chipMaths to BookCategory.MATHEMATICS,
            binding.chipOther to BookCategory.OTHER
        )
        chipMap.forEach { (chip, category) ->
            chip.setOnCheckedChangeListener { _, isChecked ->
                if (isChecked) bookViewModel.setCategory(category)
            }
        }
    }

    private fun observeBooks() {
        bookViewModel.filteredBooks.observe(viewLifecycleOwner) { books ->
            bookAdapter.submitList(books)
            binding.tvEmptyState.visibility = if (books.isEmpty()) View.VISIBLE else View.GONE
            binding.tvBookCount.text = "${books.size} books"
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
