package org.example

import java.time.LocalDate
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class TaskServiceTest {
    private val today = LocalDate.of(2026, 6, 15)
    private val repository = InMemoryTaskRepository()
    private val service = TaskService(repository)

    private fun add(
        id: Int,
        priority: Priority = Priority.LOW,
        status: Status = Status.TODO,
        dueDate: LocalDate? = null
    ) = service.create(Task(id, "Task $id", "desc", status, priority, today, dueDate))

    @Test
    fun `status and title can be changed`() {
        add(1)
        service.changeStatus(1, Status.DONE)
        service.rename(1, "New")
        assertEquals(Status.DONE, repository.findById(1)?.status)
        assertEquals("New", repository.findById(1)?.title)
    }

    @Test
    fun `delete removes only the given task`() {
        add(1)
        add(2)
        service.delete(1)
        assertEquals(listOf(2), repository.findAll().map { it.id })
    }

    @Test
    fun `unknown id throws TaskNotFoundException`() {
        assertFailsWith<TaskNotFoundException> { service.changeStatus(9, Status.DONE) }
        assertFailsWith<TaskNotFoundException> { service.rename(9, "x") }
        assertFailsWith<TaskNotFoundException> { service.delete(9) }
    }

    @Test
    fun `creating a task with an existing id does not overwrite it`() {
        add(1)
        runCatching { service.create(Task(1, "Other", "desc")) }
        assertTrue(repository.findAll().any { it.title == "Task 1" }, "the original task was lost")
    }

    @Test
    fun `task is overdue only after its due date and while not done`() {
        val yesterday = today.minusDays(1)
        assertTrue(Task(1, "t", "", dueDate = yesterday).isOverdue(today))
        assertFalse(Task(1, "t", "", dueDate = today).isOverdue(today))
        assertFalse(Task(1, "t", "").isOverdue(today))
        assertFalse(Task(1, "t", "", status = Status.DONE, dueDate = yesterday).isOverdue(today))
    }

    @Test
    fun `sorted puts overdue first, then priority, then nearest due date`() {
        add(1, Priority.HIGH)
        add(2, Priority.HIGH, dueDate = today.plusDays(5))
        add(3, Priority.HIGH, dueDate = today.plusDays(1))
        add(4, Priority.MEDIUM)
        add(5, Priority.LOW, dueDate = today.minusDays(1))
        assertEquals(listOf(5, 3, 2, 1, 4), service.sorted(today).map { it.id })
    }

    @Test
    fun `filters and summary`() {
        add(1, Priority.HIGH, Status.DONE)
        add(2, Priority.LOW, dueDate = today.minusDays(1))
        assertEquals(listOf(1), service.byStatus(Status.DONE).map { it.id })
        assertEquals(listOf(2), service.byPriority(Priority.LOW).map { it.id })
        assertEquals(listOf(2), service.overdue(today).map { it.id })
        assertEquals(mapOf(Status.TODO to 1, Status.IN_PROGRESS to 0, Status.DONE to 1), service.summary())
    }

    @Test
    fun `blank title is rejected`() {
        assertFailsWith<IllegalArgumentException> { Task(1, " ", "desc") }
    }
}
