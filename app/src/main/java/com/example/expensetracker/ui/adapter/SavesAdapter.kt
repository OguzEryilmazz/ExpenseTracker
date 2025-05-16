package com.example.expensetracker.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView

import com.example.expensetracker.data.entity.Saves
import com.example.expensetracker.databinding.CardDesignSavesBinding

class SavesAdapter : RecyclerView.Adapter<SavesAdapter.SavesViewHolder>() {

    private var savesList: List<Saves> = listOf()

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SavesViewHolder {
        val binding =
            CardDesignSavesBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return SavesViewHolder(binding)
    }

    override fun onBindViewHolder(holder: SavesViewHolder, position: Int) {
        val save = savesList[position]
        holder.binding.savesPriceText.text = save.saves_price.toString()
        holder.binding.savesDateText.text = save.saves_date
        holder.binding.savesDelete.setOnClickListener {
            onDeleteClick(save)
        }
    }

    override fun getItemCount(): Int {
        return savesList.size
    }

    inner class SavesViewHolder(val binding: CardDesignSavesBinding) :
        RecyclerView.ViewHolder(binding.root)

    fun updateSaves(saves: List<Saves>){
        savesList =saves
        notifyDataSetChanged()
    }
    var onDeleteClick: (Saves) -> Unit = {}
}
