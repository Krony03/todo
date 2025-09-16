package mfs.tech.todo.common.viewbinding

import android.view.View
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.viewbinding.ViewBinding
import kotlin.properties.ReadOnlyProperty
import kotlin.reflect.KProperty

inline fun <reified T : ViewBinding> Fragment.viewBindingOrNull() =
    FragmentViewBindingOrNullDelegate(T::class.java, this)

class FragmentViewBindingOrNullDelegate<T : ViewBinding>(
    bindingClass: Class<T>,
    fragment: Fragment
) : ReadOnlyProperty<Fragment, T?> {

    private var binding: T? = null
    private val bindMethod = bindingClass.getMethod("bind", View::class.java)

    init {
        fragment.viewLifecycleOwnerLiveData.observe(fragment) { owner ->
            owner.lifecycle.addObserver(LifecycleEventObserver { _, event ->
                if (event == Lifecycle.Event.ON_DESTROY) {
                    binding = null
                }
            })
        }
    }

    @Suppress("UNCHECKED_CAST")
    override fun getValue(thisRef: Fragment, property: KProperty<*>): T? =
        binding ?: thisRef.view?.let { view ->
            (bindMethod.invoke(null, view) as T).also { binding = it }
        }
}