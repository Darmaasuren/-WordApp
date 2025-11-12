package com.example.vocabularyapp.ui.main.components

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.wordapp.model.Word

@Composable
fun PortraitWordDisplay(
    word: Word?,
    mongolianVisible: Boolean,
    foreignVisible: Boolean,
    onMongolianClick: () -> Unit,
    onLongClickMongolian: () -> Unit,
    onLongClickForeign: () -> Unit,
    onPrevious: () -> Unit,
    onNext: () -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit,
    canNavigate: Boolean,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.padding(16.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .combinedClickable(
                        onClick = onMongolianClick,
                        onLongClick = onLongClickMongolian
                    ),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(32.dp),
                    contentAlignment = Alignment.Center
                ) {
                    if (mongolianVisible && word != null) {
                        Text(
                            text = word.mongolianWord,
                            fontSize = 28.sp,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center
                        )
                    } else {
                        Text(
                            text = "? ? ?",
                            fontSize = 28.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.5f)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .combinedClickable(
                        onClick = {},
                        onLongClick = onLongClickForeign
                    ),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.secondaryContainer
                )
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(32.dp),
                    contentAlignment = Alignment.Center
                ) {
                    if (foreignVisible && word != null) {
                        Text(
                            text = word.foreignWord,
                            fontSize = 28.sp,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center
                        )
                    } else {
                        Text(
                            text = "? ? ?",
                            fontSize = 28.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.5f)
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            IconButton(
                onClick = onPrevious,
                enabled = canNavigate
            ) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Өмнөх")
            }

            Row {
                IconButton(
                    onClick = onEdit,
                    enabled = canNavigate
                ) {
                    Icon(Icons.Default.Edit, contentDescription = "Засах")
                }

                IconButton(
                    onClick = onDelete,
                    enabled = canNavigate
                ) {
                    Icon(Icons.Default.Delete, contentDescription = "Устгах")
                }
            }

            IconButton(
                onClick = onNext,
                enabled = canNavigate
            ) {
                Icon(Icons.Default.ArrowForward, contentDescription = "Дараах")
            }
        }
    }
}

@Preview(showBackground = true, name = "Portrait Word Display Preview")
@Composable
fun PreviewPortraitWordDisplay() {
    MaterialTheme {
        PortraitWordDisplay(
            word = Word(
                id = 1,
                mongolianWord = "ном",
                foreignWord = "book"
            ),
            mongolianVisible = true,
            foreignVisible = true,
            onMongolianClick = {},
            onLongClickMongolian = {},
            onLongClickForeign = {},
            onPrevious = {},
            onNext = {},
            onEdit = {},
            onDelete = {},
            canNavigate = true
        )
    }
}

