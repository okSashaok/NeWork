package ru.netology.nework.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import ru.netology.nework.R
import ru.netology.nework.item.EventModel
import ru.netology.nework.view.EventViewHolder

class EventDiffCallback : DiffUtil.ItemCallback<EventModel>() {
    override fun areContentsTheSame(oldItem: EventModel, newItem: EventModel): Boolean {
        return oldItem == newItem
    }

    override fun areItemsTheSame(oldItem: EventModel, newItem: EventModel): Boolean {
        return oldItem.id == newItem.id
    }
}

class EventsAdapter(
    private val onEventClick: (EventModel) -> Unit,
    private val onLikeClick: (EventModel) -> Unit,
    private val onEditClick: (EventModel) -> Unit,
    private val onDeleteClick: (EventModel) -> Unit
) : ListAdapter<EventModel, EventViewHolder>(EventDiffCallback()) {
    override fun onBindViewHolder(holder: EventViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EventViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_event, parent, false)
        return EventViewHolder(
            itemView = view,
            onEventClick = onEventClick,
            onLikeClick = onLikeClick,
            onEditClick = onEditClick,
            onDeleteClick = onDeleteClick
        )
    }
}