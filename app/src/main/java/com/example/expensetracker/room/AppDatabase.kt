package com.example.expensetracker.room

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.expensetracker.data.entity.Expenses
import com.example.expensetracker.data.entity.Goals
import com.example.expensetracker.data.entity.Saves

@Database(entities =[Expenses ::class , Goals::class , Saves::class] , version =7  )
abstract class AppDatabase : RoomDatabase() {
    abstract fun expensesDao() : ExpensesDao
    abstract fun goalsDao() : GoalsDao
    abstract fun savesDao() : SavesDao

    companion object {
        @Volatile
        private var instance: AppDatabase? = null
        private val LOCK = Any()

        operator fun invoke(context: Context): AppDatabase {
            return instance ?: synchronized(LOCK) {
                instance ?: buildDatabase(context).also {
                    instance = it
                }
            }
        }

        private fun buildDatabase(context: Context) =
            Room.databaseBuilder(
                context.applicationContext,
                AppDatabase::class.java,
                "expenses_db"
            )
                .fallbackToDestructiveMigration()
                .build()
    }


}