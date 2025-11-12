package com.example.wordapp.ui.screens.settings

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
//import androidx.compose.material3.DisplayMode
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.vocabularyapp.ui.SettingsViewModelFactory
import com.example.wordapp.WordApplication
import com.example.wordapp.data.DisplayMode

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    onNavigateBack: () -> Unit
) {
    val application = LocalContext.current.applicationContext as WordApplication
    val viewModel: SettingsViewModel = viewModel(
        factory = SettingsViewModelFactory(application)
    )

    val userPreferences by viewModel.userPreferences.collectAsState()

    Scaffold (
        topBar = {
            TopAppBar(
                title = { Text("Тохиргоо") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Буцах")
                    }
                }
            )
        }
    ) {  paddingValues ->
        Column (
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ){
            Text(
                text = "Үг харуулах горим",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(16.dp)
            )

            DisplayModeOption (
                title = "Монгол болон гадаад үгийг зэрэг харуулах",
                selected = userPreferences.displayMode == DisplayMode.BOTH,
                onClick = { viewModel.updateDisplayMode(DisplayMode.BOTH)}
            )

            DisplayModeOption(
                title = "Зөвхөн гадаад үгийг харуулах",
                selected = userPreferences.displayMode == DisplayMode.FOREIGN_ONLY,
                onClick = { viewModel.updateDisplayMode(DisplayMode.FOREIGN_ONLY) }
            )

            DisplayModeOption(
                title = "Зөвхөн монгол үгийг харуулах",
                selected = userPreferences.displayMode == DisplayMode.MONGOLIAN_ONLY,
                onClick = { viewModel.updateDisplayMode(DisplayMode.MONGOLIAN_ONLY) }
            )

        }
    }
}


@Composable
fun DisplayModeOption(
    title: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    Row (
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(16.dp)
    ) {
        RadioButton(
            selected = selected,
            onClick = onClick
        )
        Spacer(
            modifier = Modifier
                .width(16.dp)
        )
        Text(
            text = title,
            style = MaterialTheme.typography.bodyLarge
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewDisplayModeOption() {
    DisplayModeOption(
        title = "Монгол болон гадаад үгийг зэрэг харуулах",
        selected = true,
        onClick = {}
    )
}
