package ru.netology.nework.users.detail

import android.os.Build
import android.os.Bundle
import android.view.View
import android.widget.FrameLayout
import android.widget.TextView
import androidx.core.net.toUri
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.appbar.AppBarLayout
import com.google.android.material.imageview.ShapeableImageView
import com.google.android.material.tabs.TabLayout
import ru.netology.nework.MainActivity
import ru.netology.nework.R
import ru.netology.nework.posts.PostsFragment
import ru.netology.nework.users.UserModel

class UserDetailFragment : Fragment(R.layout.fragment_user_detail) {
    private var fragmentOpened: Boolean = false
    private fun openFragment(index: Int){
        val fragment = when (index) {
            0 -> PostsFragment()
            1 -> return
            else -> return
        }
        childFragmentManager.beginTransaction()
            .replace(R.id.detailUserContainer, fragment)
            .commit()
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val user = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            arguments?.getSerializable(UserModel::USER.get(), UserModel::class.java)
        } else {
            @Suppress("DEPRECATION")
            arguments?.getSerializable(UserModel::USER.get()) as? UserModel
        }
        user ?: return
        val appBarLayout = view.findViewById<AppBarLayout>(R.id.detailUserAppBarLayout)
        val avatar = view.findViewById<ShapeableImageView>(R.id.detailUserAvatar)
        val name = view.findViewById<TextView>(R.id.detailUserName)
        val login = view.findViewById<TextView>(R.id.detailUserLogin)
        val tabLayout = view.findViewById<TabLayout>(R.id.detailUserTabLayout)
        avatar.setImageURI(user.userAvatar.toUri())
        name.text = user.userName
        login.text = user.userLogin
        if (fragmentOpened) {
            appBarLayout.setExpanded(false)
        } else {
            openFragment(tabLayout.selectedTabPosition)
            fragmentOpened = true
        }
        tabLayout.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener{
            override fun onTabReselected(tab: TabLayout.Tab) {
                openFragment(tab.position)
            }

            override fun onTabSelected(tab: TabLayout.Tab) {
                openFragment(tab.position)
            }

            override fun onTabUnselected(p0: TabLayout.Tab?) {
                TODO("Not yet implemented")
            }
        })
        tabLayout.setOnClickListener {
            val fragment = when (tabLayout.selectedTabPosition) {
                0 -> PostsFragment()
                1 -> Fragment()
                else -> return@setOnClickListener
            }
            childFragmentManager.beginTransaction()
                .replace(R.id.detailUserContainer, fragment)
                .commit()
        }
    }
}