package ru.netology.nework.fragment

import android.os.Bundle
import android.view.View
import android.widget.ProgressBar
import android.widget.Toast
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout
import ru.netology.nework.R

class LoginFragment : Fragment(R.layout.fragment_login) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val login = view.findViewById<TextInputEditText>(R.id.login)
        val layoutLogin = view.findViewById<TextInputLayout>(R.id.layoutLogin)
        val password = view.findViewById<TextInputEditText>(R.id.password)
        val layoutPassword = view.findViewById<TextInputLayout>(R.id.layoutPassword)
        val buttonSignIn = view.findViewById<MaterialButton>(R.id.buttonSignIn)
        val loginProgress = view.findViewById<ProgressBar>(R.id.loginProgress)
        buttonSignIn.setOnClickListener {
            buttonSignIn.isClickable = false
            var singIn = true
            layoutLogin.error = if (login.text.isNullOrEmpty()) {
                singIn = false
                "Введите логин!"
            } else {
                ""
            }
            layoutPassword.error = if (password.text.isNullOrEmpty()) {
                singIn = false
                "Введите пароль!"
            } else {
                ""
            }
            if (singIn) {
                login.isEnabled = false
                password.isEnabled = false
                buttonSignIn.isClickable = false
                loginProgress.isVisible = true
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