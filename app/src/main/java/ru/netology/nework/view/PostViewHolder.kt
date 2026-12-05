package ru.netology.nework.view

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
import ru.netology.nework.R
import ru.netology.nework.item.PostModel

class PostViewHolder(
    itemView: View,
    private val onPostClick: (PostModel) -> Unit,
    private val onLikeClick: (PostModel) -> Unit,
    private val onEditClick: (PostModel) -> Unit,
    private val onDeleteClick: (PostModel) -> Unit
) : RecyclerView.ViewHolder(itemView) {
    private val avatar = itemView.findViewById<ImageView>(R.id.avatarPOST)
    private val authorName = itemView.findViewById<TextView>(R.id.authorNamePOST)
    private val publicationTime = itemView.findViewById<TextView>(R.id.publicationTimePOST)
    private val postMenu = itemView.findViewById<ImageButton>(R.id.postMenu)
    private val content = itemView.findViewById<TextView>(R.id.contentPOST)
    private val link = itemView.findViewById<TextView>(R.id.linkPOST)
    private val attachment = itemView.findViewById<ImageView>(R.id.attachmentPOST)
    private val like = itemView.findViewById<MaterialButton>(R.id.likePOST)
    fun bind(post: PostModel) {
        itemView.setOnClickListener {
            onPostClick(post)
        }
        authorName.text = post.authorName
        publicationTime.text = post.publicationTime
        content.text = post.content
        avatar.setImageURI(post.authorAvatar.toUri())
        link.text = post.link
        link.isVisible = !post.link.isNullOrBlank()
        link.setOnClickListener {
            if (link.text != null) {
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(post.link))
                itemView.context.startActivity(intent)
            }
        }
        attachment.setImageURI(post.attachmentURL?.toUri())
        attachment.isVisible = !post.attachmentURL.isNullOrBlank()
        postMenu.isVisible = post.isOwnedByMy
        postMenu.setOnClickListener { anchor ->
            PopupMenu(anchor.context, anchor).apply {
                inflate(R.menu.post_item_menu)
                setOnMenuItemClickListener { item ->
                    when (item.itemId) {
                        R.id.action_edit_post -> {
                            onEditClick(post)
                            true
                        }

                        R.id.action_delete_post -> {
                            onDeleteClick(post)
                            true
                        }

                        else -> false
                    }
                }
                show()
            }
        }
        like.text = post.likes.toString()
        like.setIconResource(
            if (post.isLikedByMy) {
                android.R.drawable.btn_star_big_on
            } else {
                android.R.drawable.btn_star_big_off
            }
        )
        like.setOnClickListener {
            onLikeClick(post)
        }
    }
}