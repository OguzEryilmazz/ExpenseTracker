package com.example.expensetracker.data.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.example.expensetracker.data.entity.Notifications

@Dao
interface NotificationsDao {
    @Insert
    fun insertNotifications(notification: Notifications)

    @Query("SELECT * FROM notifications ORDER BY timestamp DESC")
    fun getAllNotifications(): LiveData<List<Notifications>>

    @Delete
    fun deleteNotifications(notification: Notifications)
}
