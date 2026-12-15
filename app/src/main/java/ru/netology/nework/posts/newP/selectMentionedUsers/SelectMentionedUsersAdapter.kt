package ru.netology.nework.posts.newP.selectMentionedUsers

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import ru.netology.nework.R

class SelectMentionedUserDiffCallback : DiffUtil.ItemCallback<SelectMentionedUserModel>() {
    override fun areContentsTheSame(oldItem: SelectMentionedUserModel, newItem: SelectMentionedUserModel): Boolean {
        return oldItem == newItem
    }

    override fun areItemsTheSame(oldItem: SelectMentionedUserModel, newItem: SelectMentionedUserModel): Boolean {
        return oldItem.id == newItem.id
    }
}

class SelectMentionedUsersAdapter(
    private val onSelectUserClick: (SelectMentionedUserModel) -> Unit
) : ListAdapter<SelectMentionedUserModel, SelectMentionedUserViewHolder>(SelectMentionedUserDiffCallback()) {
    override fun onBindViewHolder(holder: SelectMentionedUserViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SelectMentionedUserViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_selectable_user, parent, false)
        return SelectMentionedUserViewHolder(
            itemView = view,
            onSelectUserClick = onSelectUserClick
        )
    }
}