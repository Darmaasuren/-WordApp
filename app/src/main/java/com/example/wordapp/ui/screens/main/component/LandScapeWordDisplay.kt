package com.example.wordapp.ui.screens.main.component

import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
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
fun LandscapeWordDisplay(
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
        modifier = modifier.padding(16.dp)
    ) {
        Row(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Card(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .combinedClickable(
                        onClick = onMongolianClick,
                        onLongClick = onLongClickMongolian
                    ),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    if (mongolianVisible && word != null) {
                        Text(
                            text = word.mongolianWord,
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center
                        )
                    } else {
                        Text(
                            text = "? ? ?",
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.5f)
                        )
                    }
                }
            }

            Card(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .combinedClickable(
                        onClick = {},
                        onLongClick = onLongClickForeign
                    ),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.secondaryContainer
                )
            ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    if (foreignVisible && word != null) {
                        Text(
                            text = word.foreignWord,
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center
                        )
                    } else {
                        Text(
                            text = "? ? ?",
                            fontSize = 24.sp,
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

@Preview(showBackground = true, name = "Landscape Word Display Preview")
@Composable
fun PreviewLandscapeWordDisplay() {
    MaterialTheme {
        LandscapeWordDisplay(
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
