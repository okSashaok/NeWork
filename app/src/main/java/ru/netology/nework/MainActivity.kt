package ru.netology.nework

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.bottomnavigation.BottomNavigationView
import ru.netology.nework.fragment.PostsFragment

class MainActivity : AppCompatActivity() {
    private fun openFragment(fragment: Fragment){
        supportFragmentManager.beginTransaction()
            .replace(R.id.container, fragment)
            .commit()
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.bottomNavigation)) { _, insets ->
                val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
                val navigation = insets.getInsets(WindowInsetsCompat.Type.navigationBars())
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, navigation.bottom)
                insets
            }
            insets
        }
        if(savedInstanceState == null){
            openFragment(PostsFragment())
        }

        val appBar = findViewById<MaterialToolbar>(R.id.appBar)
        appBar.setOnMenuItemClickListener { menuItem ->
            when (menuItem.itemId) {
                R.id.action_sign_in -> {
                    // TODO: переход на экран входа
                    true
                }

                R.id.action_sign_up -> {
                    // TODO: переход на экран регистрации
                    true
                }

                R.id.action_profile -> {
                    // TODO: переход на экран профиля
                    true
                }

                else -> false
            }
        }

        val bottomNavigation = findViewById<BottomNavigationView>(R.id.bottomNavigation)
        bottomNavigation.setOnItemSelectedListener { menuItem ->
            when (menuItem.itemId) {
                R.id.navigation_posts -> {
                    openFragment(PostsFragment())
                    true
                }

                R.id.navigation_events -> {
                    // TODO: открыть раздел событий
                    true
                }

                R.id.navigation_users -> {
                    // TODO: открыть раздел пользователей
                    true
                }

                else -> false
            }
        }
    }
}