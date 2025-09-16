package mfs.tech.todo.list

import org.koin.dsl.module

val ListModule = module {
    scope<ListFragment> {
        scoped<ListRepository> {
            ListRepositoryImpl(get())
        }

        scoped<ListContract.Presenter> { (view: ListContract.View) ->
            ListPresenter(
                view = view,
                repository = get()
            )
        }
    }
}