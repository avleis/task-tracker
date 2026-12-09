package org.example

import java.io.File
import kotlin.reflect.full.memberProperties
import kotlin.reflect.full.primaryConstructor

import java.time.LocalDate

interface TaskRepository {
    fun add(task: Task)
    fun findById(id: Int): Task?
    fun findAll(): List<Task>
    fun update(task: Task)
    fun delete(id: Int) : Boolean
}

class InMemoryTaskRepository : TaskRepository {
    private val tasks = mutableMapOf<Int, Task>()

    override fun add(task: Task) { tasks[task.id] = task }

    override fun findById(id: Int): Task? = tasks[id]

    override fun findAll(): List<Task> = tasks.values.toList()

    override fun update(task: Task) { tasks[task.id] = task }

    override fun delete(id: Int): Boolean {
        if (findById(id) != null) {
            tasks.remove(id)
            return true
        }

        return false
    }
}

class FileTaskRepository () : TaskRepository {
    private val filePath: String = "Tasks.txt"
    private val delimiter: String = ";"
    private val tasks = mutableMapOf<Int, Task>()
    private val file = File(filePath)

    private fun parseTask(line: String): Task? {
        return try {
            val parts = line.split(delimiter)
            Task(
                id = parts[0].toInt(),
                title = parts[1],
                description = parts[2],
                status = Status.valueOf(parts[3]),
                priority = Priority.valueOf(parts[4]),
                createdAt = LocalDate.parse(parts[5]),
                dueDate = parts[6].takeIf { it.isNotBlank() }?.let { LocalDate.parse(it) }
            )
        } catch (e: Exception) {
            println("Warning: A corrupted row was skipped -> '$line'")
            null
        }
    }

    private fun loadFromFile() {
        if (!file.exists()) return

        file.forEachLine { line ->
            if (line.isBlank()) return@forEachLine

            val task = parseTask(line)
            if (task != null) {
                tasks[task.id] = task
            }
        }
    }

    private val taskProperties by lazy {
        val params = Task::class.primaryConstructor?.parameters.orEmpty()
        val propsByName = Task::class.memberProperties.associateBy { it.name }
        params.mapNotNull { propsByName[it.name] }
    }

    private fun saveToFile() {
        val content = tasks.values.joinToString("\n") { task ->
            taskProperties.joinToString(delimiter) { prop ->
                prop.getter.call(task)?.toString() ?: ""
            }
        }
        file.writeText(content)
    }

    init {
        loadFromFile()
    }

    override fun add(task: Task) { tasks[task.id] = task; saveToFile() }

    override fun findById(id: Int): Task? = tasks[id]

    override fun findAll(): List<Task> = tasks.values.toList()

    override fun update(task: Task) {
        if (tasks.containsKey(task.id)) {
            tasks[task.id] = task
            saveToFile()
        }
    }

    override fun delete(id: Int): Boolean {
        if (tasks.remove(id) != null) {
            saveToFile()
            return true
        }
        return false
    }
}