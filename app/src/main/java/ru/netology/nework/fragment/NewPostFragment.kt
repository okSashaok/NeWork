package ru.netology.nework.fragment

import android.os.Bundle
import android.view.View
import android.widget.ImageButton
import android.widget.ImageView
import androidx.fragment.app.Fragment
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import ru.netology.nework.R

class NewPostFragment : Fragment(R.layout.fragment_new_post){
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val newPostContent = view.findViewById<TextInputEditText>(R.id.newPostContent)
        val newPostLink = view.findViewById<TextInputEditText>(R.id.newPostLink)
        val newAttachment = view.findViewById<View>(R.id.newAttachment)
        val newAttachmentPreview = view.findViewById<ImageView>(R.id.newAttachmentPreview)
        val newRemoveAttachment = view.findViewById<ImageButton>(R.id.newRemoveAttachment)
        val savePost = view.findViewById<MaterialButton>(R.id.savePost)
    }
}