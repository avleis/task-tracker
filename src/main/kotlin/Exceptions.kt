package org.example

class TaskNotFoundException(id: Int) : Exception("Task with ID: $id not found")