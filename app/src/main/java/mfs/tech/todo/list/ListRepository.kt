package mfs.tech.todo.list

import mfs.tech.todo.data.Task

interface ListRepository {
    fun fetch(): List<Task>
}