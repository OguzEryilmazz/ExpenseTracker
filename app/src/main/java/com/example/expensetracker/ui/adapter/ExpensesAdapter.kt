package com.example.expensetracker.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.expensetracker.data.entity.Expenses
import com.example.expensetracker.databinding.CardDesignBinding

class ExpensesAdapter : RecyclerView.Adapter<ExpensesAdapter.ExpenseViewHolder>() {

    private var expensesList: List<Expenses> = listOf()

    inner class ExpenseViewHolder(val binding: CardDesignBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ExpenseViewHolder {
        val binding = CardDesignBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ExpenseViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ExpenseViewHolder, position: Int) {
        val expense = expensesList[position]
        holder.binding.textViewDate.text = expense.expenses_date
        holder.binding.textViewPrice.text = expense.expenses_price.toString()
        holder.binding.textViewType.text = expense.expenses_type
        holder.binding.expensesDelete.setOnClickListener {
            onDeleteClick(expense)
        }
    }

    override fun getItemCount(): Int {
        return expensesList.size
    }

    fun updateExpenses(expenses: List<Expenses>) {
        expensesList = expenses
        notifyDataSetChanged()
    }

    var onDeleteClick: (Expenses) -> Unit = {}
}
