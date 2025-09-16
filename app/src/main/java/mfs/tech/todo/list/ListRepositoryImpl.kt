package mfs.tech.todo.list

import mfs.tech.todo.data.Database
import mfs.tech.todo.data.Task

class ListRepositoryImpl(
    private val database: Database
) : ListRepository {

    override fun fetch(): List<Task> {
        return database.get()
    }
}