package ru.netology.nework.users.detail.userWorks

import android.view.View
import android.widget.ImageButton
import android.widget.PopupMenu
import android.widget.TextView
import androidx.core.view.isVisible
import androidx.recyclerview.widget.RecyclerView
import ru.netology.nework.R

class WorkViewHolder(
    itemView: View,
    private val onWorkClick: (WorkModel) -> Unit,
    private val onEditClick: (WorkModel) -> Unit,
    private val onDeleteClick: (WorkModel) -> Unit
) : RecyclerView.ViewHolder(itemView) {
    private val companyName = itemView.findViewById<TextView>(R.id.workCompanyName)
    private val experience = itemView.findViewById<TextView>(R.id.workExperience)
    private val workMenu = itemView.findViewById<ImageButton>(R.id.workMenu)
    private val jobTitle = itemView.findViewById<TextView>(R.id.workJobTitle)
    fun bind(work: WorkModel) {
        itemView.setOnClickListener {
            onWorkClick(work)
        }
        companyName.text = work.companyName
        experience.text = work.experienceStart + "—" + work.experienceEnd
        workMenu.isVisible = work.isOwnedByMy
        workMenu.setOnClickListener { anchor ->
            PopupMenu(anchor.context, anchor).apply {
                inflate(R.menu.post_item_menu)
                setOnMenuItemClickListener { item ->
                    when (item.itemId) {
                        R.id.action_edit_post -> {
                            onEditClick(work)
                            true
                        }

                        R.id.action_delete_post -> {
                            onDeleteClick(work)
                            true
                        }

                        else -> false
                    }
                }
                show()
            }
        }
        jobTitle.text = work.jobTitle
    }
}