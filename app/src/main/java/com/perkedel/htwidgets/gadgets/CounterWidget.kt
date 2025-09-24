@file:OptIn(ExperimentalGlancePreviewApi::class)

package com.perkedel.htwidgets.gadgets

import android.annotation.SuppressLint
import android.appwidget.AppWidgetManager
import android.content.Context
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import androidx.glance.*
import androidx.glance.action.ActionParameters
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetReceiver
import androidx.glance.appwidget.action.ActionCallback
import androidx.glance.appwidget.action.actionRunCallback
import androidx.glance.appwidget.state.updateAppWidgetState
import androidx.glance.layout.Alignment
import androidx.glance.layout.Column
import androidx.glance.layout.fillMaxSize
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import androidx.glance.unit.ColorProvider
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.action.clickable
import androidx.glance.appwidget.GlanceAppWidgetManager
import androidx.glance.appwidget.LocalAppWidgetOptions
import androidx.glance.appwidget.provideContent
//import androidx.glance.appwidget.preview.
import androidx.glance.appwidget.state.updateAppWidgetState
import androidx.glance.background
import androidx.glance.color.ColorProviders
import androidx.glance.currentState
import androidx.glance.layout.Box
import androidx.glance.layout.Column
import androidx.glance.layout.Row
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.fillMaxWidth
import androidx.glance.layout.padding
import androidx.glance.layout.width
import androidx.glance.layout.wrapContentSize
import androidx.glance.preview.ExperimentalGlancePreviewApi
import androidx.glance.preview.Preview
import com.perkedel.htwidgets.gadgets.CounterWidget.countKey
import com.perkedel.htwidgets.gadgets.CounterWidget.nameKey
import com.perkedel.htwidgets.ui.theme.glanceColorScheme
import com.perkedel.htwidgets.ui.theme.rememberColorScheme
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

// Yoink
// https://youtu.be/bhrN7yFG0D4 Philip Lackner
// https://github.com/philipplackner/WidgetsWithCompose

object CounterWidget : GlanceAppWidget() {

    val Context.CounterWidgetDataStore by preferencesDataStore("CounterWidget")
    val countKey: Preferences.Key<Int> = intPreferencesKey("countSample")
    val nameKey: Preferences.Key<String> = stringPreferencesKey("nameSample")
//    val colors = ColorProviders(
//        light = lightColorScheme,
//        dark = darkColorScheme,
//    )

//    @SuppressLint("RestrictedApi")
    @SuppressLint("RestrictedApi")
    @Composable
    fun Content(
        context: Context = LocalContext.current,
        isPreview: Boolean = false,
        widgetCategory: Int = 0,
        glanceId: GlanceId? = null,
    ){
        SimpleCounterContent(
            context = context,
            isPreview = isPreview,
            widgetCategory = widgetCategory,
            glanceId = glanceId,
        )
    }

    @Composable
    fun NewContent(
        isPreview: Boolean = false,
        widgetCategory: Int = 0,
        count: Int? = 0,
    ){
        Column(
            modifier = GlanceModifier
                .fillMaxSize()
                .background(Color.DarkGray)
            ,
            verticalAlignment = Alignment.Vertical.CenterVertically,
            horizontalAlignment = Alignment.Horizontal.CenterHorizontally,
        ) {
//            Text(
//                text = if(isPreview) "123" else count.toString(),
//                style = TextStyle(
//                    fontWeight = FontWeight.Medium,
////                    color = ColorProvider(rememberColorScheme().primary),
//                    fontSize = 26.sp
//                )
//            )
        }
    }

    override suspend fun provideGlance(context: Context, id: GlanceId) {
//        val count = currentState(key = countKey) ?: 0
        val store = context.CounterWidgetDataStore
        val initial = store.data.first()
        provideContent {
            val widgetCategory = LocalAppWidgetOptions.current.getInt(
                AppWidgetManager.OPTION_APPWIDGET_HOST_CATEGORY
            )
            val data by store.data.collectAsState(initial)
            val scope = rememberCoroutineScope()
            GlanceTheme(
//                color = LocalColors.current
            ) {
                Content(context = context, isPreview = false, widgetCategory = widgetCategory, glanceId = id)
//            Text(
//                text = "Hello ${data[countKey]}",
//                modifier =
//                    GlanceModifier.clickable("changeName") {
//                        scope.launch {
//                            store.updateData {
//                                it.toMutablePreferences().apply { set(countKey, 1) }
//                            }
//                        }
//                    },
//            )
//            NewContent(isPreview = false, widgetCategory = widgetCategory, count = data[countKey])
            }

        }
    }

