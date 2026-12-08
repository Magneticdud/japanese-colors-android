package it.dandandin.colors

import android.os.Bundle
import android.view.MotionEvent
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import it.dandandin.colors.ui.GameViewModel
import it.dandandin.colors.ui.GameViewModelFactory
import it.dandandin.colors.ui.screens.GameScreen
import it.dandandin.colors.ui.screens.HomeScreen
import it.dandandin.colors.ui.screens.HowToScreen
import it.dandandin.colors.ui.theme.JapaneseColorsTheme

private val android.content.Context.dataStore: DataStore<Preferences>
        by preferencesDataStore("japanese_colors")

class MainActivity : ComponentActivity() {
    private val carPalmWorkaround by lazy { CarPalmRejectionWorkaround(this) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JapaneseColorsTheme {
                App(dataStore = dataStore)
            }
        }
    }

    override fun dispatchTouchEvent(ev: MotionEvent): Boolean {
        val processed = carPalmWorkaround.process(ev)
        return try {
            super.dispatchTouchEvent(processed)
        } finally {
            carPalmWorkaround.recycleIfCopy(ev, processed)
        }
    }
}

@Composable
private fun App(dataStore: DataStore<Preferences>) {
    val navController = rememberNavController()
    val gameViewModel: GameViewModel = viewModel(factory = GameViewModelFactory(dataStore))

    NavHost(navController = navController, startDestination = "home") {
        composable("home") { HomeScreen(navController) }
        composable("game") { GameScreen(navController, gameViewModel) }
        composable("howto") { HowToScreen(navController) }
    }
}
