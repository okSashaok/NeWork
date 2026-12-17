package ru.netology.nework.controller

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.PointF
import androidx.activity.result.ActivityResultLauncher
import androidx.annotation.DrawableRes
import androidx.core.content.ContextCompat
import androidx.core.graphics.createBitmap
import com.yandex.mapkit.Animation
import com.yandex.mapkit.MapKitFactory
import com.yandex.mapkit.geometry.Point
import com.yandex.mapkit.location.Location
import com.yandex.mapkit.location.LocationListener
import com.yandex.mapkit.location.LocationStatus
import com.yandex.mapkit.map.CameraPosition
import com.yandex.mapkit.map.IconStyle
import com.yandex.mapkit.map.InputListener
import com.yandex.mapkit.map.Map
import com.yandex.mapkit.mapview.MapView
import com.yandex.runtime.image.ImageProvider
import ru.netology.nework.R
import ru.netology.nework.general.MapCoordinates

class YandexMapController(
    private val mapView: MapView,
    private val requireContext: Context
) {
    private var locationListener: LocationListener? = null
    private var inputListener: InputListener? = null

    private fun bitmapImageProvider(@DrawableRes resId: Int): ImageProvider? {
        val drawable = ContextCompat.getDrawable(requireContext, resId) ?: return null
        val width = drawable.intrinsicWidth.takeIf { it > 0 } ?: 64
        val height = drawable.intrinsicHeight.takeIf { it > 0 } ?: 64
        val bitmap = createBitmap(width, height, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bitmap)
        drawable.setBounds(0, 0, canvas.width, canvas.height)
        drawable.draw(canvas)
        return ImageProvider.fromBitmap(bitmap)
    }

    fun userLocation(
        mapView: MapView,
        locationPermissionLauncher: ActivityResultLauncher<String>? = null
    ) {
        val permissionGranted = ContextCompat.checkSelfPermission(
            requireContext,
            Manifest.permission.ACCESS_FINE_LOCATION
        )
        if (permissionGranted == PackageManager.PERMISSION_GRANTED) {
            val userLocation =
                MapKitFactory.getInstance().createUserLocationLayer(mapView.mapWindow)
            userLocation.isVisible = true
            userLocation.isHeadingModeActive = true
            val locationManager = MapKitFactory.getInstance().createLocationManager()
            locationListener = object : LocationListener {
                override fun onLocationUpdated(location: Location) {
                    val point = location.position
                    val currentCamera = mapView.mapWindow.map.cameraPosition
                    mapView.mapWindow.map.move(
                        CameraPosition(
                            point,
                            15f,
                            currentCamera.azimuth,
                            currentCamera.tilt
                        ),
                        Animation(Animation.Type.SMOOTH, 3f),
                        null
                    )
                    locationListener?.let { locationManager.unsubscribe(it) }
                }

                override fun onLocationStatusUpdated(p0: LocationStatus) {
                    //TODO("Not yet implemented")
                }
            }
            locationListener?.let {
                locationManager.requestSingleUpdate(it)
            }
            return
        }
        locationPermissionLauncher?.launch(
            Manifest.permission.ACCESS_FINE_LOCATION
        )
    }
    fun fixedCard(){
        val map = mapView.mapWindow.map
        map.isScrollGesturesEnabled = false
        map.isZoomGesturesEnabled = false
        map.isTiltGesturesEnabled = false
        map.isRotateGesturesEnabled = false
    }

    fun showPoint(mapCoordinates: MapCoordinates?) {
        mapCoordinates ?: return
        val map = mapView.mapWindow.map
        map.mapObjects.clear()
        val point = Point(mapCoordinates.latitude, mapCoordinates.longitude)
        val currentPlacemark = map.mapObjects.addPlacemark()
        currentPlacemark.geometry = point
        val iconStyle = IconStyle().apply {
            anchor = PointF(0.5f, 1.0f)
            scale = 3f
        }
        bitmapImageProvider(R.drawable.location_on_24dp)?.let { icon ->
            currentPlacemark.setIcon(icon, iconStyle)

        }
        map.move(
            CameraPosition(point, 15f, 0.0f, 0.0f),
            Animation(Animation.Type.SMOOTH, 0.4f),
            null
        )
    }

    fun setOnClickListener(onClick: (MapCoordinates) -> Unit) {
        if(inputListener == null){
            inputListener = object : InputListener {
                override fun onMapTap(map: Map, point: Point) {
                    onClick(
                        MapCoordinates(
                            latitude = point.latitude,
                            longitude = point.longitude
                        )
                    )
                }

                override fun onMapLongTap(p0: Map, p1: Point) {
                    TODO("Not yet implemented")
                }
            }
            mapView.mapWindow.map.addInputListener(inputListener!!)
        }
    }

    fun onStart() {
        MapKitFactory.getInstance().onStart()
        mapView.onStart()
    }

    fun onStop() {
        mapView.onStop()
        MapKitFactory.getInstance().onStop()
    }

    fun onDestroyView() {
        mapView.mapWindow.map.mapObjects.clear()
    }
}