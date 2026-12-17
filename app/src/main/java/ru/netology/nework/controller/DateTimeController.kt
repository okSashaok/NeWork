package ru.netology.nework.controller

import android.icu.text.SimpleDateFormat
import android.icu.util.Calendar
import androidx.fragment.app.FragmentManager
import com.google.android.material.datepicker.MaterialDatePicker
import com.google.android.material.timepicker.MaterialTimePicker
import com.google.android.material.timepicker.TimeFormat
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.ZoneId
import java.time.ZoneOffset
import java.time.format.DateTimeFormatter
import java.util.Date
import java.util.Locale

class DateTimeController(
    private val fragment: FragmentManager
) {
    private val dateTimeSample = "dd.MM.yyyy HH:mm"
    private var datePicker: MaterialDatePicker<Long>? = null
    private var timePicker: MaterialTimePicker? = null
    private var dateRangePicker: MaterialDatePicker<androidx.core.util.Pair<Long, Long>>? = null

    private fun processingTimePicker(
        calendar: Calendar,
        onDateTimeSelected: (formatted: String?) -> Unit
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
                    SimpleDateFormat(dateTimeSample, Locale.getDefault())
                        .format(Date(newCalendar.timeInMillis))
                )
            }
            timePicker.addOnNegativeButtonClickListener {
                onDateTimeSelected(null)
            }
            timePicker.addOnCancelListener {
                onDateTimeSelected(null)
            }
            timePicker.show(fragment, "event_time_picker")
        }
    }

    private fun processingDatePicker(
        calendar: Calendar,
        onDateTimeSelected: (formatted: String?) -> Unit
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
            datePicker.addOnNegativeButtonClickListener {
                onDateTimeSelected(null)
            }
            datePicker.addOnCancelListener {
                onDateTimeSelected(null)
            }
            datePicker.show(fragment, "event_date_picker")
        }
    }

    private fun getDate(sample: String, dateString: String): Calendar {
        return try {
            val formatter = DateTimeFormatter.ofPattern(sample, Locale.getDefault())
            Calendar.getInstance().apply {
                timeInMillis = LocalDate.parse(dateString, formatter)
                    .atStartOfDay(ZoneOffset.UTC).toInstant().toEpochMilli()
            }
        } catch (_: Exception) {
            Calendar.getInstance()
        }
    }

    fun setDateTime(dateTimeString: String, onDateTimeSelected: (formatted: String?) -> Unit) {
        val calendar = try {
            val formatter = DateTimeFormatter.ofPattern(dateTimeSample, Locale.getDefault())
            Calendar.getInstance().apply {
                timeInMillis = LocalDateTime.parse(dateTimeString, formatter)
                    .atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()
            }
        } catch (_: Exception) {
            Calendar.getInstance()
        }
        processingDatePicker(calendar, onDateTimeSelected)
    }

    fun setDateDate(
        date1String: String,
        date2String: String,
        onDateDateTimeSelected: (date1: String?, date2: String?) -> Unit
    ) {
        val dateSample = "dd MM yyyy"
        val calendar1 = getDate(dateSample, date1String)
        val calendar2 = getDate(dateSample, date2String)
        dateRangePicker = MaterialDatePicker.Builder.dateRangePicker()
            .setSelection(androidx.core.util.Pair(calendar1.timeInMillis, calendar2.timeInMillis))
            .build()
        dateRangePicker?.let { dateRangePicker ->
            dateRangePicker.addOnPositiveButtonClickListener { millisPair ->
                val formatter = SimpleDateFormat(dateSample, Locale.getDefault())
                onDateDateTimeSelected(
                    formatter.format(Date(millisPair.first)),
                    formatter.format(Date(millisPair.second))
                )
            }
            dateRangePicker.addOnNegativeButtonClickListener {
                onDateDateTimeSelected(null, null)
            }
            dateRangePicker.addOnCancelListener {
                onDateDateTimeSelected(null, null)
            }
            dateRangePicker.show(fragment, "event_date_range_picker")
        }
    }
}