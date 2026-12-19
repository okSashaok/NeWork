package ru.netology.nework.events.newE

import android.content.res.ColorStateList
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.view.View
import android.widget.RadioGroup
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.graphics.toColorInt
import androidx.fragment.app.Fragment
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import ru.netology.nework.MainActivity
import ru.netology.nework.R
import ru.netology.nework.controller.DateTimeController
import ru.netology.nework.controller.FileController
import ru.netology.nework.events.EventModel
import ru.netology.nework.general.EventType
import ru.netology.nework.general.MapCoordinates
import ru.netology.nework.posts.newP.locationSelection.LocationSelectionFragment
import ru.netology.nework.posts.newP.selectMentionedUsers.SelectMentionedUsersFragment
import kotlin.ranges.contains

class NewEventFragment : Fragment(R.layout.fragment_new_event) {
    private var onFilePicked: ((Uri) -> Unit)? = null
    private val pickFileLauncher =
        registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
            uri?.let {
                onFilePicked?.invoke(uri)
            }
        }
    private val colorAdd = "#00CF00"
    private val colorError = "#CFCF00"
    private val colorDelete = "#CF0000"
    private val maximumFileSize = 15 * 1024 * 1024
    private var imageUri: Uri? = null
    private var audioUri: Uri? = null
    private var videoUri: Uri? = null
    private fun filesSize(): Long {
        var size = 0L
        /*imageUri?.let { imageUri ->
            size += FileController(imageUri, requireContext()).fileSizeMetadata()
        }*/
        audioUri?.let { audioUri ->
            size += FileController(audioUri, requireContext()).fileSizeMetadata()
        }
        videoUri?.let { videoUri ->
            size += FileController(videoUri, requireContext()).fileSizeMetadata()
        }
        return size
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val event = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            arguments?.getSerializable(EventModel::EVENT.get(), EventModel::class.java)
        } else {
            @Suppress("DEPRECATION")
            arguments?.getSerializable(EventModel::EVENT.get()) as? EventModel
        }
        val appBar = view.findViewById<MaterialToolbar>(R.id.newEventAppBar)
        val buttonSave = view.findViewById<MaterialButton>(R.id.newEventButtonSave)
        val lastWorkplace = view.findViewById<TextInputEditText>(R.id.newEventLastWorkplace)
        val buttonDateTime = view.findViewById<MaterialButton>(R.id.newEventButtonDateTime)
        val typeRadioGroup = view.findViewById<RadioGroup>(R.id.newEventTypeRadioGroup)
        val content = view.findViewById<TextInputEditText>(R.id.newEventContent)
        val link = view.findViewById<TextInputEditText>(R.id.newEventLink)
        val buttonPhoto = view.findViewById<MaterialButton>(R.id.newEventButtonPhoto)
        val buttonAudio = view.findViewById<MaterialButton>(R.id.newEventButtonAudio)
        val buttonVideo = view.findViewById<MaterialButton>(R.id.newEventButtonVideo)
        val buttonSpeakers = view.findViewById<MaterialButton>(R.id.newEventButtonSpeakers)
        val buttonLocation = view.findViewById<MaterialButton>(R.id.newEventButtonLocation)
        buttonSave.setOnClickListener {
            parentFragmentManager.popBackStack()
        }
        val dateTimeController = DateTimeController(parentFragmentManager)
        if (event == null) {
            appBar.title = getString(R.string.new_event)
            buttonPhoto.setIconResource(R.drawable.add_24dp)
            buttonPhoto.iconTint = ColorStateList.valueOf(colorAdd.toColorInt())
            buttonAudio.setIconResource(R.drawable.add_24dp)
            buttonAudio.iconTint = ColorStateList.valueOf(colorAdd.toColorInt())
            buttonVideo.setIconResource(R.drawable.add_24dp)
            buttonVideo.iconTint = ColorStateList.valueOf(colorAdd.toColorInt())
        } else {
            appBar.title = getString(R.string.edit_event)
            lastWorkplace.setText(event.lastWorkplace)
            buttonDateTime.text = event.eventTime
            typeRadioGroup.let { group ->
                val result = when (event.eventType) {
                    EventType.OFFLINE -> R.id.buttonEventOffline
                    EventType.ONLINE -> R.id.buttonEventOnline
                }
                group.check(result)
            }
            content.setText(event.content)
            link.setText(event.link)
            if (event.attachmentType != null) {//Требуется уточнение количества сохраняемых файлов!!!
                //attachmentPreview.setImageURI(post.attachmentURL?.toUri())
                buttonPhoto.setIconResource(R.drawable.delete_24dp)
                buttonPhoto.iconTint = ColorStateList.valueOf(colorDelete.toColorInt())
                buttonAudio.setIconResource(R.drawable.delete_24dp)
                buttonAudio.iconTint = ColorStateList.valueOf(colorDelete.toColorInt())
                buttonVideo.setIconResource(R.drawable.delete_24dp)
                buttonVideo.iconTint = ColorStateList.valueOf(colorDelete.toColorInt())
            } else {
                buttonPhoto.setIconResource(R.drawable.add_24dp)
                buttonPhoto.iconTint = ColorStateList.valueOf(colorAdd.toColorInt())
                buttonAudio.setIconResource(R.drawable.add_24dp)
                buttonAudio.iconTint = ColorStateList.valueOf(colorAdd.toColorInt())
                buttonVideo.setIconResource(R.drawable.add_24dp)
                buttonVideo.iconTint = ColorStateList.valueOf(colorAdd.toColorInt())
            }
        }
        buttonDateTime.setOnClickListener {
            buttonDateTime.isClickable = false
            val defaultColor = buttonDateTime.backgroundTintList
            buttonDateTime.backgroundTintList = ColorStateList.valueOf(colorDelete.toColorInt())
            dateTimeController.setDateTime(buttonDateTime.text.toString()) { formatted ->
                if (formatted != null) {
                    buttonDateTime.text = formatted
                }
                buttonDateTime.backgroundTintList = defaultColor
                buttonDateTime.isClickable = true
            }
        }
        buttonPhoto.setOnClickListener {
            if (imageUri != null) {
                imageUri = null
                buttonPhoto.setIconResource(R.drawable.add_24dp)
                buttonPhoto.iconTint = ColorStateList.valueOf(colorAdd.toColorInt())
                return@setOnClickListener
            }
            onFilePicked = { uri ->
                onFilePicked.apply {
                    imageUri = uri
                    /*if (filesSize() !in 1..maximumFileSize) {
                        imageUri = null
                        buttonPhoto.setIconResource(R.drawable.error_24dp)
                        buttonPhoto.iconTint = ColorStateList.valueOf(colorError.toColorInt())
                        return@apply
                    }*/
                    buttonPhoto.setIconResource(R.drawable.delete_24dp)
                    buttonPhoto.iconTint = ColorStateList.valueOf(colorDelete.toColorInt())
                }
            }
            pickFileLauncher.launch("image/*")
        }
        buttonAudio.setOnClickListener {
            if (audioUri != null) {
                audioUri = null
                buttonAudio.setIconResource(R.drawable.add_24dp)
                buttonAudio.iconTint = ColorStateList.valueOf(colorAdd.toColorInt())
                return@setOnClickListener
            }
            onFilePicked = { uri ->
                onFilePicked.apply {
                    audioUri = uri
                    if (filesSize() !in 1..maximumFileSize) {
                        audioUri = null
                        buttonAudio.setIconResource(R.drawable.error_24dp)
                        buttonAudio.iconTint = ColorStateList.valueOf(colorError.toColorInt())
                        return@apply
                    }
                    buttonAudio.setIconResource(R.drawable.delete_24dp)
                    buttonAudio.iconTint = ColorStateList.valueOf(colorDelete.toColorInt())
                }
            }
            pickFileLauncher.launch("audio/*")
        }
        buttonVideo.setOnClickListener {
            if (videoUri != null) {
                videoUri = null
                buttonVideo.setIconResource(R.drawable.add_24dp)
                buttonVideo.iconTint = ColorStateList.valueOf(colorAdd.toColorInt())
                return@setOnClickListener
            }
            onFilePicked = { uri ->
                onFilePicked.apply {
                    videoUri = uri
                    if (filesSize() !in 1..maximumFileSize) {
                        videoUri = null
                        buttonVideo.setIconResource(R.drawable.error_24dp)
                        buttonVideo.iconTint = ColorStateList.valueOf(colorError.toColorInt())
                        return@apply
                    }
                    buttonVideo.setIconResource(R.drawable.delete_24dp)
                    buttonVideo.iconTint = ColorStateList.valueOf(colorDelete.toColorInt())
                }
            }
            pickFileLauncher.launch("video/*")
        }
        buttonSpeakers.setOnClickListener {//Доработать вёрстку, если подойдёт.
            MainActivity.addFragment(SelectMentionedUsersFragment(), requireContext())
        }
        buttonLocation.setOnClickListener {
            val fragment = LocationSelectionFragment().apply {
                arguments = Bundle().apply {
                    putSerializable(MapCoordinates::MAP_COORDINATES.get(), event?.mapCoordinates)
                }
            }
            MainActivity.addFragment(fragment, requireContext())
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