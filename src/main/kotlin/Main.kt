package org.example

import java.time.LocalDate

fun main() {
    val task1 = Task(
        id = 1,
        title = "Finish Kotlin assignment 1",
        description = "Implement task filtering and sorting",
        status = Status.TODO,
        priority = Priority.HIGH,
        createdAt = LocalDate.now(),
        dueDate = LocalDate.now().plusDays(3)
    )

    val task2 = Task(
        id = 2,
        title = "Finish Kotlin assignment 2",
        description = "Implement task filtering and sorting",
        status = Status.TODO,
        priority = Priority.HIGH,
        createdAt = LocalDate.now(),
        dueDate = LocalDate.now().plusDays(3)
    )

    val task3 = Task(
        id = 3,
        title = "Finish Kotlin assignment 3",
        description = "Implement task filtering and sorting",
        status = Status.TODO,
        priority = Priority.HIGH,
        createdAt = LocalDate.now(),
        dueDate = LocalDate.now().plusDays(3)
    )

    val inMemoryTaskRepository = InMemoryTaskRepository()
    val taskService = TaskService(inMemoryTaskRepository)

    taskService.create(task1)
    taskService.create(task2)
    taskService.create(task3)

    println(inMemoryTaskRepository.findAll())

    taskService.delete(3)

    println(inMemoryTaskRepository.findAll())

    taskService.rename(1, "New Name for Task")

    try {
        taskService.rename(5, "Error task")
    } catch (e: TaskNotFoundException) {
        println(e.message)
    }

    println(inMemoryTaskRepository.findAll())

    taskService.changeStatus(2, Status.IN_PROGRESS)
}

