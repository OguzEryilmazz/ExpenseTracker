package com.example.expensetracker

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.SearchView
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.expensetracker.data.model.CurrencyDataStore
import com.example.expensetracker.databinding.FragmentHarcamalarBinding
import com.example.expensetracker.ui.adapter.ExpensesAdapter
import com.example.expensetracker.viewmodel.ExpensesViewModel
import com.example.expensetracker.viewmodel.SharedCurrencyViewModel
import kotlinx.coroutines.launch

class HarcamalarFragment : Fragment() {

    private lateinit var binding: FragmentHarcamalarBinding
    private lateinit var adapter: ExpensesAdapter
    private lateinit var viewModel: ExpensesViewModel
    private lateinit var currencyDataStore: CurrencyDataStore
    private val sharedCurrencyViewModel by activityViewModels<SharedCurrencyViewModel>()

    private var usdRate = 1.0
    private var eurRate = 1.0

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View? {
        binding = FragmentHarcamalarBinding.inflate(inflater, container, false)

        // ViewModel bağlama
        viewModel = ViewModelProvider(requireActivity())[ExpensesViewModel::class.java]
        currencyDataStore = CurrencyDataStore(requireContext())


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

        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch {
                    currencyDataStore.usdRateFlow.collect {
                        usdRate = it
                        updateAdapterCurrency()
                    }
                }
                launch {
                    currencyDataStore.eurRateFlow.collect {
                        eurRate = it
                        updateAdapterCurrency()
                    }
                }
            }
        }

        // LiveData'yı gözlemleme
        viewModel.allExpenses.observe(viewLifecycleOwner) { expensesList ->
            adapter.updateExpenses(expensesList)
        }

        sharedCurrencyViewModel.currentCurrencyState.observe(viewLifecycleOwner) {
            updateAdapterCurrency()
        }

        return binding.root
    }

    private fun updateAdapterCurrency(){
        val state =sharedCurrencyViewModel.getCurrencyState()
        adapter.setCurrency(state, usdRate, eurRate)
    }
}
