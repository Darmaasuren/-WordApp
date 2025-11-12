package com.example.vocabularyapp.ui.main.components

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun DeleteConfirmationDialog(
    onConfirm: () -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Устгах уу?") },
        text = { Text("Энэ үгийг устгахдаа итгэлтэй байна уу?") },
        confirmButton = {
            TextButton(onClick = onConfirm) { Text("Устгах") }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Болих") }
        }
    )
}

@Preview(showBackground = true)
@Composable
fun PreviewDeleteConfirmationDialog() {
    DeleteConfirmationDialog(
        onConfirm = {},
        onDismiss = {}
    )
}
