package it.dandandin.japanesecolors

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import it.dandandin.japanesecolors.ui.GameViewModel
import it.dandandin.japanesecolors.ui.GameViewModelFactory
import it.dandandin.japanesecolors.ui.screens.GameScreen
import it.dandandin.japanesecolors.ui.screens.HomeScreen
import it.dandandin.japanesecolors.ui.screens.HowToScreen
import it.dandandin.japanesecolors.ui.theme.JapaneseColorsTheme

private val android.content.Context.dataStore: DataStore<Preferences>
        by preferencesDataStore("japanese_colors")

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JapaneseColorsTheme {
                App(dataStore = dataStore)
            }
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
