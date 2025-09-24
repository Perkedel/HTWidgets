@file:OptIn(ExperimentalMaterial3Api::class, ExperimentalSharedTransitionApi::class)

package com.perkedel.htwidgets

import android.appwidget.AppWidgetHost
import android.appwidget.AppWidgetManager
import android.content.Context
import android.content.pm.PackageManager
import android.content.res.Configuration
import android.speech.tts.TextToSpeech
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import android.view.View
import androidx.activity.ComponentActivity
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionLayout
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.hapticfeedback.HapticFeedback
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.tooling.preview.Preview
import com.perkedel.htwidgets.ui.theme.rememberColorScheme
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.Flow
import androidx.core.app.ActivityCompat
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHost
import com.perkedel.htwidgets.func.createDataStore
import com.perkedel.htwidgets.ui.bars.HTWidgetsAppBar
import kotlinx.coroutines.flow.map

@Composable
@Preview
fun Navigation(
    navController: NavHostController = rememberNavController(),
    context: Context = LocalContext.current,
    configuration: Configuration = LocalConfiguration.current,
    pm: PackageManager = context.packageManager,
    haptic: HapticFeedback = LocalHapticFeedback.current,
    dataStorePrefs: DataStore<Preferences> = createDataStore(context),
    prefs: DataStore<Preferences> = remember { dataStorePrefs },
    selectedSaveDir: Flow<String> = remember { dataStorePrefs.data.map { it[stringPreferencesKey("saveDir")] ?: "" } },
//    anViewModel: HTViewModel = rememberSaveable { HTViewModel() },
//    homePagerState: PagerState = rememberPagerState(pageCount = {10}),
//    scaffoldState: ScaffoldState = rememberScaffoldState(),
    coroutineScope: CoroutineScope = rememberCoroutineScope(),
    snackbarHostState: SnackbarHostState = remember { SnackbarHostState() },
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,
    colorScheme: ColorScheme = rememberColorScheme(),
    permissionRequests: Array<String> = arrayOf(""),
//    permissionStates = rememberMultiplePermissionsState(permissionRequests),
    activityHandOver: ComponentActivity = ComponentActivity(),
//    systemUiController: SystemUiController = rememberSystemUiController(),
//    json: Json = Json {
//        // https://coldfusion-example.blogspot.com/2022/03/jetpack-compose-kotlinx-serialization_79.html
//        prettyPrint = true
//        encodeDefaults = true
//    },
    appWidgetManager: AppWidgetManager = AppWidgetManager.getInstance(context),
    appWidgetId: Int = 1,
    appWidgetHost: AppWidgetHost = AppWidgetHost(context, appWidgetId),
//    appWidgetInfo: AppWidgetProviderInfo = appWidgetManager.getAppWidgetInfo(appWidgetId),
//    tts: MutableState<TextToSpeech?> = rememberTextToSpeech(),
    view: View = LocalView.current,
    inspectionMode:Boolean = LocalInspectionMode.current,
//    xrSession = checkNotNull(LocalSession.current),
//    animatedContentTransitionScope: AnimatedContentTransitionScope =
) {
    Surface(
        modifier = Modifier,
        color = when{
            else -> colorScheme.background
        },
    ){
        Scaffold(
            topBar = {
                HTWidgetsAppBar(
                    textTitle = "HT Widgets"
                )
            },
            containerColor = rememberColorScheme().background,
            snackbarHost = {
                // https://developer.android.com/develop/ui/compose/components/snackbar
                // https://youtu.be/_yON9d9if6g?si=l5HVadsldckAuErk
                SnackbarHost(
                    hostState = snackbarHostState
                )
            }
        ) { innerPadding ->
            SharedTransitionLayout {
                NavHost(
                    navController = navController,
                    startDestination = "home",
                    modifier = Modifier.padding(innerPadding),
                ) {
                    composable(
                        route = "home",
                        exitTransition = {
                            when{
                                // https://developer.android.com/develop/ui/compose/animation/composables-modifiers#enter-exit-transition
//                            currentScreen.startsWith("${context.packageName}.data.PageData") ->
                                else ->scaleOut(

                                )
                            }

                        },
                        popEnterTransition = {
                            scaleIn()
                        },
                    ) {
                        Card {
                            Text("HT Widgets")
                            Button(
                                onClick = {}
                            ) {
                                Text("OK")
                            }
                        }
                    }
                }
            }
        }
    }
}