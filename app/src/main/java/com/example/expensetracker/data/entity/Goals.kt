package com.example.expensetracker.data.entity

import android.os.Parcelable
import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.parcelize.Parcelize
import java.io.Serializable

@Parcelize
@Entity(tableName = "goals")
data class Goals (
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "goals_id") var goals_id : Int,
    @ColumnInfo(name = "goals_name") var goals_name: String,
    @ColumnInfo(name = "goals_price") var goals_price: Int,
    @ColumnInfo(name = "goals_dollar") var goals_dollar: Int,
    @ColumnInfo(name = "goals_euro") var goals_euro: Int,
    @ColumnInfo(name = "goals_pic") var goals_pic: ByteArray ,
    @ColumnInfo(name = "goals_description") var goals_description : String
    //ByteArray() tut

) :  Parcelable , Serializable {

}