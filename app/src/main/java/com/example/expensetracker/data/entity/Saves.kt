package com.example.expensetracker.data.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import org.jetbrains.annotations.NotNull
import java.io.Serializable

@Entity(tableName = "saves")
data class Saves(
    @ColumnInfo(name = "saves_price") var saves_price: Int,
    @ColumnInfo(name = "saves_date") var saves_date: String,
    @ColumnInfo(name = "saves_dollar") var saves_dollar: Int,
    @ColumnInfo(name = "saves_euro") var saves_euro: Int
) : Serializable {
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "saves_id")
    var saves_id: Int = 0
}