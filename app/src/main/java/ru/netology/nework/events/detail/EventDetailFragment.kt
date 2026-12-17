package ru.netology.nework.events.detail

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
import com.google.android.material.chip.Chip
import com.yandex.mapkit.mapview.MapView
import ru.netology.nework.R
import ru.netology.nework.controller.YandexMapController
import ru.netology.nework.events.EventModel
import ru.netology.nework.general.EventType

class EventDetailFragment : Fragment(R.layout.fragment_event_detail) {
    private var mapController: YandexMapController? = null

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val event = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            arguments?.getSerializable(EventModel.Companion::EVENT.get(), EventModel::class.java)
        } else {
            @Suppress("DEPRECATION")
            arguments?.getSerializable(EventModel.Companion::EVENT.get()) as? EventModel
        }
        event ?: return
        val authorAvatar = view.findViewById<ImageView>(R.id.detailEventAuthorAvatar)
        val authorName = view.findViewById<TextView>(R.id.detailEventAuthorName)
        val publishedTime = view.findViewById<TextView>(R.id.detailEventPublishedTime)
        val lastWorkplace = view.findViewById<TextView>(R.id.detailEventLastWorkplace)
        val eventTime = view.findViewById<TextView>(R.id.detailEventTime)
        val eventType = view.findViewById<Chip>(R.id.detailEventType)
        val content = view.findViewById<TextView>(R.id.detailEventContent)
        val link = view.findViewById<TextView>(R.id.detailEventLink)
        val attachment = view.findViewById<ImageView>(R.id.detailEventAttachment)
        val like = view.findViewById<MaterialButton>(R.id.detailEventLike)
        val listSpeakers = view.findViewById<TextView>(R.id.detailEventListSpeakers)
        val listParticipants = view.findViewById<TextView>(R.id.detailEventListParticipants)
        val mapContainer = view.findViewById<FrameLayout>(R.id.detailEventMapContainer)
        val mapView = view.findViewById<MapView>(R.id.detailEventMapView)
        authorAvatar.setImageURI(event.authorAvatar.toUri())
        authorName.text = event.authorName
        publishedTime.text = event.publicationTime
        lastWorkplace.text = event.lastWorkplace
        eventTime.text = event.eventTime
        eventType.let { type ->
            val result = when(event.eventType){
                EventType.OFFLINE -> getString(R.string.offline)
                EventType.ONLINE -> getString(R.string.online)
            }
            type.text = result
        }
        content.text = event.content
        link.text = event.link
        link.isVisible = event.link != null
        attachment.setImageURI(event.attachmentURL?.toUri())
        attachment.isVisible = event.attachmentURL != null
        like.text = event.likes.toString()
        listSpeakers.text = event.listSpeakers.toString()
        listParticipants.text = event.listParticipants.toString()
        mapContainer.isVisible = event.mapCoordinates != null
        mapController = YandexMapController(mapView, requireContext())
        mapController?.let { mapController ->
            mapController.fixedCard()
            mapController.showPoint(event.mapCoordinates)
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