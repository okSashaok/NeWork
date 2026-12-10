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
import ru.netology.nework.item.UserModel

class UserViewHolder(
    itemView: View,
    private val onUserClick: (UserModel) -> Unit
) : RecyclerView.ViewHolder(itemView) {
    private val avatar = itemView.findViewById<ImageView>(R.id.userAvatar)
    private val name = itemView.findViewById<TextView>(R.id.userName)
    private val login = itemView.findViewById<TextView>(R.id.userLogin)
    fun bind(user: UserModel) {
        itemView.setOnClickListener {
            onUserClick(user)
        }
        name.text = user.userName
        login.text = user.userLogin
        avatar.setImageURI(user.userAvatar.toUri())
    }
}