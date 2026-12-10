package org.example

import java.time.LocalDate

class TaskService(private val repository: TaskRepository) {
    fun create(task: Task) {
        if (repository.findById(task.id) == null) {
            repository.add(task)
            repository.update(task)
        }
        throw TaskAlreadyExistsException(task.id)
    }

    fun changeStatus(id: Int, newStatus: Status) {
        val existing = repository.findById(id) ?: throw TaskNotFoundException(id)
        existing.status = newStatus
        repository.update(existing)
    }

    fun rename(id: Int, title: String) {
        val existing = repository.findById(id) ?: throw TaskNotFoundException(id)
        existing.title = title
        repository.update(existing)
    }

    fun delete(id: Int) {
        if (!repository.delete(id)) {
            throw TaskNotFoundException(id)
        }
    }

    fun byStatus(status: Status): List<Task> = repository.findAll().filter { it.status == status }

    fun byPriority(priority: Priority): List<Task> = repository.findAll().filter { it.priority == priority }

    fun sorted(today: LocalDate): List<Task> =
        repository.findAll().sortedWith(
            compareByDescending<Task> { it.isOverdue(today) }
                .thenByDescending { it.priority }
                .thenBy(nullsLast()) { it.dueDate }
        )

    fun overdue(today: LocalDate): List<Task> = repository.findAll().filter { it.isOverdue(today) }

    fun summary(): Map<Status, Int> {
        val counts = repository.findAll().groupingBy { it.status }.eachCount()
        return Status.entries.associateWith { counts[it] ?: 0 }
    }
}