package com.example.studenttasks.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface TaskDao {
    // Inserts a new task. 'suspend' means it runs in the background.
    @Insert
    suspend fun insertTask(task: Task)

    // Updates an existing task (e.g., marking it as done).
    @Update
    suspend fun updateTask(task: Task)

    // Deletes a specific task.
    @Delete
    suspend fun deleteTask(task: Task)

    // Gets all tasks. 'Flow' means if data changes, the UI updates automatically.
    @Query("SELECT * FROM tasks")
    fun getAllTasks(): Flow<List<Task>>
}