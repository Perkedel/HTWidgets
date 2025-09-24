package com.perkedel.htwidgets

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import com.perkedel.htwidgets.ui.theme.HTWidgetsTheme
import kotlinx.coroutines.flow.Flow
import androidx.core.app.ActivityCompat
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.perkedel.htwidgets.func.createDataStore
import kotlinx.coroutines.flow.map

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val itself = this
            WidgetMuseum(
                context = itself,
                permissionRequests = arrayOf(""),
                activityHandOver = itself,
                dataStorePrefs = createDataStore(itself),
                prefs = createDataStore(itself),
                selectedSaveDir = createDataStore(itself).data.map { it[stringPreferencesKey("saveDir")] ?: "" },
            )
        }
    }
}

@Composable
fun WidgetMuseum(
    context: Context = LocalContext.current,
    permissionRequests: Array<String> = arrayOf(""),
    activityHandOver: ComponentActivity = ComponentActivity(),
    dataStorePrefs: DataStore<Preferences> = createDataStore(context),
    prefs: DataStore<Preferences> = remember { dataStorePrefs },
    selectedSaveDir: Flow<String> = remember { dataStorePrefs.data.map { it[stringPreferencesKey("saveDir")] ?: "" } },
//    anViewModel: HTViewModel = viewModel(),
)
{
    HTWidgetsTheme {
        Navigation(
            permissionRequests = permissionRequests,
            activityHandOver = activityHandOver,
            dataStorePrefs = dataStorePrefs,
            selectedSaveDir = selectedSaveDir,
            prefs = prefs,
//            anViewModel = anViewModel,
        )
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    HTWidgetsTheme {
        Greeting("Android")
    }
}