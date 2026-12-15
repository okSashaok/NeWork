package ru.netology.nework.users

import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.core.net.toUri
import androidx.recyclerview.widget.RecyclerView
import ru.netology.nework.R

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