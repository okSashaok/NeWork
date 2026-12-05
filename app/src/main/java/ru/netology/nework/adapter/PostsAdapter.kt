package ru.netology.nework.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import ru.netology.nework.R
import ru.netology.nework.item.PostModel
import ru.netology.nework.view.PostViewHolder

class PostDiffCallback : DiffUtil.ItemCallback<PostModel>() {
    override fun areContentsTheSame(oldItem: PostModel, newItem: PostModel): Boolean {
        return oldItem == newItem
    }

    override fun areItemsTheSame(oldItem: PostModel, newItem: PostModel): Boolean {
        return oldItem.id == newItem.id
    }
}

class PostsAdapter(
    private val onPostClick: (PostModel) -> Unit,
    private val onLikeClick: (PostModel) -> Unit,
    private val onEditClick: (PostModel) -> Unit,
    private val onDeleteClick: (PostModel) -> Unit
) : ListAdapter<PostModel, PostViewHolder>(PostDiffCallback()) {
    override fun onBindViewHolder(holder: PostViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_post, parent, false)
        return PostViewHolder(
            itemView = view,
            onPostClick = onPostClick,
            onLikeClick = onLikeClick,
            onEditClick = onEditClick,
            onDeleteClick = onDeleteClick
        )
    }
}