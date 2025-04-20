package com.example.expensetracker

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.expensetracker.data.entity.Expenses
import com.example.expensetracker.databinding.FragmentHarcamalarBinding
import com.example.expensetracker.room.AppDatabase
import com.example.expensetracker.ui.adapter.ExpensesAdapter
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext


class HarcamalarFragment : Fragment() {

    private lateinit var binding: FragmentHarcamalarBinding
    private lateinit var adapter: ExpensesAdapter
    private var expensesList: List<Expenses> = listOf()
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentHarcamalarBinding.inflate(inflater, container, false)
        val db = AppDatabase.invoke(requireContext())
        val dao = db.expensesDao()

        binding.rv.layoutManager = LinearLayoutManager(requireContext())

        GlobalScope.launch(Dispatchers.Main) {
            expensesList = withContext(Dispatchers.IO) {
                dao.getAllExpenses()
            }

            adapter = ExpensesAdapter(expensesList) { expenseToDelete ->
                GlobalScope.launch(Dispatchers.IO) {
                    dao.deleteExpense(expenseToDelete)
                    expensesList = dao.getAllExpenses()
                    withContext(Dispatchers.Main) {
                        adapter.expensesList = expensesList
                        adapter.notifyDataSetChanged()
                    }
                }
            }

            binding.rv.adapter = adapter
        }


        return binding.root
    }

}