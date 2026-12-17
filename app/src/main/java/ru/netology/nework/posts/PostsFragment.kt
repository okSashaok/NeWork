package ru.netology.nework.posts

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import ru.netology.nework.R
import ru.netology.nework.general.AttachmentType
import ru.netology.nework.general.MapCoordinates
import ru.netology.nework.posts.detail.PostDetailFragment
import ru.netology.nework.posts.newP.NewPostFragment

class PostsFragment : Fragment(R.layout.fragment_posts) {
    private lateinit var adapter: PostsAdapter
    private var postsList: List<PostModel> = emptyList()
    private var isAuthorized = true///Test
    private fun testPosts(): List<PostModel> {
        return listOf(
            PostModel(
                isOwnedByMy = true,
                id = 1L,
                authorName = "Анна Смирнова",
                authorAvatar = "android.resource://${requireContext().packageName}/${android.R.drawable.sym_def_app_icon}",
                publicationTime = "03.12.2026 10:30",
                content = "Пост текущего пользователя со ссылкой, упомянутыми юзерами и координатами.",
                isLikedByMy = false,
                likes = 12L,
                link = "https://example.com",
                attachmentType = AttachmentType.IMAGE,
                attachmentURL = "android.resource://${requireContext().packageName}/${android.R.drawable.ic_menu_gallery}",
                mentionedUsers = listOf("@ivan_petrov", "@elena_k"),
                lastWorkplace = "ООО «ТехноЛаб»",
                mapCoordinates = MapCoordinates(latitude = 55.7558, longitude = 37.6173)
            ),
            PostModel(
                isOwnedByMy = false,
                id = 2L,
                authorName = "Иван Петров",
                authorAvatar = "android.resource://${requireContext().packageName}/${android.R.drawable.sym_def_app_icon}",
                publicationTime = "03.12.2026 09:15",
                content = "Пост другого автора без ссылки, вложения и координат.",
                isLikedByMy = true,
                likes = 4L,
                link = null,
                attachmentType = null,
                attachmentURL = null,
                mentionedUsers = emptyList(),
                lastWorkplace = "В поиске работы",
                mapCoordinates = null
            )
        )
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val posts = view.findViewById<RecyclerView>(R.id.posts)
        val addPost = view.findViewById<FloatingActionButton>(R.id.addPost)
        adapter = PostsAdapter(
            onPostClick = { post ->
                val fragment = PostDetailFragment().apply {
                    arguments = Bundle().apply {
                        putSerializable(PostModel::POST.get(), post)
                    }
                }
                requireActivity().supportFragmentManager.beginTransaction()
                    .replace(R.id.container, fragment)
                    .addToBackStack(null)
                    .commit()
            },
            onLikeClick = { post ->
                postsList = postsList.map { currentPost ->
                    if (currentPost.id == post.id) {
                        val liked = !currentPost.isLikedByMy
                        val likes = if (liked) {
                            currentPost.likes + 1L
                        } else {
                            currentPost.likes - 1L
                        }
                        currentPost.copy(
                            isLikedByMy = liked,
                            likes = likes
                        )
                    } else {
                        currentPost
                    }
                }
                adapter.submitList(postsList)
            },
            onEditClick = { post ->
                val fragment = NewPostFragment().apply {
                    arguments = Bundle().apply {
                        putSerializable(PostModel::POST.get(), post)
                    }
                }
                requireActivity().supportFragmentManager.beginTransaction()
                    .replace(R.id.container, fragment)
                    .addToBackStack(null)
                    .commit()
            },
            onDeleteClick = { post ->
                postsList = postsList.filterNot { currentPost ->
                    currentPost.id == post.id
                }
                adapter.submitList(postsList)
            }
        )
        posts.layoutManager = LinearLayoutManager(requireContext())
        posts.adapter = adapter
        addPost.setOnClickListener {
            if (isAuthorized) {
                requireActivity().supportFragmentManager.beginTransaction()
                    .replace(R.id.container, NewPostFragment())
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
            postsList = testPosts()
        }
        adapter.submitList(postsList)
    }
}