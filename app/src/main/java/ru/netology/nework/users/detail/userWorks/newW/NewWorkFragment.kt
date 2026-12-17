package ru.netology.nework.users.detail.userWorks.newW

import android.content.res.ColorStateList
import android.os.Build
import android.os.Bundle
import android.view.View
import androidx.core.graphics.toColorInt
import androidx.fragment.app.Fragment
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import ru.netology.nework.R
import ru.netology.nework.controller.DateTimeController
import ru.netology.nework.users.detail.userWorks.WorkModel

class NewWorkFragment : Fragment(R.layout.fragment_new_work) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val work = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            arguments?.getSerializable(WorkModel::WORK.get(), WorkModel::class.java)
        } else {
            @Suppress("DEPRECATION")
            arguments?.getSerializable(WorkModel::WORK.get()) as? WorkModel
        }
        val appBar = view.findViewById<MaterialToolbar>(R.id.newWorkAppBar)
        val buttonSave = view.findViewById<MaterialButton>(R.id.newWorkButtonSave)
        val companyName = view.findViewById<TextInputEditText>(R.id.newWorkCompanyName)
        val jobTitle = view.findViewById<TextInputEditText>(R.id.newWorkJobTitle)
        val companyWebsite = view.findViewById<TextInputEditText>(R.id.newWorkCompanyWebsite)
        val buttonDates = view.findViewById<MaterialButton>(R.id.newWorkButtonDates)
        buttonSave.setOnClickListener {
            parentFragmentManager.popBackStack()
        }
        if (work == null) {
            appBar.title = getString(R.string.new_work)
        } else {
            appBar.title = getString(R.string.edit_the_work)
            companyName.setText(work.companyName)
            jobTitle.setText(work.jobTitle)
            companyWebsite.setText(work.link)
            buttonDates.setText(work.experienceStart + " — " + work.experienceEnd)
        }
        val dateTimeController = DateTimeController(parentFragmentManager)
        buttonDates.setOnClickListener {
            buttonDates.isClickable = false
            val defaultColor = buttonDates.backgroundTintList
            val color = "#CF0000"
            buttonDates.backgroundTintList = ColorStateList.valueOf(color.toColorInt())
            if (work == null) {
                dateTimeController.setDateDate("", "") { formatted1, formatted2 ->
                    if (formatted1 != null) {
                        buttonDates.setText(formatted1 + " — " + formatted2)
                    }
                    buttonDates.backgroundTintList = defaultColor
                    buttonDates.isClickable = true
                }
            } else {
                dateTimeController.setDateDate(
                    work.experienceStart,
                    work.experienceEnd
                ) { formatted1, formatted2 ->
                    if (formatted1 != null) {
                        buttonDates.setText(formatted1 + " — " + formatted2)
                    }
                    buttonDates.backgroundTintList = defaultColor
                    buttonDates.isClickable = true
                }
            }
        }
    }
}