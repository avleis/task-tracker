package org.example

import java.time.LocalDate

fun main() {
    val today = LocalDate.now()

    val inMemoryTaskRepository = FileTaskRepository()
    val taskService = TaskService(inMemoryTaskRepository)

    val task = Task(4, "NEW TASK", "HELP ME PLS")
    taskService.create(task)
}
