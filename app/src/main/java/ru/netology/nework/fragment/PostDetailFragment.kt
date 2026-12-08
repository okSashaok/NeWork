package ru.netology.nework.fragment

import android.os.Build
import android.os.Bundle
import android.view.View
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.TextView
import androidx.core.net.toUri
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import com.google.android.material.button.MaterialButton
import com.yandex.mapkit.mapview.MapView
import ru.netology.nework.R
import ru.netology.nework.controller.YandexMapController
import ru.netology.nework.item.PostModel

class PostDetailFragment : Fragment(R.layout.fragment_post_detail) {
    private var mapController: YandexMapController? = null

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val post = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            arguments?.getSerializable("post", PostModel::class.java)
        } else {
            @Suppress("DEPRECATION")
            arguments?.getSerializable("post") as? PostModel
        }
        post ?: return
        val authorAvatar = view.findViewById<ImageView>(R.id.detailAuthorAvatar)
        val authorName = view.findViewById<TextView>(R.id.detailAuthorName)
        val publishedTime = view.findViewById<TextView>(R.id.detailPublishedTime)
        val lastWorkplace = view.findViewById<TextView>(R.id.detailLastWorkplace)
        val content = view.findViewById<TextView>(R.id.detailContent)
        val link = view.findViewById<TextView>(R.id.detailLink)
        val attachment = view.findViewById<ImageView>(R.id.detailAttachment)
        val like = view.findViewById<MaterialButton>(R.id.detailLike)
        val mentionedUsers = view.findViewById<TextView>(R.id.mentionedUsers)
        val mapContainer = view.findViewById<FrameLayout>(R.id.mapContainer)
        val mapView = view.findViewById<MapView>(R.id.mapView)
        authorAvatar.setImageURI(post.authorAvatar.toUri())
        authorName.text = post.authorName
        publishedTime.text = post.publicationTime
        lastWorkplace.text = post.lastWorkplace
        content.text = post.content
        link.text = post.link
        link.isVisible = post.link != null
        attachment.setImageURI(post.attachmentURL?.toUri())
        attachment.isVisible = post.attachmentURL != null
        like.text = post.likes.toString()
        mentionedUsers.text = post.mentionedUsers.toString()
        mapContainer.isVisible = post.mapCoordinates != null
        mapController = YandexMapController(mapView, requireContext())
        mapController?.showPoint(post)
    }

    override fun onStart() {
        super.onStart()
        mapController?.onStart()
    }

    override fun onStop() {
        mapController?.onStop()
        super.onStop()
    }

    override fun onDestroyView() {
        mapController?.onDestroyView()
        super.onDestroyView()
    }
}