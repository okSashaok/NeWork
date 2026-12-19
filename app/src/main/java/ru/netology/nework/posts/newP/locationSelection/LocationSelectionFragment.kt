package ru.netology.nework.posts.newP.locationSelection

import android.os.Build
import android.os.Bundle
import android.view.View
import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.Fragment
import com.google.android.material.button.MaterialButton
import com.yandex.mapkit.mapview.MapView
import ru.netology.nework.MainActivity
import ru.netology.nework.R
import ru.netology.nework.controller.YandexMapController
import ru.netology.nework.general.MapCoordinates

class LocationSelectionFragment : Fragment(R.layout.fragment_location_selection) {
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
        val mapCoordinates = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            arguments?.getSerializable(
                MapCoordinates::MAP_COORDINATES.get(),
                MapCoordinates::class.java
            )
        } else {
            @Suppress("DEPRECATION")
            arguments?.getSerializable(MapCoordinates::MAP_COORDINATES.get()) as? MapCoordinates
        }
        val button = view.findViewById<MaterialButton>(R.id.locationSelectionButton)
        val mapView = view.findViewById<MapView>(R.id.locationSelectionMapView)
        mapController = YandexMapController(mapView, requireContext())
        button.setOnClickListener {
            parentFragmentManager.popBackStack()
        }
        if (mapCoordinates == null) {
            userLocationFragment(mapView)
        } else {
            mapController?.showPoint(mapCoordinates)
        }
        mapController?.let { mapController ->
            mapController.setOnClickListener { coordinates ->
                mapController.showPoint(coordinates)
            }
        }
    }

    override fun onResume() {
        super.onResume()
        MainActivity.statusAppBar(false, requireContext())
    }

    override fun onPause() {
        super.onPause()
        MainActivity.statusAppBar(true, requireContext())
    }
}