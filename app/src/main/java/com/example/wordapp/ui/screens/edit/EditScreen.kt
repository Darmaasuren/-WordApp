package com.example.wordapp.ui.screens.edit

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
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
import com.example.vocabularyapp.ui.EditViewModelFactory
import com.example.wordapp.WordApplication
import com.example.wordapp.ui.screens.settings.EditViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditScreen(
    wordId: Int?,
    onNavigateBack: () -> Unit
) {
    val application = LocalContext.current.applicationContext as WordApplication
    val viewModel: EditViewModel = viewModel(
        factory = EditViewModelFactory(application, wordId)
    )

    val mongolianWord by viewModel.mongolianWord.collectAsState()
    val foreignWord by viewModel.foreignWord.collectAsState()
    val isEditMode by viewModel.isEditMode.collectAsState()

    Scaffold (
        topBar = {
            TopAppBar(
                title = { Text(if (isEditMode) "Үг засах" else "Үг нэмэх")},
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
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ){
            OutlinedTextField(
                value = mongolianWord,
                onValueChange = {viewModel.updateMongolianWord(it) },
                label = {Text("Монгол үг")},
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            OutlinedTextField(
                value = foreignWord,
                onValueChange = {viewModel.updateForeignWord(it) },
                label = {Text("Гадаад үг")},
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = {
                    viewModel.saveWord {
                        onNavigateBack()
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = mongolianWord.isNotBlank() && foreignWord.isNotBlank()
            ) {
                Text(if (isEditMode) "Хадгалах" else "Нэмэх")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewEditScreenEditMode() {
    EditScreen(
        wordId = 1,
        onNavigateBack = {}
    )
}