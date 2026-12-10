package org.example

import java.time.LocalDate
import java.time.format.DateTimeParseException
import kotlin.system.exitProcess

fun readText(prompt: String): String {
    while (true) {
        print(prompt)
        val text = readLineOrExit().trim()
        if (text.isNotEmpty()) return text
        println("Value must not be empty.")
    }
}

fun readInteger(prompt: String): Int =
    readText(prompt).replace(',', '.').toIntOrNull()
        ?: throw IllegalArgumentException("Value must be an integer.")

fun readStatus(prompt: String): Status {
    while (true) {
            val input = readText(prompt)
        try {
            return Status.valueOf(input)
        } catch (e: IllegalArgumentException) {
            println("Status must be one of: ${Status.entries.joinToString()}.")
        }
    }
}

fun readPriority(prompt: String): Priority {
    while (true) {
        val input = readText(prompt)
        try {
            return Priority.valueOf(input)
        } catch (e: IllegalArgumentException) {
            println("Priority must be one of: ${Priority.entries.joinToString()}.")
        }
    }
}

fun readLocalDate(prompt: String): LocalDate? {
    while (true) {
        val input = readText(prompt)

        if (input.isEmpty() || input == "no") return null

        try {
            return LocalDate.parse(input)
        } catch (e: DateTimeParseException) {
            println("Date must be valid and in the format YYYY-MM-DD, or \"no\".")
        }
    }
}

fun readLineOrExit(): String =
    readlnOrNull() ?: run {
        println("\nInput closed. Goodbye!")
        exitProcess(0)
    }