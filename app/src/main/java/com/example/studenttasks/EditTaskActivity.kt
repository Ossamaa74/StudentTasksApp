package com.example.studenttasks

import android.annotation.SuppressLint
import android.app.AlarmManager
import android.app.DatePickerDialog
import android.app.PendingIntent
import android.app.TimePickerDialog // Added this import
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.DatePicker
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.studenttasks.data.Task
import java.text.SimpleDateFormat
import java.util.*

class EditTaskActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val taskId = intent.getIntExtra("taskId", 0)
        val taskName = intent.getStringExtra("taskName") ?: ""
        val taskIsDone = intent.getBooleanExtra("taskIsDone", false)
        val taskDueDate = intent.getLongExtra("taskDueDate", -1L)

        val initialDate = if (taskDueDate != -1L) taskDueDate else null
        val viewModel: TaskViewModel by viewModels()

        setContent {
            EditTaskScreen(
                initialName = taskName,
                initialDate = initialDate,
                onSave = { newName, newDate ->
                    val updatedTask = Task(
                        id = taskId,
                        name = newName,
                        isDone = taskIsDone,
                        dueDate = newDate
                    )

                    if (taskId == 0) {
                        viewModel.addTask(updatedTask.name)
                    } else {
                        viewModel.updateTask(updatedTask)
                        // SCHEDULE ALARM HERE
                        if (newDate != null && newDate > System.currentTimeMillis()) {
                            scheduleNotification(this, newName, taskId, newDate)
                        }
                    }
                    finish()
                },
                onDelete = {
                    val taskToDelete = Task(id = taskId, name = taskName, isDone = taskIsDone)
                    viewModel.deleteTask(taskToDelete)
                    finish()
                }
            )
        }
    }

    @SuppressLint("ScheduleExactAlarm")
    private fun scheduleNotification(context: Context, taskName: String, taskId: Int, timeInMillis: Long) {
        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
        val intent = Intent(context, TaskNotificationReceiver::class.java).apply {
            putExtra("taskName", taskName)
            putExtra("taskId", taskId)
        }

        val pendingIntent = PendingIntent.getBroadcast(
            context,
            taskId,
            intent,
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
        )

        try {
            alarmManager.setExact(AlarmManager.RTC_WAKEUP, timeInMillis, pendingIntent)
        } catch (e: SecurityException) {
            e.printStackTrace()
        }
    }
}

@Composable
fun EditTaskScreen(
    initialName: String,
    initialDate: Long?,
    onSave: (String, Long?) -> Unit,
    onDelete: () -> Unit
) {
    var name by remember { mutableStateOf(initialName) }
    var selectedDate by remember { mutableStateOf(initialDate) }
    val context = LocalContext.current
    val calendar = Calendar.getInstance()

    // 1. The Date Picker
    val datePickerDialog = DatePickerDialog(
        context,
        { _: DatePicker, year: Int, month: Int, dayOfMonth: Int ->
            // Update calendar with the chosen date
            calendar.set(Calendar.YEAR, year)
            calendar.set(Calendar.MONTH, month)
            calendar.set(Calendar.DAY_OF_MONTH, dayOfMonth)

            // 2. Immediately launch the Time Picker after Date is picked
            TimePickerDialog(
                context,
                { _, hourOfDay, minute ->
                    // Update calendar with chosen time
                    calendar.set(Calendar.HOUR_OF_DAY, hourOfDay)
                    calendar.set(Calendar.MINUTE, minute)
                    calendar.set(Calendar.SECOND, 0)

                    // Save the full timestamp
                    selectedDate = calendar.timeInMillis
                },
                calendar.get(Calendar.HOUR_OF_DAY), // Default to current hour
                calendar.get(Calendar.MINUTE),      // Default to current minute
                false // false = AM/PM mode, true = 24 Hour mode
            ).show()
        },
        calendar.get(Calendar.YEAR),
        calendar.get(Calendar.MONTH),
        calendar.get(Calendar.DAY_OF_MONTH)
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Edit Task & Reminder",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Task Name") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = if (selectedDate != null) {
                    SimpleDateFormat("dd/MM/yyyy hh:mm a", Locale.getDefault()).format(Date(selectedDate!!))
                } else {
                    "No Date Selected"
                },
                fontSize = 16.sp
            )

            Button(
                onClick = { datePickerDialog.show() },
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)
            ) {
                Icon(Icons.Default.DateRange, contentDescription = "Pick Date")
                Text(" Set Date & Time")
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = { onSave(name, selectedDate) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Save & Set Alarm")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { onDelete() },
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Delete Task")
        }
    }
}