package com.example.todolist

import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.state.ToggleableState
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsOff
import androidx.compose.ui.test.assertIsOn
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import org.junit.Rule
import org.junit.Test

// Task 8 (3-5): UI tests for TodoList loaded from assets/todos.json
class TodoUiTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    private fun waitForTodosLoaded() {
        composeTestRule.waitUntil(timeoutMillis = 5_000) {
            composeTestRule.onAllNodesWithText("Купить молоко")
                .fetchSemanticsNodes().isNotEmpty()
        }
    }

    private fun waitForCheckboxState(tag: String, expected: ToggleableState) {
        composeTestRule.waitUntil(timeoutMillis = 5_000) {
            val node = composeTestRule.onNodeWithTag(tag).fetchSemanticsNode()
            node.config[SemanticsProperties.ToggleableState] == expected
        }
    }

    // 3) All 3 tasks from JSON are displayed
    @Test
    fun todoList_displaysAll3TodosFromJson() {
        waitForTodosLoaded()

        composeTestRule.onNodeWithText("Купить молоко").assertIsDisplayed()
        composeTestRule.onNodeWithText("Позвонить маме").assertIsDisplayed()
        composeTestRule.onNodeWithText("Сделать ДЗ по Android").assertIsDisplayed()
    }

    // 4) Checkbox toggles task status
    @Test
    fun todoList_checkboxTogglesStatus() {
        waitForTodosLoaded()

        val firstCheckbox = composeTestRule.onNodeWithTag("todo_checkbox_1")
        firstCheckbox.assertIsOff()

        firstCheckbox.performClick()
        waitForCheckboxState("todo_checkbox_1", ToggleableState.On)
        firstCheckbox.assertIsOn()

        firstCheckbox.performClick()
        waitForCheckboxState("todo_checkbox_1", ToggleableState.Off)
        firstCheckbox.assertIsOff()
    }

    // 5) Navigation List -> Detail -> List
    @Test
    fun todoNavigation_listToDetailAndBackToList() {
        waitForTodosLoaded()

        composeTestRule.onNodeWithText("Купить молоко").performClick()
        composeTestRule.waitUntil(timeoutMillis = 5_000) {
            composeTestRule.onAllNodesWithText("Не выполнено")
                .fetchSemanticsNodes().isNotEmpty()
        }

        composeTestRule.onNodeWithText("Купить молоко").assertIsDisplayed()
        composeTestRule.onNodeWithText("2 литра, обезжиренное").assertIsDisplayed()
        composeTestRule.onNodeWithText("Не выполнено").assertIsDisplayed()

        composeTestRule.onNodeWithContentDescription("Назад").performClick()
        composeTestRule.waitUntil(timeoutMillis = 5_000) {
            composeTestRule.onAllNodesWithText("Позвонить маме")
                .fetchSemanticsNodes().isNotEmpty()
        }

        composeTestRule.onNodeWithText("Позвонить маме").assertIsDisplayed()
        composeTestRule.onNodeWithText("Сделать ДЗ по Android").assertIsDisplayed()
    }
}
