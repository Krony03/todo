package mfs.tech.todo.common.scope

import android.content.ComponentCallbacks
import androidx.fragment.app.Fragment
import org.koin.android.ext.android.getKoin
import org.koin.android.scope.AndroidScopeComponent
import org.koin.androidx.scope.getScopeOrNull
import org.koin.core.component.getScopeId
import org.koin.core.component.getScopeName
import org.koin.core.scope.Scope

fun Fragment.customFragmentScope() = lazy { createFragmentScope() }

private fun Fragment.createFragmentScope(): Scope {
    if (this !is AndroidScopeComponent) {
        error("Fragment should implement AndroidScopeComponent")
    }

    val scope = getKoin().getScopeOrNull(getScopeId()) ?: createScopeForCurrentLifecycle()
    val activityScope = requireActivity().getScopeOrNull()
    if (activityScope != null) {
        scope.linkTo(activityScope)
    } else {
        scope.logger.debug("Fragment '$this' can't be linked to parent activity scope")
    }
    return scope
}

private fun ComponentCallbacks.createScopeForCurrentLifecycle(): Scope {
    return getKoin().createScope(getScopeId(), getScopeName(), this)
}