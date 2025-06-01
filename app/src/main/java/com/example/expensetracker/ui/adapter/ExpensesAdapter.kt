package com.example.expensetracker.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.expensetracker.data.entity.Expenses
import com.example.expensetracker.databinding.CardDesignBinding

class ExpensesAdapter : RecyclerView.Adapter<ExpensesAdapter.ExpenseViewHolder>() {

    private var fullList: List<Expenses> = listOf()
    private var expensesList: List<Expenses> = listOf()
    private var usdRate = 1.0
    private var eurRate = 1.0
    private var currencyState = 0

    inner class ExpenseViewHolder(val binding: CardDesignBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ExpenseViewHolder {
        val binding = CardDesignBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ExpenseViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ExpenseViewHolder, position: Int) {
        val expense = expensesList[position]

        val(convertedAmount , symbol) =when (currencyState){
            1-> Pair( expense.expenses_price * usdRate, "$")
            2-> Pair ( expense.expenses_price * eurRate, "€")
            else -> Pair(expense.expenses_price.toDouble(), "₺")
        }

        holder.binding.textViewDate.text = expense.expenses_date
        holder.binding.textViewPrice.text = String.format("%.2f", convertedAmount)
        holder.binding.textViewType.text = expense.expenses_type
        holder.binding.expensesCurrency.text =symbol
        holder.binding.expensesDelete.setOnClickListener {
            onDeleteClick(expense)
        }
    }

    fun filterExpenses(query: String) {
        val filteredList = if (query.isEmpty()) {
            fullList
        } else {
            val matched = fullList.filter {
                it.expenses_type.contains(query, ignoreCase = true)
            }
            matched + fullList.filterNot { it in matched }
        }

        expensesList = filteredList
        notifyDataSetChanged()
    }

    override fun getItemCount(): Int {
        return expensesList.size
    }

    fun updateExpenses(expenses: List<Expenses>) {
        fullList = expenses
        expensesList = expenses
        notifyDataSetChanged()
    }

    fun setCurrency(state : Int ,usd : Double , eur : Double){
        this.currencyState =state
        this.usdRate =usd
        this.eurRate = eur
        notifyDataSetChanged()
    }

    var onDeleteClick: (Expenses) -> Unit = {}
}
