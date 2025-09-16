package mfs.tech.todo.list

import mfs.tech.todo.common.BaseContract
import mfs.tech.todo.data.Task

interface ListContract {

    interface View : BaseContract.View {
        fun bind(tasks: List<Task>)
        fun openInput()
    }

    interface Presenter: BaseContract.Presenter<View> {
        fun init()
        fun onAddClick()
    }
}