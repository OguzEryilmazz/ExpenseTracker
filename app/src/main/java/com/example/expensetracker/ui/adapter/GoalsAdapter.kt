package com.example.expensetracker.ui.adapter

import android.annotation.SuppressLint
import android.graphics.BitmapFactory
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.expensetracker.data.entity.Goals
import com.example.expensetracker.databinding.CardDesignGoalsBinding


class GoalsAdapter : RecyclerView.Adapter<GoalsAdapter.GoalViewHolder>() {

    private var goalsList: List<Goals> =listOf()

    inner class GoalViewHolder(val binding: CardDesignGoalsBinding): RecyclerView.ViewHolder(binding.root)


    @SuppressLint("SuspiciousIndentation")
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): GoalViewHolder {
    val binding = CardDesignGoalsBinding.inflate(LayoutInflater.from(parent.context),parent,false)
        return GoalViewHolder(binding)
    }

    override fun onBindViewHolder(holder: GoalViewHolder, position: Int) {
        val goal =goalsList[position]
        holder.binding.textViewGoals.text= goal.goals_name
        holder.binding.textViewGoals.text = goal.goals_name
        holder.binding.textGoalPrice.text =goal.goals_price.toString()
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

    fun updateGoals(goals: List<Goals>){
        goalsList=goals
        notifyDataSetChanged()
    }
    var onDeleteClick :(Goals) -> Unit ={}
}