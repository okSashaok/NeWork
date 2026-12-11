package ru.netology.nework.fragment

import android.os.Bundle
import android.view.View
import android.widget.ProgressBar
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout
import ru.netology.nework.R

class SingInFragment : Fragment(R.layout.fragment_sing_in) {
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
        val login = view.findViewById<TextInputEditText>(R.id.singInLogin)
        val layoutLogin = view.findViewById<TextInputLayout>(R.id.singInLayoutLogin)
        val password = view.findViewById<TextInputEditText>(R.id.singInPassword)
        val layoutPassword = view.findViewById<TextInputLayout>(R.id.singInLayoutPassword)
        val buttonSignIn = view.findViewById<MaterialButton>(R.id.singInButton)
        val progress = view.findViewById<ProgressBar>(R.id.singInProgress)
        buttonSignIn.setOnClickListener {
            buttonSignIn.isClickable = false
            var singIn = true
            if (inputError(layoutLogin, login, "Введите логин!")) {
                singIn = false
            }
            if (inputError(layoutPassword, password, "Введите пароль!")) {
                singIn = false
            }
            if (singIn) {
                login.isEnabled = false
                password.isEnabled = false
                buttonSignIn.isClickable = false
                progress.isVisible = true
            } else {
                buttonSignIn.isClickable = true
            }
            /*
            В случае получения от сервера 400 кода следует отобразить ошибку в виде тоста «Неправильный логин или пароль».
            Toast.makeText(
                requireContext(),
                "Неправильный логин или пароль",
                Toast.LENGTH_SHORT
            ).show()
            */
        }
    }

}