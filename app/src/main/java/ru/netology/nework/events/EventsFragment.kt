package ru.netology.nework.events

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import ru.netology.nework.R
import ru.netology.nework.events.detail.EventDetailFragment
import ru.netology.nework.events.newE.NewEventFragment
import ru.netology.nework.general.AttachmentType
import ru.netology.nework.general.EventType
import ru.netology.nework.general.MapCoordinates

class EventsFragment : Fragment(R.layout.fragment_events) {
    private lateinit var adapter: EventsAdapter
    private var eventsList: List<EventModel> = emptyList()
    private var isAuthorized = true///Test
    private fun testEvents(): List<EventModel> {
        return listOf(
            EventModel(
                isOwnedByMy = true,
                id = 1L,
                authorName = "Анна Смирнова",
                authorAvatar = "android.resource://${requireContext().packageName}/${android.R.drawable.sym_def_app_icon}",
                publicationTime = "03.12.2026 10:30",
                eventTime = "15.12.2026 18:30",
                content = "Офлайн-встреча сообщества разработчиков со ссылкой, спикерами, участниками и координатами.",
                eventType = EventType.OFFLINE,
                isLikedByMy = false,
                likes = 12L,
                link = "https://example.com/event",
                attachmentType = AttachmentType.IMAGE,
                attachmentURL = "android.resource://${requireContext().packageName}/${android.R.drawable.ic_menu_gallery}",
                listParticipants = listOf("@ivan_petrov", "@elena_k", "@anna_smirnova"),
                listSpeakers = listOf("@ivan_petrov"),
                lastWorkplace = "ООО «ТехноЛаб»",
                mapCoordinates = MapCoordinates(latitude = 55.7558, longitude = 37.6173)
            ),
            EventModel(
                isOwnedByMy = false,
                id = 2L,
                authorName = "Иван Петров",
                authorAvatar = "android.resource://${requireContext().packageName}/${android.R.drawable.sym_def_app_icon}",
                publicationTime = "03.12.2026 09:15",
                eventTime = "20.12.2026 19:00",
                content = "Онлайн-митап другого автора без ссылки, вложения и координат.",
                eventType = EventType.ONLINE,
                isLikedByMy = true,
                likes = 4L,
                link = null,
                attachmentType = null,
                attachmentURL = null,
                listParticipants = listOf("@elena_k"),
                listSpeakers = emptyList(),
                lastWorkplace = "В поиске работы",
                mapCoordinates = null
            )
        )
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val events = view.findViewById<RecyclerView>(R.id.events)
        val addEvent = view.findViewById<FloatingActionButton>(R.id.addEvent)
        adapter = EventsAdapter(
            onEventClick = { event ->
                val fragment = EventDetailFragment().apply {
                    arguments = Bundle().apply {
                        putSerializable(EventModel::EVENT.get(), event)
                    }
                }
                requireActivity().supportFragmentManager.beginTransaction()
                    .replace(R.id.container, fragment)
                    .addToBackStack(null)
                    .commit()
            },
            onLikeClick = { event ->
                eventsList = eventsList.map { currentEvent ->
                    if (currentEvent.id == event.id) {
                        val liked = !currentEvent.isLikedByMy
                        val likes = if (liked) {
                            currentEvent.likes + 1L
                        } else {
                            currentEvent.likes - 1L
                        }
                        currentEvent.copy(
                            isLikedByMy = liked,
                            likes = likes
                        )
                    } else {
                        currentEvent
                    }
                }
                adapter.submitList(eventsList)
            },
            onEditClick = { event ->
                val fragment = NewEventFragment().apply {
                    arguments = Bundle().apply {
                        putSerializable(EventModel::EVENT.get(), event)
                    }
                }
                requireActivity().supportFragmentManager.beginTransaction()
                    .replace(R.id.container, fragment)
                    .addToBackStack(null)
                    .commit()
            },
            onDeleteClick = { event ->
                eventsList = eventsList.filterNot { currentEvent ->
                    currentEvent.id == event.id
                }
                adapter.submitList(eventsList)
            }
        )
        events.layoutManager = LinearLayoutManager(requireContext())
        events.adapter = adapter
        addEvent.setOnClickListener {
            if (isAuthorized) {
                requireActivity().supportFragmentManager.beginTransaction()
                    .replace(R.id.container, NewEventFragment())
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
        if (eventsList.isEmpty()) {
            eventsList = testEvents()
        }
        adapter.submitList(eventsList)
    }
}