package com.example.expensetracker.data.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import java.io.Serializable

@Entity(tableName = "notifications")
data class Notifications(
    @ColumnInfo(name = "notif_title") var notif_title : String ,
    @ColumnInfo(name = "notif_message") var notif_message : String,
    @ColumnInfo(name = "timestamp") var timestamp: Long = System.currentTimeMillis()
) : Serializable {
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "notif_id")
    var notif_id: Int = 0
}