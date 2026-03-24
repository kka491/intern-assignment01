package ru.kostriukova.feature

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.koin.compose.koinInject
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import ru.kostriukova.model.domain.TodoFilter

private val GreenPrimary = Color(0xFF277A2A)

@Composable
fun TodoScreen(viewModel: TodoViewModel = koinInject()) {

    val state by viewModel.state.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(GreenPrimary),
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 14.dp, horizontal = 16.dp),
        ) {
            Text(
                text = "Todo List - Список задач",
                fontSize = 22.sp,
                color = Color.White,
                fontWeight = FontWeight.Medium,
            )
        }

        Spacer(modifier = Modifier.fillMaxWidth().height(20.dp))

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    color = Color.White,
                    shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp),
                )
                .padding(8.dp),
        ) {
            Column {

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedTextField(
                        value = state.inputText,
                        onValueChange = viewModel::onInputChanged,
                        modifier = Modifier.weight(1f),
                        placeholder = { Text("Новая задача") },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = GreenPrimary,
                            unfocusedBorderColor = Color.Gray.copy(alpha = 0.5f),
                            focusedLabelColor = GreenPrimary,
                        ),
                        singleLine = true,
                    )

                    Button(
                        onClick = viewModel::onAddClicked,
                        colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary),
                        shape = RoundedCornerShape(8.dp),
                        ) {
                        Text("Добавить", color = Color.White)
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Выполнено: ${state.completedCount} / ${state.totalCount}",
                    fontWeight = FontWeight.Medium,
                    color = Color.DarkGray,
                )

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    FilterButton(
                        text = "Все",
                        selected = state.filter == TodoFilter.ALL,
                        onClick = { viewModel.onFilterChanged(TodoFilter.ALL) },
                        activeColor = GreenPrimary,
                    )
                    FilterButton(
                        text = "Активные",
                        selected = state.filter == TodoFilter.ACTIVE,
                        onClick = { viewModel.onFilterChanged(TodoFilter.ACTIVE) },
                        activeColor = GreenPrimary,
                    )
                    FilterButton(
                        text = "Выполненные",
                        selected = state.filter == TodoFilter.COMPLETED,
                        onClick = { viewModel.onFilterChanged(TodoFilter.COMPLETED) },
                        activeColor = GreenPrimary,
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    items(state.todos) { todo ->
                        TodoItemRow(
                            title = todo.title,
                            isCompleted = todo.isCompleted,
                            onCheckedChange = { viewModel.onToggleClicked(todo.id) },
                            onDelete = { viewModel.onDeleteClicked(todo.id) },
                        )
                    }
                }
            }
        }
    }
}


@Composable
fun TodoItemRow(
    title: String,
    isCompleted: Boolean,
    onCheckedChange: () -> Unit,
    onDelete: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .background(Color(0xFFF5F5F5), RoundedCornerShape(8.dp))
            .padding(horizontal = 12.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = androidx.compose.ui.Alignment.CenterVertically,
    ) {
        Row(
            verticalAlignment = androidx.compose.ui.Alignment.CenterVertically,
            modifier = Modifier.weight(1f),
        ) {
            Checkbox(
                checked = isCompleted,
                onCheckedChange = { onCheckedChange() },
                colors = CheckboxDefaults.colors(checkedColor = GreenPrimary),
            )

            Spacer(modifier = Modifier.width(8.dp))

            Text(
                text = title,
                color = if (isCompleted) Color.Gray else Color.Black,
                fontWeight = if (isCompleted) FontWeight.Normal else FontWeight.Medium,
            )
        }

        IconButton(
            onClick = onDelete,
            colors = IconButtonDefaults.iconButtonColors(
                contentColor = Color.Red.copy(alpha = 0.8f)
            )
        ) {
            Icon(
                imageVector = Icons.Default.Delete,
                contentDescription = "Удалить задачу",
                modifier = Modifier.size(20.dp),
            )
        }
    }
}


@Composable
fun FilterButton(
    text: String,
    selected: Boolean,
    onClick: () -> Unit,
    activeColor: Color = GreenPrimary,
) {
    if (selected) {
        Button(
            onClick = onClick,
            colors = ButtonDefaults.buttonColors(containerColor = activeColor),
            shape = RoundedCornerShape(20.dp),
            modifier = Modifier.height(36.dp),
        ) {
            Text(text, color = Color.White, fontWeight = FontWeight.Medium)
        }
    } else {
        OutlinedButton(
            onClick = onClick,
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = Color.Gray,
            ),
            border = androidx.compose.foundation.BorderStroke(1.dp, activeColor.copy(alpha = 0.5f)),
            shape = RoundedCornerShape(20.dp),
            modifier = Modifier.height(36.dp),
        ) {
            Text(text, fontWeight = FontWeight.Medium)
        }
    }
}