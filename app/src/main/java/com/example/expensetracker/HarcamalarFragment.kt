package com.example.expensetracker

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.SearchView
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.expensetracker.databinding.FragmentHarcamalarBinding
import com.example.expensetracker.ui.adapter.ExpensesAdapter
import com.example.expensetracker.viewmodel.ExpensesViewModel

class HarcamalarFragment : Fragment() {

    private lateinit var binding: FragmentHarcamalarBinding
    private lateinit var adapter: ExpensesAdapter
    private lateinit var viewModel: ExpensesViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View? {
        binding = FragmentHarcamalarBinding.inflate(inflater, container, false)

        // ViewModel bağlama
        viewModel = ViewModelProvider(requireActivity())[ExpensesViewModel::class.java]

        // Adapter'ı oluşturma
        adapter = ExpensesAdapter()
        adapter.onDeleteClick = { expenseToDelete ->
            viewModel.deleteExpense(expenseToDelete)
        }

        binding.searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                return false
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                adapter.filterExpenses(newText.orEmpty())
                return true
            }
        })


        binding.rv.layoutManager = LinearLayoutManager(requireContext())
        binding.rv.adapter = adapter

        // LiveData'yı gözlemleme
        viewModel.allExpenses.observe(viewLifecycleOwner) { expensesList ->
            adapter.updateExpenses(expensesList)
        }
        // Veri güncellendiğinde adapter'ı bilgilendir
        return binding.root
    }
}
