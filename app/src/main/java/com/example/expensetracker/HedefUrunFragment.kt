package com.example.expensetracker

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.Navigation
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.expensetracker.databinding.FragmentHedefUrunBinding
import com.example.expensetracker.ui.adapter.GoalsAdapter
import com.example.expensetracker.viewmodel.GoalsViewModel

class HedefUrunFragment : Fragment() {

private lateinit var binding: FragmentHedefUrunBinding
private lateinit var adapter: GoalsAdapter
private lateinit var viewModel: GoalsViewModel

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        binding =FragmentHedefUrunBinding.inflate(inflater, container, false)

        viewModel= ViewModelProvider(requireActivity())[GoalsViewModel::class.java]

        adapter= GoalsAdapter()
        adapter.onDeleteClick ={ goalsToDelete ->
            viewModel.deleteGoal(goalsToDelete)
        }
        viewModel.allGoals.observe(viewLifecycleOwner) {goalsList ->
            adapter.updateGoals(goalsList)
        }

        binding.rvGoals.layoutManager = LinearLayoutManager(requireContext())
        binding.rvGoals.adapter=adapter

        binding.fab.setOnClickListener {
            Navigation.findNavController(it).navigate(R.id.hedefEkleGecis)
        }

        return binding.root
    }
}