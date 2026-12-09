package ru.netology.nework.fragment

import android.os.Build
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.net.toUri
import androidx.fragment.app.Fragment
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import com.yandex.mapkit.mapview.MapView
import ru.netology.nework.R
import ru.netology.nework.controller.YandexMapController
import ru.netology.nework.item.PostModel

class NewPostFragment : Fragment(R.layout.fragment_new_post) {
    private var mapController: YandexMapController? = null
    private fun userLocationFragment(mapView: MapView) {
        val locationPermissionLauncher = registerForActivityResult(
            ActivityResultContracts.RequestPermission()
        ) { isGranted ->
            if (isGranted) {
                mapController?.userLocation(mapView)
            }
        }
        mapController?.userLocation(mapView, locationPermissionLauncher)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val post = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            arguments?.getSerializable(PostModel::POST.get(), PostModel::class.java)
        } else {
            @Suppress("DEPRECATION")
            arguments?.getSerializable(PostModel::POST.get()) as? PostModel
        }
        val lastWorkplace = view.findViewById<TextInputEditText>(R.id.newPostLastWorkplace)
        val content = view.findViewById<TextInputEditText>(R.id.newPostContent)
        val link = view.findViewById<TextInputEditText>(R.id.newPostLink)
        val attachmentPreview = view.findViewById<ImageView>(R.id.newPostAttachmentPreview)
        val mentionedUsers = view.findViewById<TextInputEditText>(R.id.newPostMentionedUsers)
        val savePost = view.findViewById<MaterialButton>(R.id.savePost)
        val mapView = view.findViewById<MapView>(R.id.newPostMapView)
        if (post == null) {
            mapController = YandexMapController(mapView, requireContext())
            userLocationFragment(mapView)
        } else {
            lastWorkplace.setText(post.lastWorkplace)
            content.setText(post.content)
            link.setText(post.link)
            attachmentPreview.setImageURI(post.attachmentURL?.toUri())
            mentionedUsers.setText(post.mentionedUsers.toString())
            mapController = YandexMapController(mapView, requireContext())
            mapController?.showPoint(post.mapCoordinates)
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