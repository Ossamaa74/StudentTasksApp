package com.example.studenttasks

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import org.junit.Rule
import org.junit.Test

class TaskUITest {

    // This rule launches the MainActivity before the test starts
    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun addTask_displaysInList() {
        // 1. Find the text field that has the label "Enter task" and type "Study for Exam"
        composeTestRule.onNodeWithText("Enter task")
            .performTextInput("Study for Exam")

        // 2. Find the button with text "Add" and click it
        composeTestRule.onNodeWithText("Add")
            .performClick()

        // 3. Check if a text "Study for Exam" is now displayed on the screen
        composeTestRule.onNodeWithText("Study for Exam")
            .assertIsDisplayed()
    }
}