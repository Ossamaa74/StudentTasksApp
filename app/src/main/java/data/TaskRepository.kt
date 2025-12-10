package com.example.studenttasks.data

class TaskRepository(private val dao: TaskDao) {
    // This function just passes the task to the DAO
    suspend fun addTask(task: Task) {
        dao.insertTask(task)
    }
}