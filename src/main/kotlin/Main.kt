package org.example

import java.time.LocalDate

val mainMenuOption = listOf(
    "Creat Task",
    "Change Status",
    "Rename",
    "Delete",
    "Sort options"
)

val sortMenuOption = listOf(
    "Sorted",
    "By status",
    "By priority",
    "Overdue",
    "Summery"
)

val inMemoryTaskRepository = FileTaskRepository()
val taskService = TaskService(inMemoryTaskRepository)

fun main() {
    val today = LocalDate.now()
    val mainMenu = ConsoleMenu("───── Task Manager ─────", mainMenuOption)

    while (true) {
        val input = mainMenu.choose()
        if (input == mainMenu.exitOption) {
            println("Goodbye!")
            return
        }

        try {
            when (input) {
                "Creat Task" -> {
                    println("1")

                }

                "Change Status" -> {
                    println("2")
                }

                "Rename" -> {
                    println("3")
                }

                "Delete" -> {
                    println("4")
                }

                "Sort options" -> {
                    sortedMenu()
                }
            }
        } catch (e: Exception) {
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
                "Sorted" -> {
                    println("1")
                }

                "By status" -> {
                    println("2")
                }

                "By priority" -> {
                    println("3")
                }

                "Overdue" -> {
                    println("4")
                }

                "Summery" -> {
                    println("5")
                }
            }
        } catch (e: Exception) {
            println(e.message)
        }

        sortMenu.pause()
    }
}
