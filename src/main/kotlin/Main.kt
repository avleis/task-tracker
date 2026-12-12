package org.example

import java.time.LocalDate
import java.time.format.DateTimeParseException

val mainMenuOption = listOf(
    "Create task",
    "Show tasks",
    "Change Status",
    "Rename",
    "Delete",
    "Filters"
)

val sortMenuOption = listOf(
    "Show",
    "By status",
    "By priority",
    "Overdue",
    "Summary"
)

val inMemoryTaskRepository = FileTaskRepository()
val taskService = TaskService(inMemoryTaskRepository)

fun main() {
    val mainMenu = ConsoleMenu("───── Task Manager ─────", mainMenuOption)

    while (true) {
        val input = mainMenu.choose()
        if (input == mainMenu.exitOption) {
            println("Goodbye!")
            return
        }

        try {
            when (input) {
                "Create task" -> {
                    val newTask = taskService.create(
                        Task(
                            id = 0,
                            title = readText("Write title for the task: "),
                            description = readText("Write description for the task: "),
                            // status = readStatus("Write status: "),
                            priority = readPriority("Write priority for the task: "),
                            // createdAt = readLocalDate("Write date: "),
                            dueDate = readLocalDate("Write date or no: ")
                        )
                    )

                    println("Done! Created task with ID: ${newTask.id}")
                }

                "Show tasks" -> {
                    val sorted = taskService.sorted((LocalDate.now()))
                    sorted.forEachIndexed { index, item ->
                        println("${index + 1}. ${item.title}\n" +
                                "ID: ${item.id}. Description: ${item.description}.\n" +
                                "Priority: ${item.priority} Status: ${item.status}.\n" +
                                "Created at: ${item.createdAt}  Due: ${item.dueDate?.toString() ?: "Indefinite"}\n")
                    }
                }

                "Change Status" -> {
                    val id: Int = readInteger("Write integer for id: ")
                    val status = readStatus("Write status for the task with $id: ")
                    taskService.changeStatus(id, status)
                }

                "Rename" -> {
                    val id: Int = readInteger("Write integer for id: ")
                    val title = readText("Write new title for the task with $id: ")
                    taskService.rename(id, title)
                }

                "Delete" -> {
                    val id: Int = readInteger("Write integer for id: ")
                    taskService.delete(id)
                    println("Successful deletion of the task with ID: $id")
                }

                "Filters" -> {
                    sortedMenu()
                }
            }
        } catch (e: TaskNotFoundException) {
            println(e.message)
        } catch (e: TaskAlreadyExistsException) {
            println(e.message)
        } catch (e: NumberFormatException) {
            println(e.message)
        } catch (e: IllegalArgumentException) {
            println(e.message)
        } catch (e: DateTimeParseException) {
            println(e.message)
        }

        mainMenu.pause()
    }
}

fun sortedMenu() {
    val sortMenu = ConsoleMenu("───── Sort Options ─────", sortMenuOption, "Back")

    while (true)
    {
        val input = sortMenu.choose()
        if (input == sortMenu.exitOption) {
            return
        }

        try {
            when (input) {
                "Show" -> {
                    val tasks = taskService.sorted((LocalDate.now()))
                    tasks.forEachIndexed { index, item ->
                        println("${index + 1}. ${item.title}\n" +
                                "ID: ${item.id}. Description: ${item.description}.\n" +
                                "Priority: ${item.priority} Status: ${item.status}.\n" +
                                "Created at: ${item.createdAt}  Due: ${item.dueDate?.toString() ?: "Indefinite"}\n")
                    }
                }

                "By status" -> {
                    val tasks = taskService.byStatus(readStatus("Sorting status: "))
                    tasks.forEachIndexed { index, item ->
                        println("${index + 1}. ${item.title} - ${item.status}. Due: ${item.dueDate?.toString() ?: "Indefinite"}")
                    }
                }

                "By priority" -> {
                    val tasks = taskService.byPriority(readPriority("Sorting priority: "))
                    tasks.forEachIndexed { index, item ->
                        println("${index + 1}. ${item.title} - ${item.priority}. Due: ${item.dueDate?.toString() ?: "Indefinite"}")
                    }
                }

                "Overdue" -> {
                    val tasks = taskService.overdue(LocalDate.now())
                    tasks.forEachIndexed { index, item ->
                        println("${index + 1}. ${item.title}. Created at: ${item.createdAt}, Due: ${item.dueDate?.toString() ?: "Indefinite"}")
                    }
                }

                "Summary" -> {
                    val tasks = taskService.summary()
                    tasks.entries.forEachIndexed { index, entry ->
                        println("${index + 1}. ${entry.key} - ${entry.value}")
                    }
                }
            }
        }  catch (e: TaskNotFoundException) {
            println(e.message)
        } catch (e: NumberFormatException) {
            println(e.message)
        } catch (e: IllegalArgumentException) {
            println(e.message)
        } catch (e: DateTimeParseException) {
            println(e.message)
        }

        sortMenu.pause()
    }
}
