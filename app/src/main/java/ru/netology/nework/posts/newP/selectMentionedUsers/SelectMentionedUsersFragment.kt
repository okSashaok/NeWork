package ru.netology.nework.posts.newP.selectMentionedUsers

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton
import ru.netology.nework.MainActivity
import ru.netology.nework.R

class SelectMentionedUsersFragment : Fragment(R.layout.fragment_select_mentioned_users){
    private lateinit var adapter: SelectMentionedUsersAdapter
    private fun testMentionedUsers(): List<SelectMentionedUserModel> {
        val defaultAvatar =
            "android.resource://${requireContext().packageName}/${android.R.drawable.sym_def_app_icon}"
        return listOf(
            SelectMentionedUserModel(
                isOwnedByMy = true,
                id = 1L,
                userName = "Анна Смирнова",
                userAvatar = defaultAvatar,
                userLogin = "@anna_smirnova",
                isSelected = true
            ),
            SelectMentionedUserModel(
                isOwnedByMy = false,
                id = 2L,
                userName = "Иван Петров",
                userAvatar = defaultAvatar,
                userLogin = "@ivan_petrov",
                isSelected = false
            )
        )
    }
    private var selectMentionedUsersList: List<SelectMentionedUserModel> = emptyList()
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val button = view.findViewById<MaterialButton>(R.id.selectUsersButton)
        val selectUsers = view.findViewById<RecyclerView>(R.id.selectUsers)
        adapter = SelectMentionedUsersAdapter(
            onSelectUserClick = { selectMentionedUser ->
                val fragment = SelectMentionedUsersFragment().apply {
                    arguments = Bundle().apply {
                        putSerializable(SelectMentionedUserModel::SELECT_MENTIONED_USER.get(), selectMentionedUser)
                    }
                }
                requireActivity().supportFragmentManager.beginTransaction()
                    .replace(R.id.container, fragment)
                    .addToBackStack(null)
                    .commit()
            }
        )
        button.setOnClickListener {
            parentFragmentManager.popBackStack()
        }
        selectUsers.layoutManager = LinearLayoutManager(requireContext())
        selectUsers.adapter = adapter
        if (selectMentionedUsersList.isEmpty()) {
            selectMentionedUsersList = testMentionedUsers()
        }
        adapter.submitList(selectMentionedUsersList)
    }

    override fun onResume() {
        super.onResume()
        MainActivity.statusAppBar(false, requireContext())
    }

    override fun onPause() {
        super.onPause()
        MainActivity.statusAppBar(true, requireContext())
    }
}