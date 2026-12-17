package ru.netology.nework.users.detail.userWorks

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import ru.netology.nework.R
import ru.netology.nework.posts.detail.PostDetailFragment
import ru.netology.nework.users.detail.userWorks.newW.NewWorkFragment

class WorksFragment : Fragment(R.layout.fragment_works) {
    private lateinit var adapter: WorksAdapter
    private var postsList: List<WorkModel> = emptyList()
    private var isAuthorized = true///Test

    private fun testWorks(): List<WorkModel> {
        return listOf(
            WorkModel(
                isOwnedByMy = true,
                id = 1L,
                companyName = "ООО «Ромашка»",
                experienceStart = "01 03 2023",
                experienceEnd = "15 12 2026",
                jobTitle = "Android-разработчик",
                link = "https://example.com"
            ),
            WorkModel(
                isOwnedByMy = false,
                id = 2L,
                companyName = "ООО «ТехноЛаб»",
                experienceStart = "10 01 2021",
                experienceEnd = "28 02 2023",
                jobTitle = "Junior Android-разработчик",
                link = "https://example.com"
            )
        )
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val works = view.findViewById<RecyclerView>(R.id.works)
        val addWork = view.findViewById<FloatingActionButton>(R.id.addWork)
        adapter = WorksAdapter(
            onWorkClick = { work ->
                val fragment = PostDetailFragment().apply {
                    arguments = Bundle().apply {
                        putSerializable(WorkModel::WORK.get(), work)
                    }
                }
                requireActivity().supportFragmentManager.beginTransaction()
                    .replace(R.id.container, fragment)
                    .addToBackStack(null)
                    .commit()
            },
            onEditClick = { work ->
                val fragment = NewWorkFragment().apply {
                    arguments = Bundle().apply {
                        putSerializable(WorkModel::WORK.get(), work)
                    }
                }
                requireActivity().supportFragmentManager.beginTransaction()
                    .replace(R.id.container, fragment)
                    .addToBackStack(null)
                    .commit()
            },
            onDeleteClick = { work ->
                postsList = postsList.filterNot { currentWork ->
                    currentWork.id == work.id
                }
                adapter.submitList(postsList)
            }
        )
        works.layoutManager = LinearLayoutManager(requireContext())
        works.adapter = adapter
        addWork.setOnClickListener {
            if (isAuthorized) {
                requireActivity().supportFragmentManager.beginTransaction()
                    .replace(R.id.container, NewWorkFragment())
                    .addToBackStack(null)
                    .commit()
            } else {
                Toast.makeText(
                    requireContext(),
                    getString(R.string.login_registration_required),
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
        if (postsList.isEmpty()) {
            postsList = testWorks()
        }
        adapter.submitList(postsList)
    }
}