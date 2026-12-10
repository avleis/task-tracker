package org.example

import java.time.LocalDate

val menuOption = listOf(
    "Creat Task",
    "Change Status",
    "Rename",
    "Delete",
    "Sort options"
)

val sortMenuOption = listOf(
    ""
)

fun main() {
    val today = LocalDate.now()
    val mainMenu = ConsoleMenu("───── Task Manager ─────", menuOption)

    val inMemoryTaskRepository = FileTaskRepository()
    val taskService = TaskService(inMemoryTaskRepository)

    TODO("Доделать пункты меню и отдельное меню для сортировки")
}
