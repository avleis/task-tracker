package org.example

import java.math.BigDecimal
import kotlin.system.exitProcess

fun readText(prompt: String): String {
    while (true) {
        print(prompt)
        val text = readLineOrExit().trim()
        if (text.isNotEmpty()) return text
        println("Value must not be empty.")
    }
}

fun readAmount(): BigDecimal =
    readText("Amount: ").replace(',', '.').toBigDecimalOrNull()
        ?: throw IllegalArgumentException("Amount must be a number")

fun readLineOrExit(): String =
    readlnOrNull() ?: run {
        println("\nInput closed. Goodbye!")
        exitProcess(0)
    }