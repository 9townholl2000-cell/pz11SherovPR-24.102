package com.sherov.pz11.ui

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.sherov.pz11.R
import com.sherov.pz11.logic.MAX_TITLE_LENGTH
import com.sherov.pz11.logic.Task
import com.sherov.pz11.logic.addToCalendar
import com.sherov.pz11.logic.checkTitle
import com.sherov.pz11.ui.theme.Pz11Theme

/** Главный экран: ввод задачи, счётчик и список задач. */
@Composable
fun TaskScreen() {
    val context = LocalContext.current
    var taskName by remember { mutableStateOf("") }
    val tasks = remember { mutableStateListOf<Task>() }
    var nextId by remember { mutableIntStateOf(1) }
    val completedCount = tasks.count { it.completed }

    fun addTask() {
        val error = checkTitle(taskName)
        if (error != null) {
            Toast.makeText(context, error, Toast.LENGTH_SHORT).show()
            return
        }
        tasks.add(Task(id = nextId, title = taskName.trim()))
        nextId++
        taskName = ""
    }

    Scaffold { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            Text("Мои задачи", style = MaterialTheme.typography.headlineLarge)
            Spacer(Modifier.height(16.dp))

            OutlinedTextField(
                value = taskName,
                // Не даём ввести больше MAX_TITLE_LENGTH символов
                onValueChange = { taskName = it.take(MAX_TITLE_LENGTH) },
                label = { Text("Введите задачу") },
                supportingText = { Text("${taskName.length}/$MAX_TITLE_LENGTH") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(8.dp))
            Button(onClick = ::addTask, modifier = Modifier.fillMaxWidth()) {
                Text("Добавить задачу")
            }
            Spacer(Modifier.height(16.dp))

            Text(
                "Выполнено: $completedCount из ${tasks.size}",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.secondary
            )
            Spacer(Modifier.height(12.dp))

            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(items = tasks, key = { it.id }) { task ->
                    TaskItem(
                        task = task,
                        onCheckedChange = { checked ->
                            val index = tasks.indexOfFirst { it.id == task.id }
                            if (index != -1) tasks[index] = task.copy(completed = checked)
                        },
                        onDelete = { tasks.removeAll { it.id == task.id } },
                        onCalendar = { addToCalendar(context, task) }
                    )
                }
            }
        }
    }
}

/** Карточка задачи: флажок, название, кнопки календаря и удаления. */
@Composable
private fun TaskItem(
    task: Task,
    onCheckedChange: (Boolean) -> Unit,
    onDelete: () -> Unit,
    onCalendar: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(checked = task.completed, onCheckedChange = onCheckedChange)
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    task.title,
                    style = MaterialTheme.typography.bodyLarge,
                    textDecoration = if (task.completed) TextDecoration.LineThrough else TextDecoration.None
                )
                Text(
                    if (task.completed) "Выполнено" else "Новая",
                    style = MaterialTheme.typography.labelMedium,
                    color = if (task.completed) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.tertiary
                )
            }
            IconButton(onClick = onCalendar) {
                Icon(painterResource(R.drawable.ic_calendar), contentDescription = "Добавить в календарь")
            }
            IconButton(onClick = onDelete) {
                Icon(
                    painterResource(R.drawable.ic_delete),
                    contentDescription = "Удалить",
                    tint = MaterialTheme.colorScheme.error
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun TaskScreenPreview() {
    Pz11Theme { TaskScreen() }
}
