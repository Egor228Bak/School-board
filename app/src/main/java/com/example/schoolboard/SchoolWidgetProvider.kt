package com.example.schoolboard

import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import android.widget.RemoteViews

class SchoolWidgetProvider : AppWidgetProvider() {
    override fun onUpdate(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray
    ) {
        for (appWidgetId in appWidgetIds) {
            val views = RemoteViews(context.packageName, R.layout.widget_layout)
            
            // Здесь будет логика времени (для теста ставим заглушку)
            views.setTextViewText(R.id.tv_time, "08:30 - 09:10")
            views.setTextViewText(R.id.tv_subject, "📚 История")
            views.setTextViewText(R.id.tv_next_subject, "Алгебра")
            
            appWidgetManager.updateAppWidget(appWidgetId, views)
        }
    }
}
