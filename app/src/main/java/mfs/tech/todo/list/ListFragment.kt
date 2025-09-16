package mfs.tech.todo.list

import android.view.View
import mfs.tech.todo.R
import mfs.tech.todo.common.BaseFragment
import mfs.tech.todo.common.recyclerview.setupMediumMargin
import mfs.tech.todo.common.viewbinding.viewBindingOrNull
import mfs.tech.todo.data.Task
import mfs.tech.todo.databinding.ListFragmentBinding
import org.koin.core.parameter.parametersOf

class ListFragment : BaseFragment(), ListContract.View {

    override val layoutResource: Int = R.layout.list_fragment
    private val binding: ListFragmentBinding? by viewBindingOrNull()

    override val toolbarTitle: String by lazy {
        context?.getString(R.string.list_title).orEmpty()
    }

    private val presenter: ListContract.Presenter by lazy {
        scope.get { parametersOf(this) }
    }

    override fun settings(view: View) {
        binding?.fabAdd?.setOnClickListener { presenter.onAddClick() }
    }

    override fun initComponents(view: View) {
        presenter.init()
    }

    override fun bind(tasks: List<Task>) {
        binding?.rvList?.apply {
            setupMediumMargin()
            adapter = ListAdapter().apply {
                setItems(tasks)
            }
        }
    }

    override fun openInput() {
        TODO("Add navigation to input screen")
    }

    companion object {
        fun newInstance() = ListFragment()
    }
}