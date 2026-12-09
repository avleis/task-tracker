package org.example

interface TaskRepository {
    fun add(task: Task)
    fun findById(id: Int): Task?
    fun findAll(): List<Task>
    fun update(task: Task)
    fun delete(id: Int) : Boolean
}

class InMemoryTaskRepository : TaskRepository {
    private val tasks = mutableMapOf<Int, Task>()

    override fun add(task: Task) {
        tasks[task.id] = task
    }

    override fun findById(id: Int): Task? {
        return tasks[id]
    }

    override fun findAll(): List<Task> {
        return tasks.values.toList()
    }

    override fun update(task: Task) {
        tasks[task.id] = task
    }

    override fun delete(id: Int): Boolean {
        if (findById(id) != null) {
            tasks.remove(id)
            return true
        }

        return false
    }
}