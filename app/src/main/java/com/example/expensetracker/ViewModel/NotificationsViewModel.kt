package com.example.expensetracker.viewmodel

import android.app.Application
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.expensetracker.data.dao.NotificationsDao
import com.example.expensetracker.data.entity.Notifications
import com.example.expensetracker.room.AppDatabase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import android.Manifest
import androidx.annotation.RequiresPermission
import com.example.expensetracker.R

class NotificationsViewModel(application: Application) : AndroidViewModel(application) {

    private val appContext = getApplication<Application>()

    private val dao: NotificationsDao = AppDatabase.invoke(application).notificationsDao()
    val allNotifications: LiveData<List<Notifications>> = dao.getAllNotifications()

    fun insertNotifications(notification: Notifications) {
        viewModelScope.launch(Dispatchers.IO) {
            dao.insertNotifications(notification)
        }
    }
    fun deleteNotifications (notification: Notifications){
        viewModelScope.launch(Dispatchers.IO) {
            dao.deleteNotifications(notification)
        }
    }
    @RequiresPermission(Manifest.permission.POST_NOTIFICATIONS)
    fun sendSaveNotification(title: String, message: String) {

        val builder = NotificationCompat.Builder(appContext, "kanal_id")
            .setSmallIcon(R.drawable.my_pig)
            .setContentTitle(title)
            .setContentText(message)
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)

        NotificationManagerCompat.from(appContext).notify(title.hashCode(), builder.build())

        viewModelScope.launch {
            val notification = Notifications(
                notif_title = title,
                notif_message = message
            )
            insertNotifications(notification)
        }
    }
}
