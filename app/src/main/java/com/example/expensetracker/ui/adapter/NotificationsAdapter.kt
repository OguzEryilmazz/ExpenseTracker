package com.example.expensetracker.ui.adapter

import androidx.core.app.NotificationCompat
import com.example.expensetracker.data.entity.Expenses
import com.example.expensetracker.data.entity.Saves

class NotificationsAdapter(var savesList: List<Saves> , private val  onDeleteClick :(Saves)-> Unit) {
}