package org.example

import java.time.LocalDate

fun main() {
    val task = Task(
        id = 1,
        title = "Finish Kotlin assignment",
        description = "Implement task filtering and sorting",
        status = Status.TODO,
        priority = Priority.HIGH,
        createdAt = LocalDate.now(),
        dueDate = LocalDate.now().plusDays(3) // Due 3 days from today
    )

    // Updating a nullable dueDate
    task.dueDate = LocalDate.of(2026, 12, 15)
}

