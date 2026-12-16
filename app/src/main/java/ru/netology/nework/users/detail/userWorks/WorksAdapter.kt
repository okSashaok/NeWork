package ru.netology.nework.users.detail.userWorks

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import ru.netology.nework.R
import ru.netology.nework.posts.PostModel

class WorkDiffCallback : DiffUtil.ItemCallback<WorkModel>() {
    override fun areContentsTheSame(oldItem: WorkModel, newItem: WorkModel): Boolean {
        return oldItem == newItem
    }

    override fun areItemsTheSame(oldItem: WorkModel, newItem: WorkModel): Boolean {
        return oldItem.id == newItem.id
    }
}

class WorksAdapter(
    private val onWorkClick: (WorkModel) -> Unit,
    private val onEditClick: (WorkModel) -> Unit,
    private val onDeleteClick: (WorkModel) -> Unit
) : ListAdapter<WorkModel, WorkViewHolder>(WorkDiffCallback()) {
    override fun onBindViewHolder(holder: WorkViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WorkViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_work, parent, false)
        return WorkViewHolder(
            itemView = view,
            onWorkClick = onWorkClick,
            onEditClick = onEditClick,
            onDeleteClick = onDeleteClick
        )
    }
}