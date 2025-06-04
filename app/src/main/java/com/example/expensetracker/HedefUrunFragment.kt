package com.example.expensetracker

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.Navigation
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.expensetracker.data.model.CurrencyDataStore
import com.example.expensetracker.databinding.FragmentHedefUrunBinding
import com.example.expensetracker.ui.adapter.GoalsAdapter
import com.example.expensetracker.viewmodel.GoalsViewModel
import com.example.expensetracker.viewmodel.SharedCurrencyViewModel
import kotlinx.coroutines.launch

class HedefUrunFragment : Fragment() {

    private lateinit var binding: FragmentHedefUrunBinding
    private lateinit var currencyDataStore: CurrencyDataStore
    private lateinit var adapter: GoalsAdapter
    private lateinit var viewModel: GoalsViewModel
    private val sharedCurrencyViewModel by activityViewModels<SharedCurrencyViewModel>()

    private var usdRate = 1.0
    private var eurRate = 1.0

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentHedefUrunBinding.inflate(inflater, container, false)

        viewModel = ViewModelProvider(requireActivity())[GoalsViewModel::class.java]
        currencyDataStore = CurrencyDataStore(requireContext())

        adapter = GoalsAdapter()
        adapter.onDeleteClick = { goalsToDelete ->
            viewModel.deleteGoal(goalsToDelete)
        }
        adapter.onItemClick = {selectedGoal ->
            val action = HedefUrunFragmentDirections.hedefEkleGecis(selectedGoal)
            findNavController().navigate(action)
        }
        viewModel.allGoals.observe(viewLifecycleOwner) { goalsList ->
            adapter.updateGoals(goalsList)
        }

        binding.rvGoals.layoutManager = LinearLayoutManager(requireContext())
        binding.rvGoals.adapter = adapter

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

        binding.fab.setOnClickListener {
            Navigation.findNavController(it).navigate(R.id.hedefEkleGecis)
        }

        sharedCurrencyViewModel.currentCurrencyState.observe(viewLifecycleOwner) {
            updateAdapterCurrency()
        }
        return binding.root
    }

    private fun updateAdapterCurrency() {
        val state = sharedCurrencyViewModel.getCurrencyState()
        adapter.setCurrency(state, usdRate, eurRate)
    }
}