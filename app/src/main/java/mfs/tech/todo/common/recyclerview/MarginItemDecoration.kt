package mfs.tech.todo.common.recyclerview

import mfs.tech.todo.R
import android.graphics.Rect
import android.view.View
import androidx.recyclerview.widget.RecyclerView

private class MarginItemDecoration(private val margin: Int) : RecyclerView.ItemDecoration() {

    override fun getItemOffsets(
        outRect: Rect,
        view: View,
        parent: RecyclerView,
        state: RecyclerView.State
    ) {
        super.getItemOffsets(outRect, view, parent, state)

        val position = parent.getChildLayoutPosition(view)
        if (position == 0) {
            outRect.top = margin
        }

        outRect.left = margin
        outRect.right = margin
        outRect.bottom = margin
    }
}

fun RecyclerView.setupSmallMargin() {
    val marginSize = context.resources.getDimensionPixelSize(R.dimen.recycler_view_small_margin)
    val decoration = MarginItemDecoration(margin = marginSize)
    addItemDecoration(decoration)
}

fun RecyclerView.setupMediumMargin() {
    val marginSize = context.resources.getDimensionPixelSize(R.dimen.recycler_view_medium_margin)
    val decoration = MarginItemDecoration(margin = marginSize)
    addItemDecoration(decoration)
}
