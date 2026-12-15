package ru.netology.nework.users

import java.io.Serializable

data class UserModel(
    val isOwnedByMy: Boolean,
    val id: Long,
    val userName: String,
    val userAvatar: String,
    val userLogin: String
) : Serializable {
    companion object {
        const val USER = "user"
    }
}