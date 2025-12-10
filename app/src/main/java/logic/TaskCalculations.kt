package com.example.studenttasks.logic

import com.example.studenttasks.data.Task

object TaskCalculations {

    // Simple logic: Calculates percentage of completed tasks
    // Example: If you have 2 tasks and 1 is done, it returns 50
    fun calculateProgress(tasks: List<Task>): Int {
        if (tasks.isEmpty()) {
            return 0
        }
        val completedCount = tasks.count { it.isDone }
        return (completedCount * 100) / tasks.size
    }
}