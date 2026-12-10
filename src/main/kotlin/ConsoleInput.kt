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
        ?: throw IllegalArgumentException("Integer must be a number")

fun readStatus(prompt: String): Status {
    while (true) {
            val input = readText(prompt)
        try {
            return Status.valueOf(input)
        } catch (e: IllegalArgumentException) {
            println("Status must be a valid status.")
        }
    }
}

fun readPriority(prompt: String): Priority {
    while (true) {
        val input = readText(prompt)
        try {
            return Priority.valueOf(input)
        } catch (e: IllegalArgumentException) {
            println("Status must be a valid status.")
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
            println("Date must be a valid locale or you write with wrong format.")
        }
    }
}

fun readLineOrExit(): String =
    readlnOrNull() ?: run {
        println("\nInput closed. Goodbye!")
        exitProcess(0)
    }