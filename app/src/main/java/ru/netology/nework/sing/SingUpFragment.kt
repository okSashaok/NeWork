package ru.netology.nework.sing

import android.graphics.BitmapFactory
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.ProgressBar
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import com.google.android.material.button.MaterialButton
import com.google.android.material.imageview.ShapeableImageView
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout
import ru.netology.nework.R

class SingUpFragment : Fragment(R.layout.fragment_sing_up) {
    private var onFilePicked: ((Uri) -> Unit)? = null
    private val pickAvatarLauncher =
        registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
            uri?.let {
                onFilePicked?.invoke(uri)
            }
        }

    private fun inputError(
        layoutObject: TextInputLayout,
        inputObject: TextInputEditText,
        error: String
    ): Boolean {
        if (inputObject.text.isNullOrEmpty()) {
            layoutObject.error = error
            return true
        } else {
            layoutObject.error = null
            return false
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val avatar = view.findViewById<ShapeableImageView>(R.id.singUpAvatar)
        val avatarError = view.findViewById<TextView>(R.id.signUpAvatarError)
        val buttonPickAvatar = view.findViewById<MaterialButton>(R.id.singUpButtonPickAvatar)
        val buttonRemoveAvatar = view.findViewById<MaterialButton>(R.id.singUpButtonRemoveAvatar)
        val layoutLogin = view.findViewById<TextInputLayout>(R.id.singUpLayoutLogin)
        val login = view.findViewById<TextInputEditText>(R.id.singUpLogin)
        val layoutName = view.findViewById<TextInputLayout>(R.id.singUpLayoutName)
        val name = view.findViewById<TextInputEditText>(R.id.singUpName)
        val layoutPassword = view.findViewById<TextInputLayout>(R.id.singUpLayoutPassword)
        val password = view.findViewById<TextInputEditText>(R.id.singUpPassword)
        val layoutRepeatPassword =
            view.findViewById<TextInputLayout>(R.id.singUpLayoutRepeatPassword)
        val repeatPassword = view.findViewById<TextInputEditText>(R.id.singUpRepeatPassword)
        val buttonSignUp = view.findViewById<MaterialButton>(R.id.signUpButton)
        val progress = view.findViewById<ProgressBar>(R.id.signUpProgress)
        buttonPickAvatar.setOnClickListener {
            pickAvatarLauncher.launch("image/*")
            onFilePicked = { uri ->
                onFilePicked.apply {
                    val resolver = requireContext().contentResolver
                    val mimeType = resolver.getType(uri)?.lowercase()
                    if (mimeType != "image/jpeg" && mimeType != "image/png") {
                        avatarError.text = getString(R.string.select_jpeg_png)
                        return@apply
                    }
                    val options = BitmapFactory.Options().apply {
                        inJustDecodeBounds = true
                    }
                    val decoded = resolver.openInputStream(uri)?.use { stream ->
                        BitmapFactory.decodeStream(stream, null, options)
                    }
                    if (decoded != null) {
                        avatarError.text = getString(R.string.failed_to_open_file)
                        return@apply
                    }
                    if (options.outWidth > 2048 || options.outHeight > 2048) {
                        avatarError.text = getString(R.string.the_image_size_exceeds)
                        return@apply
                    }
                    avatarError.text = null
                    avatar.setImageURI(uri)
                    buttonRemoveAvatar.isVisible = true
                }
            }
        }
        buttonRemoveAvatar.setOnClickListener {
            avatar.setImageURI(null)
            buttonRemoveAvatar.isVisible = true
        }
        buttonSignUp.setOnClickListener {
            buttonSignUp.isClickable = false
            var singUn = true
            if (inputError(layoutLogin, login, getString(R.string.enter_your_login))) {
                singUn = false
            }
            if (inputError(layoutName, name, getString(R.string.enter_your_name))) {
                singUn = false
            }
            if (inputError(layoutPassword, password, getString(R.string.enter_your_password))) {
                singUn = false
            }
            if (password.text?.toString() != repeatPassword.text?.toString()) {
                layoutRepeatPassword.error = getString(R.string.passwords_do_not_match)
                singUn = false
            } else {
                layoutRepeatPassword.error = null
            }
            if (singUn) {
                login.isEnabled = false
                password.isEnabled = false
                buttonSignUp.isClickable = false
                progress.isVisible = true
            } else {
                buttonSignUp.isClickable = true
            }
            /*
            В случае получения от сервера 400 кода следует отобразить ошибку в виде тоста «Пользователь с таким логином уже зарегистрирован».
            Toast.makeText(
                requireContext(),
                "Пользователь с таким логином уже зарегистрирован",
                Toast.LENGTH_SHORT
            ).show()
            */
        }
    }

}