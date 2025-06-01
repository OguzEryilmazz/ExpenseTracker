package com.example.expensetracker.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView

import com.example.expensetracker.data.entity.Saves
import com.example.expensetracker.databinding.CardDesignSavesBinding

class SavesAdapter : RecyclerView.Adapter<SavesAdapter.SavesViewHolder>() {

    private var savesList: List<Saves> = listOf()
    private var currencyState : Int = 0
    private var usdRate: Double = 1.0
    private var eurRate: Double = 1.0

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SavesViewHolder {
        val binding =
            CardDesignSavesBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return SavesViewHolder(binding)
    }

    override fun onBindViewHolder(holder: SavesViewHolder, position: Int) {
        val save = savesList[position]

        val (convertedAmount, symbol) = when (currencyState) {
            1 -> Pair(save.saves_price * usdRate, "$")
            2 -> Pair(save.saves_price * eurRate, "€")
            else -> Pair(save.saves_price.toDouble(), "₺")
        }

        holder.binding.savesPriceText.text = String.format("%.2f", convertedAmount)
        holder.binding.savesDateText.text = save.saves_date
        holder.binding.textView15.text =symbol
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

    fun setCurrency(state : Int , usd: Double , eur: Double){
        this.currencyState =state
        this.usdRate = usd
        this.eurRate = eur
        notifyDataSetChanged()
    }

    var onDeleteClick: (Saves) -> Unit = {}
}
