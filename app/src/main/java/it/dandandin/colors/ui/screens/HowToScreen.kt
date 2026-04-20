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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import it.dandandin.colors.R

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
                        Icon(Icons.AutoMirrored.Outlined.ArrowBack, contentDescription = stringResource(R.string.cd_back))
                    }
                },
                title = { Text(stringResource(R.string.howto_title)) },
            )
        },
    ) { padding ->
        LazyColumn(contentPadding = padding) {
            item {
                Column(modifier = Modifier.padding(24.dp)) {
                    HowToSection(
                        title = stringResource(R.string.howto_quiz_title),
                        body = stringResource(R.string.howto_quiz_body),
                    )
                    Spacer(Modifier.height(24.dp))
                    HowToSection(
                        title = stringResource(R.string.howto_modes_title),
                        body = stringResource(R.string.howto_modes_body),
                    )
                    Spacer(Modifier.height(24.dp))
                    HowToSection(
                        title = stringResource(R.string.howto_wrong_title),
                        body = stringResource(R.string.howto_wrong_body),
                    )
                    Spacer(Modifier.height(24.dp))
                    HowToSection(
                        title = stringResource(R.string.howto_colors_title),
                        body = stringResource(R.string.howto_colors_body),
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