    override suspend fun providePreview(context: Context, widgetCategory: Int) {
//        super.providePreview(context, widgetCategory)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.VANILLA_ICE_CREAM) {
            GlanceAppWidgetManager(context).setWidgetPreviews(SimpleCounterWidgetReceiver::class)
        }
        provideContent {
            GlanceTheme(

            ){
                Content(context = context, isPreview = true, widgetCategory = widgetCategory)
//            Text(
//                "1243132"
//            )
            }

        }
    }

}

@Preview(widthDp = 200, heightDp = 150)
@Composable
fun SimpleCounterContent(
    context: Context = LocalContext.current,
    isPreview: Boolean = true,
    widgetCategory: Int = 0,
    glanceId: GlanceId? = null,
) {
    val count = currentState(key = countKey) ?: 0
    val name = currentState(key = nameKey) ?: "anCounter"
//        val count =  0
    // https://stackoverflow.com/a/77000287
    val id:Int = glanceId?.let { GlanceAppWidgetManager(context).getAppWidgetId(it) } ?: -1
//    rememberCorou
//    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.VANILLA_ICE_CREAM) {
//        GlanceAppWidgetManager(context).setWidgetPreviews(SimpleCounterWidgetReceiver::class)
//    }
    Column(
        modifier = GlanceModifier
            .fillMaxSize()
//                .background(glanceColorScheme(darkTheme = true).surface)
//                .background(Color.DarkGray)
//                .background(ColorProvider(Color.DarkGray))
            .background(GlanceTheme.colors.surface)
            .padding(16.dp)
        ,
        verticalAlignment = Alignment.Vertical.CenterVertically,
        horizontalAlignment = Alignment.Horizontal.CenterHorizontally,
    ) {
        Row(
            modifier = GlanceModifier
                .wrapContentSize()
            ,
        ) {
            Text(
                modifier = GlanceModifier

                ,
                text = "#${if (id>=0) id else "???"}: $name",
                style = TextStyle(
                    color = GlanceTheme.colors.secondary,
                )
            )
        }

        Box(
            modifier = GlanceModifier
                .defaultWeight()
            ,
            contentAlignment = Alignment.Center,
        ) {
            Text(
                modifier = GlanceModifier

                ,
                text = if(isPreview) "123" else count.toString(),
                style = TextStyle(
                    fontWeight = FontWeight.Medium,
//                    color = ColorProvider(glanceColorScheme(darkTheme = true).onSurface),
                    color = GlanceTheme.colors.onSurface,
                    fontSize = 26.sp
//                        fontSize = 26.em
                )
            )
        }
        Row(
            modifier = GlanceModifier
                .fillMaxWidth()
            ,
        ) {
            Button(
                modifier = GlanceModifier
                ,
                text = "-",
                onClick = actionRunCallback(DecrementActionCallback::class.java)
            )
            Button(
                modifier = GlanceModifier
                    .defaultWeight()
                ,
                text = "+",
                onClick = actionRunCallback(IncrementActionCallback::class.java)
            )

        }
    }
}

class SimpleCounterWidgetReceiver: GlanceAppWidgetReceiver() {
    override val glanceAppWidget: GlanceAppWidget
        get() = CounterWidget
}

class IncrementActionCallback: ActionCallback {
    override suspend fun onAction(
        context: Context,
        glanceId: GlanceId,
        parameters: ActionParameters
    ) {
        updateAppWidgetState(context, glanceId) { prefs ->
            val currentCount = prefs[countKey]
            if(currentCount != null) {
                prefs[countKey] = currentCount + 1
            } else {
                prefs[countKey] = 1
            }
        }
        CounterWidget.update( context, glanceId)
    }
}

class DecrementActionCallback: ActionCallback {
    override suspend fun onAction(
        context: Context,
        glanceId: GlanceId,
        parameters: ActionParameters
    ) {
        updateAppWidgetState(context, glanceId) { prefs ->
            val currentCount = prefs[countKey]
            if(currentCount != null) {
                prefs[countKey] = currentCount - 1
            } else {
                prefs[countKey] = 1
            }
        }
        CounterWidget.update(context, glanceId)
    }
}