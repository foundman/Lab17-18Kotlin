package com.example.lab17kotlin.presentation.notes

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotesScreen(viewModel: NotesViewModel = hiltViewModel()) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) { viewModel.loadNotes() }

    Scaffold(
        topBar = { TopAppBar(title = { Text("Notes (Hilt DI)", fontSize = 20.sp) }) },
        floatingActionButton = {
            FloatingActionButton(onClick = { viewModel.toggleDialog(true) }) {
                Icon(Icons.Default.Add, "Add")
            }
        }
    ) { padding ->
        when {
            uiState.isLoading -> Box(Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) { CircularProgressIndicator() }
            uiState.error != null -> ErrorBox(message = uiState.error!!, onDismiss = viewModel::clearError, onRetry = viewModel::loadNotes, modifier = Modifier.padding(padding))
            uiState.notes.isEmpty() -> Box(Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) { Text("Нет заметок") }
            else -> LazyColumn(Modifier.fillMaxSize().padding(padding), contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(uiState.notes) { note -> NoteCard(note) }
            }
        }
        if (uiState.isDialogOpen) AddNoteDialog(onConfirm = viewModel::addNote, onDismiss = { viewModel.toggleDialog(false) })
    }
}

@Composable private fun ErrorBox(message: String, onDismiss: () -> Unit, onRetry: () -> Unit, modifier: Modifier) =
    AlertDialog(modifier = modifier, onDismissRequest = onDismiss, title = { Text("Ошибка") }, text = { Text(message) },
        confirmButton = { Button(onClick = onRetry) { Text("Повторить") } }, dismissButton = { TextButton(onClick = onDismiss) { Text("Закрыть") } })

@Composable private fun AddNoteDialog(onConfirm: (String, String) -> Unit, onDismiss: () -> Unit) {
    var title by remember { mutableStateOf("") }; var content by remember { mutableStateOf("") }
    AlertDialog(onDismissRequest = onDismiss, title = { Text("Новая заметка") },
        text = { Column { OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("Заголовок") }, modifier = Modifier.fillMaxWidth());
            OutlinedTextField(value = content, onValueChange = { content = it }, label = { Text("Текст") }, modifier = Modifier.fillMaxWidth(), maxLines = 3) } },
        confirmButton = { Button(onClick = { onConfirm(title, content) }, enabled = title.isNotBlank()) { Text("Сохранить") } },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Отмена") } })
}

@Composable private fun NoteCard(note: com.example.lab17kotlin.domain.model.Note) = Card(modifier = Modifier.fillMaxWidth()) {
    Column(Modifier.padding(12.dp)) { Text(note.title, style = MaterialTheme.typography.titleMedium); Text(note.content, style = MaterialTheme.typography.bodySmall, maxLines = 2) }
}