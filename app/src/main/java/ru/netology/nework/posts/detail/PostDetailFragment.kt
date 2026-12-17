package ru.netology.nework.posts.detail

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
import ru.netology.nework.posts.PostModel

class PostDetailFragment : Fragment(R.layout.fragment_post_detail) {
    private var mapController: YandexMapController? = null

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val post = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            arguments?.getSerializable(PostModel.Companion::POST.get(), PostModel::class.java)
        } else {
            @Suppress("DEPRECATION")
            arguments?.getSerializable(PostModel.Companion::POST.get()) as? PostModel
        }
        post ?: return
        val authorAvatar = view.findViewById<ImageView>(R.id.detailPostAuthorAvatar)
        val authorName = view.findViewById<TextView>(R.id.detailPostAuthorName)
        val publishedTime = view.findViewById<TextView>(R.id.detailPostPublishedTime)
        val lastWorkplace = view.findViewById<TextView>(R.id.detailPostLastWorkplace)
        val content = view.findViewById<TextView>(R.id.detailPostContent)
        val link = view.findViewById<TextView>(R.id.detailPostLink)
        val attachment = view.findViewById<ImageView>(R.id.detailPostAttachment)
        val like = view.findViewById<MaterialButton>(R.id.detailPostLike)
        val mentionedUsers = view.findViewById<TextView>(R.id.detailPostMentionedUsers)
        val mapContainer = view.findViewById<FrameLayout>(R.id.detailPostMapContainer)
        val mapView = view.findViewById<MapView>(R.id.detailPostMapView)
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
        mapController?.let { mapController ->
            mapController.fixedCard()
            mapController.showPoint(post.mapCoordinates)
        }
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