package com.example.taskify.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.taskify.components.TaskActionButton
import com.example.taskify.components.TaskCard
import com.example.taskify.model.Task
import androidx.compose.runtime.derivedStateOf

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TaskListScreen(
    tasks: SnapshotStateList<Task>,
    onToggleDone: (Task) -> Unit,
    onNavigateToAdd: () -> Unit,
    onNavigateToEdit: (Task) -> Unit
) {
    val snackbarHostState = remember { SnackbarHostState() }

    // logika pengurutan
    val sortedTasks by remember(tasks) {
        derivedStateOf {
            tasks.sortedWith(
                compareBy<Task> { it.isDone } // Tugas selesai tetap di bawah
                    .thenBy { it.id }
            )
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        floatingActionButton = {
            TaskActionButton(onClick = onNavigateToAdd)
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(
                items = sortedTasks,
                key = { it.id }
            ) { task ->
                TaskCard(
                    task = task,
                    onCardClick = onNavigateToEdit,
                    onToggleDone = onToggleDone,
                )
            }
        }

        if (tasks.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Tidak ada tugas. Klik '+' untuk menambah!",
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f)
                )
            }
        }
    }
}