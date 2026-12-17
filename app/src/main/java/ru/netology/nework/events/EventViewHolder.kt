package ru.netology.nework.events

import android.content.Intent
import android.net.Uri
import android.view.View
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.PopupMenu
import android.widget.TextView
import androidx.core.net.toUri
import androidx.core.view.isVisible
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton
import com.google.android.material.chip.Chip
import ru.netology.nework.R
import ru.netology.nework.general.EventType

class EventViewHolder(
    itemView: View,
    private val onEventClick: (EventModel) -> Unit,
    private val onLikeClick: (EventModel) -> Unit,
    private val onEditClick: (EventModel) -> Unit,
    private val onDeleteClick: (EventModel) -> Unit
) : RecyclerView.ViewHolder(itemView) {
    private val avatar = itemView.findViewById<ImageView>(R.id.avatarEVENT)
    private val authorName = itemView.findViewById<TextView>(R.id.authorNameEVENT)
    private val publicationTime = itemView.findViewById<TextView>(R.id.publicationTimeEVENT)
    private val eventTime = itemView.findViewById<TextView>(R.id.eventTimeEVENT)
    private val eventMenu = itemView.findViewById<ImageButton>(R.id.eventMenu)
    private val eventType = itemView.findViewById<Chip>(R.id.eventTypeEVENT)
    private val content = itemView.findViewById<TextView>(R.id.contentEVENT)
    private val link = itemView.findViewById<TextView>(R.id.linkEVENT)
    private val attachment = itemView.findViewById<ImageView>(R.id.attachmentEVENT)
    private val like = itemView.findViewById<MaterialButton>(R.id.likeEVENT)
    fun bind(event: EventModel) {
        itemView.setOnClickListener {
            onEventClick(event)
        }
        authorName.text = event.authorName
        publicationTime.text = event.publicationTime
        eventTime.text = event.eventTime
        eventType.text = when(event.eventType){
            EventType.OFFLINE -> itemView.resources.getString(R.string.offline)
            EventType.ONLINE -> itemView.resources.getString(R.string.online)
        }
        content.text = event.content
        avatar.setImageURI(event.authorAvatar.toUri())
        link.text = event.link
        link.isVisible = !event.link.isNullOrBlank()
        link.setOnClickListener {
            if (link.text != null) {
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(event.link))
                itemView.context.startActivity(intent)
            }
        }
        attachment.setImageURI(event.attachmentURL?.toUri())
        attachment.isVisible = !event.attachmentURL.isNullOrBlank()
        eventMenu.isVisible = event.isOwnedByMy
        eventMenu.setOnClickListener { anchor ->
            PopupMenu(anchor.context, anchor).apply {
                inflate(R.menu.post_item_menu)
                setOnMenuItemClickListener { item ->
                    when (item.itemId) {
                        R.id.action_edit_post -> {
                            onEditClick(event)
                            true
                        }

                        R.id.action_delete_post -> {
                            onDeleteClick(event)
                            true
                        }

                        else -> false
                    }
                }
                show()
            }
        }
        like.text = event.likes.toString()
        like.setIconResource(
            if (event.isLikedByMy) {
                android.R.drawable.btn_star_big_on
            } else {
                android.R.drawable.btn_star_big_off
            }
        )
        like.setOnClickListener {
            onLikeClick(event)
        }
    }
}