package org.example

import java.io.File
import java.time.LocalDate
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals

class FileTaskRepositoryTest {
    private val file = File("Tasks.txt")

    @BeforeTest
    fun cleanFile() {
        // Never delete the real Tasks.txt if an IDE runs the tests from the project root
        check(!File("settings.gradle.kts").exists()) { "Run these tests through Gradle" }
        file.delete()
    }

    private fun assertSurvivesReload(task: Task) {
        FileTaskRepository().add(task)
        assertEquals(listOf(task), FileTaskRepository().findAll())
    }

    @Test
    fun `task survives reload`() {
        val date = LocalDate.of(2026, 1, 2)
        assertSurvivesReload(Task(1, "Молоко", "desc", Status.IN_PROGRESS, Priority.HIGH, date, date.plusDays(1)))
    }

    @Test
    fun `task without due date survives reload`() = assertSurvivesReload(Task(1, "Title", "desc"))

    @Test
    fun `task with semicolon in text survives reload`() = assertSurvivesReload(Task(1, "buy; milk", "a;b"))

    @Test
    fun `update and delete are saved`() {
        val repository = FileTaskRepository()
        repository.add(Task(1, "One", "desc"))
        repository.add(Task(2, "Two", "desc"))
        repository.update(Task(1, "Renamed", "desc"))
        repository.delete(2)
        assertEquals(listOf("Renamed"), FileTaskRepository().findAll().map { it.title })
    }

    @Test
    fun `corrupted row does not break loading of others`() {
        file.writeText("garbage\n1;Title;desc;TODO;LOW;2026-01-01;")
        assertEquals(listOf(1), FileTaskRepository().findAll().map { it.id })
    }
}
