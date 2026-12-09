package org.example

import java.time.LocalDate

enum class Priority { LOW, MEDIUM, HIGH }
enum class Status { TODO, IN_PROGRESS, DONE }

data class Task(
    val id: Int,
    var title: String,
    var description: String,
    var status: Status = Status.TODO,
    val priority: Priority,
    val createdAt: LocalDate,
    var dueDate: LocalDate? = null)  {

    init {
        require(title.isNotBlank())
    }

    fun isOverdue(today: LocalDate): Boolean =
        dueDate?.isBefore(today) == true && status != Status.DONE

    override fun toString(): String { return title }
}