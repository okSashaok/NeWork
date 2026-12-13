package ru.netology.nework.event.newE

import android.os.Build
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.net.toUri
import androidx.fragment.app.Fragment
import com.google.android.material.button.MaterialButton
import com.google.android.material.button.MaterialButtonToggleGroup
import com.google.android.material.textfield.TextInputEditText
import com.yandex.mapkit.mapview.MapView
import ru.netology.nework.R
import ru.netology.nework.controller.YandexMapController
import ru.netology.nework.event.EventModel
import ru.netology.nework.general.EventType

class NewEventFragment : Fragment(R.layout.fragment_new_event) {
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
        val event = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            arguments?.getSerializable(EventModel.Companion::EVENT.get(), EventModel::class.java)
        } else {
            @Suppress("DEPRECATION")
            arguments?.getSerializable(EventModel.Companion::EVENT.get()) as? EventModel
        }
        val lastWorkplace = view.findViewById<TextInputEditText>(R.id.newEventLastWorkplace)
        val eventTime = view.findViewById<TextInputEditText>(R.id.newEventTime)
        val eventTypeToggleGroup = view.findViewById<MaterialButtonToggleGroup>(R.id.eventTypeToggleGroup)
        val content = view.findViewById<TextInputEditText>(R.id.newEventContent)
        val link = view.findViewById<TextInputEditText>(R.id.newEventLink)
        val attachmentPreview = view.findViewById<ImageView>(R.id.newEventAttachmentPreview)
        val speakers = view.findViewById<TextInputEditText>(R.id.newEventSpeakers)
        val participants = view.findViewById<TextInputEditText>(R.id.newEventParticipants)
        val saveEvent = view.findViewById<MaterialButton>(R.id.saveEvent)
        val mapView = view.findViewById<MapView>(R.id.newEventMapView)
        if (event == null) {
            mapController = YandexMapController(mapView, requireContext())
            userLocationFragment(mapView)
        } else {
            lastWorkplace.setText(event.lastWorkplace)
            eventTime.setText(event.eventTime)
            eventTypeToggleGroup.let { group ->
                val result = when(event.eventType){
                    EventType.OFFLINE -> R.id.buttonEventOffline
                    EventType.ONLINE -> R.id.buttonEventOnline
                }
                group.check(result)
            }
            content.setText(event.content)
            link.setText(event.link)
            attachmentPreview.setImageURI(event.attachmentURL?.toUri())
            speakers.setText(event.listSpeakers.toString())
            participants.setText(event.listParticipants.toString())
            mapController = YandexMapController(mapView, requireContext())
            mapController?.showPoint(event.mapCoordinates)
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