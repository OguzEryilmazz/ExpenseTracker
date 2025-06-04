package com.example.expensetracker.room

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.expensetracker.data.dao.NotificationsDao
import com.example.expensetracker.data.entity.Expenses
import com.example.expensetracker.data.entity.Goals
import com.example.expensetracker.data.entity.Notifications
import com.example.expensetracker.data.entity.Saves

@Database(entities =[Expenses ::class , Goals::class , Saves::class , Notifications::class] , version =10  )
abstract class AppDatabase : RoomDatabase() {
    abstract fun expensesDao() : ExpensesDao
    abstract fun goalsDao() : GoalsDao
    abstract fun savesDao() : SavesDao
    abstract fun notificationsDao() : NotificationsDao

    companion object {


        val MIGRATION_9_10 = object : Migration(9, 10) {
            override fun migrate(database: SupportSQLiteDatabase) {
                // NOT NULL olan goals_description sütunu için default değer olarak boş string veriyoruz.
                database.execSQL("ALTER TABLE goals ADD COLUMN goals_description TEXT NOT NULL DEFAULT ''")
            }
        }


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
            )   .build()
    }

}