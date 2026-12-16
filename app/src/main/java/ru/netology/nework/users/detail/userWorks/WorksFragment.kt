package ru.netology.nework.users.detail.userWorks

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import ru.netology.nework.R
import ru.netology.nework.posts.detail.PostDetailFragment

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
                experienceStart = "01 мар 2023",
                experienceEnd = "15 дек 2026",
                jobTitle = "Android-разработчик"
            ),
            WorkModel(
                isOwnedByMy = false,
                id = 2L,
                companyName = "ООО «ТехноЛаб»",
                experienceStart = "10 янв 2021",
                experienceEnd = "28 фев 2023",
                jobTitle = "Junior Android-разработчик"
            )
        )
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val works = view.findViewById<RecyclerView>(R.id.works)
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
            }
        )
        works.layoutManager = LinearLayoutManager(requireContext())
        works.adapter = adapter
        if (postsList.isEmpty()) {
            postsList = testWorks()
        }
        adapter.submitList(postsList)
    }
}