package ru.netology.nework.users.detail.userWorks

import android.content.Intent
import android.net.Uri
import android.view.View
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.PopupMenu
import android.widget.TextView
import androidx.core.net.toUri
import androidx.core.view.isVisible
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton
import ru.netology.nework.R

class WorkViewHolder(
    itemView: View,
    private val onWorkClick: (WorkModel) -> Unit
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
        jobTitle.text = work.jobTitle
    }
}