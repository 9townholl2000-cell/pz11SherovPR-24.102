package com.sherov.pz11.logic

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.provider.CalendarContract
import android.widget.Toast

/**
 * Открывает календарь телефона с новым событием на завтра.
 * Сохраняет событие сам календарь, поэтому разрешение на календарь приложению не нужно.
 */
fun addToCalendar(context: Context, task: Task) {
    val start = System.currentTimeMillis() + 24 * 60 * 60 * 1000L
    val intent = Intent(Intent.ACTION_INSERT, CalendarContract.Events.CONTENT_URI)
        .putExtra(CalendarContract.Events.TITLE, task.title)
        .putExtra(CalendarContract.EXTRA_EVENT_BEGIN_TIME, start)
        .putExtra(CalendarContract.EXTRA_EVENT_END_TIME, start + 60 * 60 * 1000L)
    try {
        context.startActivity(intent)
    } catch (_: ActivityNotFoundException) {
        Toast.makeText(context, "На телефоне нет приложения календаря", Toast.LENGTH_SHORT).show()
    }
}
