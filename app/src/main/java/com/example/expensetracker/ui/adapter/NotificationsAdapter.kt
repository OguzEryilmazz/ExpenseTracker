package com.example.expensetracker.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.app.NotificationCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.expensetracker.data.entity.Expenses
import com.example.expensetracker.data.entity.Goals
import com.example.expensetracker.data.entity.Notifications
import com.example.expensetracker.data.entity.Saves
import com.example.expensetracker.databinding.CardDesignNotificationsBinding

class NotificationsAdapter : RecyclerView.Adapter<NotificationsAdapter.NotificationsViewHolder>() {

    private var notificationsList : List<Notifications> =listOf()

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NotificationsViewHolder {
        val binding = CardDesignNotificationsBinding.inflate(LayoutInflater.from(parent.context) ,parent , false )
        return NotificationsViewHolder(binding)
    }

    override fun onBindViewHolder(holder: NotificationsViewHolder, position: Int) {
        val notificaiton =notificationsList[position]
        holder.binding.notificationsTextP.text = notificaiton.notif_message
        holder.binding.notificationsTitle.text = notificaiton.notif_title
        holder.binding.notificaitonsDelete.setOnClickListener {
            onDeleteClick(notificaiton)
        }
    }

    override fun getItemCount(): Int {
        return notificationsList.size
    }

    inner class NotificationsViewHolder(val binding: CardDesignNotificationsBinding) : RecyclerView.ViewHolder(binding.root)

    fun updateNotifications(notifications: List <Notifications>){
        notificationsList= notifications
        notifyDataSetChanged()
    }

    var onDeleteClick :(Notifications) -> Unit ={}
}