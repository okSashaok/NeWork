package ru.netology.nework

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.yandex.mapkit.MapKitFactory
import ru.netology.nework.fragment.EventsFragment
import ru.netology.nework.fragment.PostsFragment
import ru.netology.nework.fragment.UsersFragment

class MainActivity : AppCompatActivity() {
    private fun openFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.container, fragment)
            .commit()
    }
    private fun openRootFragment(fragment: Fragment){
        supportFragmentManager.popBackStack(null, FragmentManager.POP_BACK_STACK_INCLUSIVE)
        supportFragmentManager.executePendingTransactions()
        openFragment(fragment)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        MapKitFactory.setApiKey(BuildConfig.MAPS_API_KEY)
        MapKitFactory.initialize(this)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { mainView, insets ->
            ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.bottomNavigation)) { bottomNavigationView, insets ->
                ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.container)){ containerView, insets ->
                    val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
                    val navigation = insets.getInsets(WindowInsetsCompat.Type.navigationBars())
                    mainView.setPadding(systemBars.left, systemBars.top, systemBars.right, navigation.bottom)
                    val ime = insets.getInsets(WindowInsetsCompat.Type.ime())
                    val isKeyboardOpen = ime.bottom > 0
                    val bottomPadding = if (isKeyboardOpen) ime.bottom else systemBars.bottom
                    bottomNavigationView.visibility = if (isKeyboardOpen) {
                        android.view.View.GONE
                    } else {
                        android.view.View.VISIBLE
                    }
                    containerView.setPadding(0, 0, 0, bottomPadding - navigation.bottom)
                    insets
                }
                insets
            }
            insets
        }
        if (savedInstanceState == null) {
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
            val fragmengt = when(menuItem.itemId){
                R.id.navigation_posts -> PostsFragment()
                R.id.navigation_events -> EventsFragment()
                R.id.navigation_users -> UsersFragment()
                else -> return@setOnItemSelectedListener false
            }
            openRootFragment(fragmengt)
            true
        }
        bottomNavigation.setOnItemReselectedListener { menuItem ->
            supportFragmentManager.popBackStack()
            supportFragmentManager.executePendingTransactions()
        }
    }
}