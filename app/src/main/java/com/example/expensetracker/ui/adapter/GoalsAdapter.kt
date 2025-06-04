package com.example.expensetracker.ui.adapter

import android.annotation.SuppressLint
import android.graphics.BitmapFactory
import android.os.Bundle
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.navigation.findNavController
import androidx.recyclerview.widget.RecyclerView
import com.example.expensetracker.R
import com.example.expensetracker.data.entity.Goals
import com.example.expensetracker.databinding.CardDesignGoalsBinding


class GoalsAdapter : RecyclerView.Adapter<GoalsAdapter.GoalViewHolder>() {

    private var goalsList: List<Goals> = listOf()
    private var currencyState = 0
    private var usdRate = 1.0
    private var eurRate = 1.0

    inner class GoalViewHolder(val binding: CardDesignGoalsBinding) :
        RecyclerView.ViewHolder(binding.root)

    @SuppressLint("SuspiciousIndentation")
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): GoalViewHolder {
        val binding =
            CardDesignGoalsBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return GoalViewHolder(binding)
    }

    override fun onBindViewHolder(holder: GoalViewHolder, position: Int) {
        val goal = goalsList[position]

        val (convertedAmount, symbol) = when (currencyState) {
            1 -> Pair(goal.goals_price * usdRate, "$")
            2 -> Pair(goal.goals_price * eurRate, "€")
            else -> Pair(goal.goals_price.toDouble(), "₺")
        }
        holder.binding.textViewGoals.text = goal.goals_name
        holder.binding.textGoalPrice.text = String.format("%.2f", convertedAmount)
        holder.binding.goalsCurrency.text = symbol
        holder.binding.goalsTextP.text = goal.goals_description
        holder.binding.cardViewGoals.setOnClickListener {
            onItemClick(goal)
        }

        holder.binding.goalsDelete.setOnClickListener {
            onDeleteClick(goal)
        }

// ByteArray -> Bitmap -> ImageView
// ByteArray olarak veritabanında tuttuğum resmi png ye çevirip reyclerview a bastırıyorum
        val bitmap = BitmapFactory.decodeByteArray(goal.goals_pic, 0, goal.goals_pic.size)
        holder.binding.imageGoals.setImageBitmap(bitmap)

    }

    override fun getItemCount(): Int {
        return goalsList.size
    }

    fun updateGoals(goals: List<Goals>) {
        goalsList = goals
        notifyDataSetChanged()
    }

    fun setCurrency(state: Int, usd: Double, eur: Double) {
        this.currencyState = state
        this.usdRate = usd
        this.eurRate = eur
        notifyDataSetChanged()
    }

    var onDeleteClick: (Goals) -> Unit = {}
    var onItemClick : (Goals) -> Unit = {}
}