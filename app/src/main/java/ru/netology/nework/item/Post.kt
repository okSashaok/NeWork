package ru.netology.nework.item

import java.io.Serializable

enum class AttachmentType{
    IMAGE,
    AUDIO,
    VIDEO
}
data class MapCoordinates(
    val latitude: Double,
    val longitude: Double
): Serializable
data class PostModel(
    val isOwnedByMy: Boolean,
    val id: Long,
    val authorName: String,
    val authorAvatar: String,
    val publicationTime: String,
    val content: String,
    val isLikedByMy: Boolean,
    val likes: Long,
    val link: String?,
    val attachmentType: AttachmentType?,
    val attachmentURL: String?,
    val mentionedUsers: List<String>,
    val lastWorkplace: String = "В поиске работы",
    val mapCoordinates: MapCoordinates?
): Serializable