package org.example

class TaskService(private val repository: TaskRepository) {
    fun create(task: Task) {
        repository.add(task)
        repository.update(task)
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
        repository.delete(id)
    }

    fun sortedWith(task: Task): List<Task> {

    }
}

class TaskNotFoundException(id: Int) : Exception("Task with $id not found")