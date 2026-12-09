package ru.netology.nework.item

import ru.netology.nework.item.general.AttachmentType
import ru.netology.nework.item.general.MapCoordinates
import java.io.Serializable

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
) : Serializable {
    companion object {
        const val POST = "post"
    }
}