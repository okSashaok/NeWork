package ru.netology.nework.users.detail.userWorks

import java.io.Serializable

data class WorkModel(
    val isOwnedByMy: Boolean,
    val id: Long,
    val companyName: String,
    val experienceStart: String,
    val experienceEnd: String,
    val jobTitle: String,
    val link: String
) : Serializable {
    companion object {
        const val WORK = "work"
    }
}