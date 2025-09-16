package mfs.tech.todo.common

interface BaseContract {

    interface View

    interface Presenter<V: View> {
        var view: V?
    }
}