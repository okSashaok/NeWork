package ru.netology.nework.fragment

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import ru.netology.nework.R
import ru.netology.nework.adapter.UsersAdapter
import ru.netology.nework.item.UserModel

class UsersFragment : Fragment(R.layout.fragment_users) {
    private lateinit var adapter: UsersAdapter
    private var postsList: List<UserModel> = emptyList()
    private var isAuthorized = true///Test
    private fun testUsers(): List<UserModel> {
        return listOf(
            UserModel(
                isOwnedByMy = true,
                id = 1L,
                userName = "Анна Смирнова",
                userLogin = "@anna_smirnova",
                userAvatar = "android.resource://${requireContext().packageName}/${android.R.drawable.sym_def_app_icon}",
            ),
            UserModel(
                isOwnedByMy = false,
                id = 2L,
                userName = "Иван Петров",
                userLogin = "@ivan_petrov",
                userAvatar = "android.resource://${requireContext().packageName}/${android.R.drawable.sym_def_app_icon}",
            )
        )
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val users = view.findViewById<RecyclerView>(R.id.users)
        adapter = UsersAdapter(
            onUserClick = { user ->
                val fragment = UserDetailFragment().apply {
                    arguments = Bundle().apply {
                        putSerializable(UserModel::USER.get(), user)
                    }
                }
                requireActivity().supportFragmentManager.beginTransaction()
                    .replace(R.id.container, fragment)
                    .addToBackStack(null)
                    .commit()
            }
        )
        users.layoutManager = LinearLayoutManager(requireContext())
        users.adapter = adapter
        if (postsList.isEmpty()) {
            postsList = testUsers()
        }
        adapter.submitList(postsList)
    }
}