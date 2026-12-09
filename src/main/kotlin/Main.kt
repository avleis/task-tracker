package org.example

import org.jetbrains.annotations.TestOnly
import java.time.LocalDate

fun main() {
    val today = LocalDate.now()

    val tasks = listOf(
        Task(1, "Купить молоко", "", Status.TODO, Priority.LOW, today, LocalDate.of(2026, 12, 5)),
        Task(2, "Сдать лабу", "", Status.IN_PROGRESS, Priority.HIGH, today, LocalDate.of(2026, 12, 12)),
        Task(3, "Прочитать главу", "", Status.TODO, Priority.MEDIUM, today, null),
        Task(4, "Починить баг", "", Status.TODO, Priority.HIGH, today, LocalDate.of(2026, 12, 8)),
        Task(5, "Написать README", "", Status.DONE, Priority.MEDIUM, today, LocalDate.of(2026, 12, 1)),
        Task(6, "Записаться в зал", "", Status.TODO, Priority.LOW, today, null),
    )

    val inMemoryTaskRepository = InMemoryTaskRepository()
    val taskService = TaskService(inMemoryTaskRepository)

    tasks.forEach { taskService.create(it) }

    println(taskService.overdue(LocalDate.of(2026, 12, 10)))

    println(inMemoryTaskRepository.findAll())
}
