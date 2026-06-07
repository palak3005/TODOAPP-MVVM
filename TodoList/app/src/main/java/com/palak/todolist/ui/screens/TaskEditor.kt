package com.palak.todolist.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.palak.todolist.data.room_db.TaskItem
import com.palak.todolist.ui.theme.beige
import com.palak.todolist.ui.theme.green3

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TaskEditorDialog(
    task: TaskItem?,
    onSave: (String) -> Unit,
    onCancel: () -> Unit
) {
    var taskName by remember { mutableStateOf(task?.taskName ?: "") }
    ModalBottomSheet(
        onDismissRequest = { onCancel() },
        containerColor = beige
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 8.dp)
                .padding(8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                if (task == null) "Add New Task" else "Edit Task",
                fontWeight = FontWeight.Bold,
                fontSize = 22.sp
            )

            OutlinedTextField(
                value = taskName,
                onValueChange = { taskName = it },
                modifier = Modifier.fillMaxWidth(),
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedBorderColor = green3,
                    focusedBorderColor = green3,
                    cursorColor = green3,
                    focusedPlaceholderColor = Color.Gray,
                    unfocusedPlaceholderColor = Color.Gray
                    , focusedTextColor = Color.DarkGray,
                    unfocusedTextColor = Color.DarkGray,

                ), maxLines = 1,
                placeholder = { Text("What's need to be done?") },
                shape = RoundedCornerShape(12.dp)
            )

            Button(
                onClick = { onSave(taskName.trim()) },
                enabled = taskName.isNotBlank(),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = green3,
                    contentColor = Color.Black, disabledContainerColor = Color.LightGray, disabledContentColor = Color.White
                )
            ) {
                Text("Save Task", fontSize = 18.sp)
            }

        }
    }
}