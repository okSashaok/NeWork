package ru.netology.nework

import android.content.Context
import android.os.Bundle
import android.view.MenuItem
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.fragment.app.FragmentManager
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.yandex.mapkit.MapKitFactory
import ru.netology.nework.events.EventsFragment
import ru.netology.nework.posts.PostsFragment
import ru.netology.nework.sing.SingInFragment
import ru.netology.nework.sing.SingUpFragment
import ru.netology.nework.users.UsersFragment
import ru.netology.nework.users.detail.UserDetailFragment

class MainActivity : AppCompatActivity() {
    var appBarItem: MenuItem? = null
    companion object{
        fun statusAppBar(isVisible: Boolean, requireContext: Context){
            val activity = requireContext as FragmentActivity
            val appBar = activity.findViewById<MaterialToolbar>(R.id.appBar)
            appBar.isVisible = isVisible
        }
        fun addFragment(fragment: Fragment, requireContext: Context){
            val activity = requireContext as FragmentActivity
            activity.supportFragmentManager.beginTransaction()
                .replace(R.id.container, fragment)
                .addToBackStack(null)
                .commit()
        }
    }
    private fun restorationActivityAppBarItem() {
        appBarItem?.apply {
            isEnabled = true
            appBarItem = null
        }
    }

    private fun addFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.container, fragment)
            .addToBackStack(null)
            .commit()
    }

    private fun openFragment(fragment: Fragment) {
        supportFragmentManager.popBackStack(null, FragmentManager.POP_BACK_STACK_INCLUSIVE)
        supportFragmentManager.beginTransaction()
            .replace(R.id.container, fragment)
            .commit()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        MapKitFactory.setApiKey(BuildConfig.MAPS_API_KEY)
        MapKitFactory.initialize(this)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { mainView, insets ->
            ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.bottomNavigation)) { bottomNavigationView, insets ->
                ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.container)) { containerView, insets ->
                    val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
                    val navigation = insets.getInsets(WindowInsetsCompat.Type.navigationBars())
                    mainView.setPadding(
                        systemBars.left,
                        systemBars.top,
                        systemBars.right,
                        navigation.bottom
                    )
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
        val main = findViewById<ConstraintLayout>(R.id.main)
        val appBar = findViewById<MaterialToolbar>(R.id.appBar)
        val bottomNavigation = findViewById<BottomNavigationView>(R.id.bottomNavigation)
        appBar.setOnMenuItemClickListener { menuItem ->
            val fragment = when (menuItem.itemId) {
                R.id.action_sign_in -> SingInFragment()
                R.id.action_sign_up -> SingUpFragment()
                R.id.action_profile -> UserDetailFragment()
                else -> return@setOnMenuItemClickListener false
            }
            if(appBarItem != null){
                supportFragmentManager.popBackStack()
                appBarItem?.isEnabled = true
            }
            if (appBarItem != menuItem) {
                appBarItem = menuItem
                menuItem?.isEnabled = false
            }
            addFragment(fragment)
            true
        }
        bottomNavigation.setOnItemSelectedListener { menuItem ->
            bottomNavigation.isClickable = false
            val fragment = when (menuItem.itemId) {
                R.id.navigation_posts -> PostsFragment()
                R.id.navigation_events -> EventsFragment()
                R.id.navigation_users -> UsersFragment()
                else -> return@setOnItemSelectedListener false
            }
            restorationActivityAppBarItem()
            openFragment(fragment)
            bottomNavigation.isClickable = true
            true
        }
        bottomNavigation.setOnItemReselectedListener { menuItem ->
            restorationActivityAppBarItem()
            supportFragmentManager.popBackStack()
        }
    }
}