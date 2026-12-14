package ru.netology.nework.controller

import android.icu.text.SimpleDateFormat
import android.icu.util.Calendar
import androidx.fragment.app.FragmentManager
import com.google.android.material.datepicker.MaterialDatePicker
import com.google.android.material.timepicker.MaterialTimePicker
import com.google.android.material.timepicker.TimeFormat
import java.time.LocalDateTime
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.Date
import java.util.Locale

class DateTimeController(
    private val fragment: FragmentManager
) {
    private val sample = "dd.MM.yyyy HH:mm"
    private var datePicker: MaterialDatePicker<Long>? = null
    private var timePicker: MaterialTimePicker? = null

    private fun processingTimePicker(
        calendar: Calendar,
        onDateTimeSelected: (formatted: String) -> Unit
    ) {
        timePicker = MaterialTimePicker.Builder()
            .setTimeFormat(TimeFormat.CLOCK_24H)
            .setHour(calendar.get(Calendar.HOUR_OF_DAY))
            .setMinute(calendar.get(Calendar.MINUTE))
            .build()
        timePicker?.let { timePicker ->
            timePicker.addOnPositiveButtonClickListener {
                val newCalendar = Calendar.getInstance().apply {
                    set(
                        calendar.get(Calendar.YEAR),
                        calendar.get(Calendar.MONTH),
                        calendar.get(Calendar.DAY_OF_MONTH),
                        timePicker.hour,
                        timePicker.minute
                    )
                }
                onDateTimeSelected(
                    SimpleDateFormat(sample, Locale.getDefault())
                        .format(Date(newCalendar.timeInMillis))
                )
            }
            timePicker.show(fragment, "event_time_picker")
        }
    }

    private fun processingDatePicker(
        calendar: Calendar,
        onDateTimeSelected: (formatted: String) -> Unit
    ) {
        datePicker = MaterialDatePicker.Builder.datePicker()
            .setSelection(calendar.timeInMillis)
            .build()
        datePicker?.let { datePicker ->
            datePicker.addOnPositiveButtonClickListener { millis ->
                var newCalendar = Calendar.getInstance().apply {
                    timeInMillis = millis
                }
                newCalendar = Calendar.getInstance().apply {
                    set(
                        newCalendar.get(Calendar.YEAR),
                        newCalendar.get(Calendar.MONTH),
                        newCalendar.get(Calendar.DAY_OF_MONTH),
                        calendar.get(Calendar.HOUR_OF_DAY),
                        calendar.get(Calendar.MINUTE)
                    )
                }
                processingTimePicker(newCalendar, onDateTimeSelected)
            }
            datePicker.show(fragment, "event_date_picker")
        }
    }

    fun setOnClickListener(dateString: String, onDateTimeSelected: (formatted: String) -> Unit) {
        var calendar: Calendar? = null
        try {
            val formatter = DateTimeFormatter.ofPattern(sample, Locale.getDefault())
            calendar = Calendar.getInstance().apply {
                timeInMillis = LocalDateTime.parse(dateString, formatter)
                    .atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()
            }
        } catch (_: Exception) {
            calendar = Calendar.getInstance()
        }
        processingDatePicker(calendar, onDateTimeSelected)

    }
}