package mfs.tech.todo.common

import mfs.tech.todo.R
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.google.android.material.appbar.MaterialToolbar
import mfs.tech.todo.common.scope.customFragmentScope
import org.koin.android.scope.AndroidScopeComponent
import org.koin.core.scope.Scope

abstract class BaseFragment : Fragment(), AndroidScopeComponent {

    override val scope: Scope by customFragmentScope()

    val baseActivity: BaseActivity?
        get() = activity as? BaseActivity

    protected open val toolbarTitle: String
        get() = context?.getString(R.string.app_name).orEmpty()

    protected abstract val layoutResource: Int

    protected open fun settings(view: View) = Unit

    protected open fun initComponents(view: View) = Unit

    protected open fun updateTopBar(topbar: MaterialToolbar) {
        topbar.title = toolbarTitle
        topbar.navigationIcon = null
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(layoutResource, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        checkNotNull(scope)
        settings(view)
        initComponents(view)
        baseActivity?.topBar?.let { updateTopBar(it) }
    }
}