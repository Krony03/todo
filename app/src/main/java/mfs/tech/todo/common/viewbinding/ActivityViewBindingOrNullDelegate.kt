package mfs.tech.todo.common.viewbinding

import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.LifecycleOwner
import androidx.viewbinding.ViewBinding
import kotlin.properties.ReadOnlyProperty
import kotlin.reflect.KProperty

inline fun <reified T : ViewBinding> AppCompatActivity.viewBinding() = ActivityViewBindingDelegate(
    T::class.java,
    this
)

class ActivityViewBindingDelegate<T : ViewBinding>(
    bindingClass: Class<T>,
    activity: AppCompatActivity
) : ReadOnlyProperty<AppCompatActivity, T> {

    private var binding: T? = null
    private val bindMethod = bindingClass.getMethod("bind", View::class.java)

    init {
        activity.lifecycle.addObserver(LifecycleEventObserver { _: LifecycleOwner, event: Lifecycle.Event ->
            if (event == Lifecycle.Event.ON_DESTROY) {
                binding = null
            }
        })
    }

    @Suppress("UNCHECKED_CAST")
    override fun getValue(thisRef: AppCompatActivity, property: KProperty<*>): T =
        binding ?: thisRef.rootView()?.let { view ->
            (bindMethod.invoke(null, view) as T).also { binding = it }
        }
        ?: error("Cannot access view bindings when view is null (before onCreateView() or after onDestroyView()).")

    private fun AppCompatActivity.rootView() = findViewById<ViewGroup>(android.R.id.content).getChildAt(0)

}
