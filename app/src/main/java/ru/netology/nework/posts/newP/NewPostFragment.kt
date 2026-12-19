package ru.netology.nework.posts.newP

import android.content.res.ColorStateList
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.view.View
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.graphics.toColorInt
import androidx.fragment.app.Fragment
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import ru.netology.nework.MainActivity
import ru.netology.nework.R
import ru.netology.nework.controller.FileController
import ru.netology.nework.general.MapCoordinates
import ru.netology.nework.posts.PostModel
import ru.netology.nework.posts.newP.locationSelection.LocationSelectionFragment
import ru.netology.nework.posts.newP.selectMentionedUsers.SelectMentionedUsersFragment

class NewPostFragment : Fragment(R.layout.fragment_new_post) {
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
        val post = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            arguments?.getSerializable(PostModel.Companion::POST.get(), PostModel::class.java)
        } else {
            @Suppress("DEPRECATION")
            arguments?.getSerializable(PostModel.Companion::POST.get()) as? PostModel
        }
        val appBar = view.findViewById<MaterialToolbar>(R.id.newPostAppBar)
        val buttonSave = view.findViewById<MaterialButton>(R.id.newPostButtonSave)
        val lastWorkplace = view.findViewById<TextInputEditText>(R.id.newPostLastWorkplace)
        val content = view.findViewById<TextInputEditText>(R.id.newPostContent)
        val link = view.findViewById<TextInputEditText>(R.id.newPostLink)
        val buttonPhoto = view.findViewById<MaterialButton>(R.id.newPostButtonPhoto)
        val buttonAudio = view.findViewById<MaterialButton>(R.id.newPostButtonAudio)
        val buttonVideo = view.findViewById<MaterialButton>(R.id.newPostButtonVideo)
        val buttonMentionedUsers =
            view.findViewById<MaterialButton>(R.id.newPostButtonMentionedUsers)
        val buttonLocation = view.findViewById<MaterialButton>(R.id.newPostButtonLocation)
        buttonSave.setOnClickListener {
            parentFragmentManager.popBackStack()
        }
        if (post == null) {
            appBar.title = getString(R.string.new_post)
            buttonPhoto.setIconResource(R.drawable.add_24dp)
            buttonPhoto.iconTint = ColorStateList.valueOf(colorAdd.toColorInt())
            buttonAudio.setIconResource(R.drawable.add_24dp)
            buttonAudio.iconTint = ColorStateList.valueOf(colorAdd.toColorInt())
            buttonVideo.setIconResource(R.drawable.add_24dp)
            buttonVideo.iconTint = ColorStateList.valueOf(colorAdd.toColorInt())
        } else {
            appBar.title = getString(R.string.edit_post)
            lastWorkplace.setText(post.lastWorkplace)
            content.setText(post.content)
            link.setText(post.link)
            if (post.attachmentType != null) {//Требуется уточнение количества сохраняемых файлов!!!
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
        buttonMentionedUsers.setOnClickListener {
            MainActivity.addFragment(SelectMentionedUsersFragment(), requireContext())
        }
        buttonLocation.setOnClickListener {
            val fragment = LocationSelectionFragment().apply {
                arguments = Bundle().apply {
                    putSerializable(MapCoordinates::MAP_COORDINATES.get(), post?.mapCoordinates)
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