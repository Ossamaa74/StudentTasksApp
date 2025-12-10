package com.example.studenttasks

import com.example.studenttasks.data.Task
import com.example.studenttasks.data.TaskDao
import com.example.studenttasks.data.TaskRepository
import kotlinx.coroutines.runBlocking
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.Mockito.verify

class RepositoryTest {

    @Test
    fun addTask_callsDaoInsert() = runBlocking {
        // 1. Create a "Fake" DAO (Mock)
        val mockDao = mock(TaskDao::class.java)

        // 2. Create the Repository using the Fake DAO
        val repository = TaskRepository(mockDao)

        // 3. Create a dummy task
        val task = Task(name = "Test Task")

        // 4. Call the function we want to test
        repository.addTask(task)

        // 5. VERIFY: Did the repository actually call 'insertTask' on our fake DAO?
        verify(mockDao).insertTask(task)
    }
}