package mfs.tech.todo.list

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import mfs.tech.todo.data.Task
import mfs.tech.todo.databinding.ListItemViewBinding

class ListAdapter : RecyclerView.Adapter<ListAdapter.ItemViewHolder>() {

    private val items = mutableListOf<Task>()

    fun setItems(tasks: List<Task>) {
        items.clear()
        items.addAll(tasks)
        notifyItemRangeInserted(0, tasks.size)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ItemViewHolder {
        val binding = ListItemViewBinding.inflate(LayoutInflater.from(parent.context))
        return ItemViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ItemViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size

    inner class ItemViewHolder(
        private val binding: ListItemViewBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(task: Task) = with(binding) {
            tvName.text = task.name
        }
    }
}
