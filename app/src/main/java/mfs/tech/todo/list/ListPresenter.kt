package mfs.tech.todo.list

class ListPresenter(
    override var view: ListContract.View?,
    private val repository: ListRepository
) : ListContract.Presenter {

    override fun init() {
        val tasks = repository.fetch()
        view?.bind(tasks)
    }

    override fun onAddClick() {
        view?.openInput()
    }
}