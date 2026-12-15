package ru.netology.nework.user.detail

import android.os.Build
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.core.net.toUri
import androidx.fragment.app.Fragment
import com.google.android.material.imageview.ShapeableImageView
import ru.netology.nework.R
import ru.netology.nework.user.UserModel

class UserDetailFragment : Fragment(R.layout.fragment_user_detail) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val user = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            arguments?.getSerializable(UserModel.Companion::USER.get(), UserModel::class.java)
        } else {
            @Suppress("DEPRECATION")
            arguments?.getSerializable(UserModel.Companion::USER.get()) as? UserModel
        }
        user ?: return
        val avatar = view.findViewById<ShapeableImageView>(R.id.detailUserAvatar)
        val name = view.findViewById<TextView>(R.id.detailUserName)
        val login = view.findViewById<TextView>(R.id.detailUserLogin)
        avatar.setImageURI(user.userAvatar.toUri())
        name.text = user.userName
        login.text = user.userLogin
    }
}