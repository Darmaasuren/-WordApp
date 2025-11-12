package com.example.vocabularyapp.ui.main

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.vocabularyapp.ui.MainViewModelFactory
import com.example.wordapp.WordApplication
import com.example.wordapp.ui.screens.main.MainViewModel
import com.example.wordapp.model.Word
import com.example.vocabularyapp.ui.main.components.*
import com.example.wordapp.ui.screens.main.component.LandscapeWordDisplay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(
    onNavigateToAddEdit: (Int?) -> Unit,
    onNavigateToSettings: () -> Unit,
) {
    val application = LocalContext.current.applicationContext as WordApplication
    val viewModel: MainViewModel = viewModel(factory = MainViewModelFactory(application))

    val words by viewModel.words.collectAsState()
    val currentWord by viewModel.currentWord.collectAsState()
    val mongolianVisible by viewModel.mongolianVisible.collectAsState()
    val foreignVisible by viewModel.foreignVisible.collectAsState()

    var showDeleteDialog by remember { mutableStateOf(false) }

    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == android.content.res.Configuration.ORIENTATION_LANDSCAPE

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Үг цээжлэх") },
                actions = {
                    IconButton(onClick = onNavigateToSettings) {
                        Icon(Icons.Default.Settings, contentDescription = "Тохиргоо")
                    }
                }
            )
        },
//        floatingActionButton = {
//            FloatingActionButton(
//                onClick = { onNavigateToAddEdit(null) }
//            ) {
//                Icon(Icons.Default.Add, contentDescription = "Үг нэмэх")
//            }
//        }
    ) { paddingValues ->
        if (words.isEmpty()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
            ) {
                EmptyState(
                    modifier = Modifier.weight(1f)
                )

                Button(
                    onClick = { onNavigateToAddEdit(null) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 16.dp, bottom = 16.dp)
                ) {
                    Text("Үг нэмэх")
                }
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
            ) {
                val baseModifier = Modifier.weight(1f)

                if (isLandscape) {
                    LandscapeWordDisplay(
                        word = currentWord,
                        mongolianVisible = mongolianVisible,
                        foreignVisible = foreignVisible,
                        onMongolianClick = viewModel::toggleMongolianVisibility,
                        onLongClickMongolian = { currentWord?.let { onNavigateToAddEdit(it.id) } },
                        onLongClickForeign = { currentWord?.let { onNavigateToAddEdit(it.id) } },
                        onPrevious = viewModel::previousWord,
                        onNext = viewModel::nextWord,
                        onEdit = { currentWord?.let { onNavigateToAddEdit(it.id) } },
                        onDelete = { showDeleteDialog = true },
                        canNavigate = words.isNotEmpty(),
                        modifier = baseModifier
                    )
                } else {
                    PortraitWordDisplay(
                        word = currentWord,
                        mongolianVisible = mongolianVisible,
                        foreignVisible = foreignVisible,
                        onMongolianClick = viewModel::toggleMongolianVisibility,
                        onLongClickMongolian = { currentWord?.let { onNavigateToAddEdit(it.id) } },
                        onLongClickForeign = { currentWord?.let { onNavigateToAddEdit(it.id) } },
                        onPrevious = viewModel::previousWord,
                        onNext = viewModel::nextWord,
                        onEdit = { currentWord?.let { onNavigateToAddEdit(it.id) } },
                        onDelete = { showDeleteDialog = true },
                        canNavigate = words.isNotEmpty(),
                        modifier = baseModifier
                    )
                }
                Button(
                    onClick = { onNavigateToAddEdit(null) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 16.dp, bottom = 16.dp)
                ) {
                    Text("Үг нэмэх")
                }
            }
        }
    }

    if (showDeleteDialog) {
        DeleteConfirmationDialog(
            onConfirm = {
                currentWord?.let { viewModel.deleteWord(it) }
                showDeleteDialog = false
            },
            onDismiss = { showDeleteDialog = false }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewAddButton() {
    Button(
        onClick = {},
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 16.dp)
    ) {
        Text("Үг нэмэх")
    }
}
