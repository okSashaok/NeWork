package ru.netology.nework.posts.newP.selectMentionedUsers

import java.io.Serializable

data class SelectMentionedUserModel(
    val isOwnedByMy: Boolean,
    val id: Long,
    val userName: String,
    val userAvatar: String,
    val userLogin: String,
    val isSelected: Boolean
) : Serializable {
    companion object {
        const val SELECT_MENTIONED_USER = "select_mentioned_user"
    }
}