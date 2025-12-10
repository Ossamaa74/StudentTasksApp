package com.example.studenttasks.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

// We list all our Entities (tables) here
@Database(entities = [Task::class], version = 1)
abstract class TaskDatabase : RoomDatabase() {

    // This connects the Database to the DAO
    abstract fun taskDao(): TaskDao

    // This "companion object" part ensures we only ever have ONE database connection
    // (This is called a Singleton pattern)
    companion object {
        @Volatile
        private var INSTANCE: TaskDatabase? = null

        fun getDatabase(context: Context): TaskDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    TaskDatabase::class.java,
                    "task_database" // The name of the actual file on the phone
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}