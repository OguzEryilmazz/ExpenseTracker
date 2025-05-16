package com.example.expensetracker.room

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.expensetracker.data.entity.Saves


@Dao
interface SavesDao {

    @Insert
    fun insertSaves(saves: Saves)

    @Query("SELECT * FROM saves ORDER BY saves_id DESC")
    fun getAllSaves(): LiveData<List<Saves>>

    @Query("SELECT SUM(saves_price) FROM saves")
    fun getTotalSaves(): LiveData<Int>

    @Delete
    fun deleteSaves(saves: Saves)

    @Update
    fun updateSaves(saves: Saves)
}
