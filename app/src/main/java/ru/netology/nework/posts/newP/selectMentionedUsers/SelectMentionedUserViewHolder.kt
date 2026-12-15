package ru.netology.nework.posts.newP.selectMentionedUsers

import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.core.net.toUri
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.checkbox.MaterialCheckBox
import ru.netology.nework.R

class SelectMentionedUserViewHolder(
    itemView: View,
    private val onSelectUserClick: (SelectMentionedUserModel) -> Unit
) : RecyclerView.ViewHolder(itemView) {
    private val avatar = itemView.findViewById<ImageView>(R.id.selectUserAvatar)
    private val name = itemView.findViewById<TextView>(R.id.selectUserName)
    private val login = itemView.findViewById<TextView>(R.id.selectUserLogin)
    private val selectUser = itemView.findViewById<MaterialCheckBox>(R.id.selectUser)
    fun bind(selectMentionedUser: SelectMentionedUserModel) {
        itemView.setOnClickListener {
            onSelectUserClick(selectMentionedUser)
        }
        name.text = selectMentionedUser.userName
        login.text = selectMentionedUser.userLogin
        avatar.setImageURI(selectMentionedUser.userAvatar.toUri())
        selectUser.isChecked = selectMentionedUser.isSelected
    }
}