package com.example.expensetracker.data.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import java.io.Serializable

@Entity(tableName = "expenses")
data class Expenses(
    @ColumnInfo(name = "expenses_price") var expenses_price: Int,
    @ColumnInfo(name = "expenses_date") var expenses_date: String,
    @ColumnInfo(name = "expenses_type") var expenses_type: String,
    @ColumnInfo(name = "expenses_euro") var expenses_euro: Int,
    @ColumnInfo(name = "expenses_dollar") var expenses_dollar: Int,

) : Serializable {

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "expenses_id")
    var expenses_id: Int = 0
}
