package org.example

class TaskNotFoundException(id: Int) : Exception("Task with ID: $id not found")
class TaskAlreadyExistsException(id: Int) : Exception("Task with ID: $id already exists")