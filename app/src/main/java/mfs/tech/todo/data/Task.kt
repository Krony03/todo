package mfs.tech.todo.data

import java.util.UUID

data class Task(
    val id: UUID = UUID.randomUUID(),
    val name: String
)
