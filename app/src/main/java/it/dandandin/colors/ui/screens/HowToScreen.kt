package it.dandandin.colors.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HowToScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                navigationIcon = {
                    IconButton(onClick = {
                        navController.navigate("home") {
                            popUpTo("home") { inclusive = true }
                        }
                    }) {
                        Icon(Icons.AutoMirrored.Outlined.ArrowBack, contentDescription = "Back")
                    }
                },
                title = { Text("How to play") },
            )
        },
    ) { padding ->
        LazyColumn(contentPadding = padding) {
            item {
                Column(modifier = Modifier.padding(24.dp)) {
                    HowToSection(
                        title = "The quiz",
                        body = "A colored rectangle appears on screen. " +
                                "Tap the Japanese word that matches the color shown. " +
                                "Build a streak by answering correctly.",
                    )
                    Spacer(Modifier.height(24.dp))
                    HowToSection(
                        title = "Modes",
                        body = "Switch between Romaji (Latin letters), " +
                                "Hiragana, Katakana, and Kanji using the chips at the bottom. " +
                                "Start with Romaji if you're new to Japanese.",
                    )
                    Spacer(Modifier.height(24.dp))
                    HowToSection(
                        title = "Wrong answers",
                        body = "If you tap the wrong button, the correct answer " +
                                "is highlighted so you can learn from it.",
                    )
                    Spacer(Modifier.height(24.dp))
                    HowToSection(
                        title = "Colors",
                        body = "18 Japanese colors — from everyday words like " +
                                "赤い (Akai, red) and 青い (Aoi, blue) to " +
                                "金色 (Kin'iro, gold) and 銀色 (Giniro, silver).",
                    )
                }
            }
        }
    }
}

@Composable
private fun HowToSection(title: String, body: String) {
    Column {
        Text(title, style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(8.dp))
        Text(body, style = MaterialTheme.typography.bodyMedium)
    }
}
