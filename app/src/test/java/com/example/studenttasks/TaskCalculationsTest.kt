package com.example.studenttasks

import com.example.studenttasks.data.Task
import com.example.studenttasks.logic.TaskCalculations
import org.junit.Assert.assertEquals
import org.junit.Test

class TaskCalculationsTest {

    @Test
    fun calculateProgress_returnsZero_whenListIsEmpty() {
        // 1. Arrange: Create an empty list of tasks
        val tasks = emptyList<Task>()

        // 2. Act: Call our calculation function
        val result = TaskCalculations.calculateProgress(tasks)

        // 3. Assert: We expect the result to be 0
        assertEquals(0, result)
    }

    @Test
    fun calculateProgress_returnsCorrectPercentage() {
        // 1. Arrange: Create a list with 1 done task and 1 not done task
        // (Total 2 tasks, 1 finished = 50% progress)
        val tasks = listOf(
            Task(name = "Study Kotlin", isDone = true),
            Task(name = "Study Flutter", isDone = false)
        )

        // 2. Act: Call our calculation function
        val result = TaskCalculations.calculateProgress(tasks)

        // 3. Assert: We expect the result to be 50
        assertEquals(50, result)
    }
}