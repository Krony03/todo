package mfs.tech.todo.data

import java.util.UUID

interface Database {

    fun get(): List<Task>
    fun add(name: String)
    fun update(id: UUID, name: String)
    fun delete(id: UUID)
}

class PseudoDatabase : Database {

    private val tasks = mutableListOf(
        Task(name = "Task 1"),
        Task(name = "Task 2"),
        Task(name = "Task 3")
    )

    override fun get(): List<Task> {
        return tasks
    }

    override fun add(name: String) {
        tasks.add(Task(name = name))
    }

    override fun update(id: UUID, name: String) {
        val index = tasks.indexOfFirst { it.id == id }
        if (index != -1) {
            tasks[index] = tasks[index].copy(name = name)
        }
    }

    override fun delete(id: UUID) {
        val index = tasks.indexOfFirst { it.id == id }
        if (index != -1) {
            tasks.removeAt(index)
        }
    }
}