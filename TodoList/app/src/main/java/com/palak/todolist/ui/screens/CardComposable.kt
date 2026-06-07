package com.palak.todolist.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckBox
import androidx.compose.material.icons.filled.CheckBoxOutlineBlank
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.palak.todolist.data.room_db.TaskItem
import com.palak.todolist.ui.theme.beige
import com.palak.todolist.ui.theme.green1
import com.palak.todolist.ui.theme.green2
import com.palak.todolist.ui.theme.green2light
import com.palak.todolist.ui.theme.green3
import com.palak.todolist.ui.theme.woodBrown

@Composable
fun TaskCard(
    task: TaskItem,
    onEditClick: () -> Unit,
    onDeleteClick: () -> Unit,
    onCheckChange: (isDone: Boolean) -> Unit
) {
    Box(modifier = Modifier.background(Color.White, shape = RoundedCornerShape(16.dp))) {
        Card(
            shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = if (task.isDone) green3 else green2light,
                contentColor = if (task.isDone) Color.Black else Color.DarkGray
            )
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = { onCheckChange(!task.isDone) },
                    modifier = Modifier
                ) {
                    Icon(
                        imageVector = if (!task.isDone) Icons.Default.CheckBoxOutlineBlank else Icons.Default.CheckBox,
                        contentDescription = "radio icon",
                        modifier = Modifier.size(24.dp),
                        tint = if (task.isDone) Color.Black else Color.DarkGray
                    )
                }
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    task.taskName,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f),
                    color = if (task.isDone) Color.Black else Color.DarkGray,
                    textDecoration = if (task.isDone) TextDecoration.LineThrough else TextDecoration.None
                )
                Row() {
                    IconButton(onClick = ( onEditClick) ) {
                        Icon(
                            Icons.Default.Edit,
                            contentDescription = "edit task",
                            modifier = Modifier.size(24.dp)
                        )

                    }
                    IconButton(onClick = ( onDeleteClick )) {
                        Icon(
                            Icons.Default.Delete,
                            contentDescription = "delete task",
                            modifier = Modifier.size(24.dp)
                        )

                    }
                }

            }


        }
    }
}