package com.palak.todolist.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.BiasAbsoluteAlignment
import androidx.compose.ui.BiasAlignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.palak.todolist.ui.theme.beige
import com.palak.todolist.ui.theme.green2
import com.palak.todolist.ui.theme.green2light
import androidx.compose.ui.geometry.Size

import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.LayoutDirection
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.palak.todolist.R
import com.palak.todolist.data.room_db.TaskItem
import com.palak.todolist.viewmodel.TaskViewModel


@Composable
fun TodoScreen(viewModel: TaskViewModel){
   val tasks by viewModel.allTasks.collectAsState()
    var taskToEdit by remember { mutableStateOf<TaskItem?>(null) }
    var showDialog by remember { mutableStateOf(false) }
    Scaffold(floatingActionButton = {
        ExtendedFloatingActionButton(onClick = {
            taskToEdit=null
            showDialog=true
        },
            shape = RoundedCornerShape(16.dp),
            containerColor = green2light,
           elevation = FloatingActionButtonDefaults.elevation(8.dp),

        ) {
            Icon(imageVector = Icons.Outlined.Add, contentDescription = "Add icon")
            Text("New Task", modifier = Modifier.padding(start = 8.dp))
        }
    }, containerColor = beige) { innerPadding->
        Column(modifier=Modifier.fillMaxSize().padding(innerPadding)) {
            Box() {
                Box(
                    modifier = Modifier.fillMaxWidth()
                        .height(80.dp)
                        .background(
                            color = green2light,
                            shape = ZigZagShape()
                        ), contentAlignment = Alignment.Center
                ) {

                    Text("My Tasks", fontSize = 32.sp, fontWeight = FontWeight.Bold)


                }
                Image(
                    painter = painterResource(R.drawable.silhouette),
                    contentDescription = "image",
                    modifier = Modifier.size(100.dp).align(Alignment.CenterEnd)
                )

            }
            Text(
                "${tasks.filter { !it.isDone }.size} tasks remaining",
                fontSize = 18.sp,
                color = Color.DarkGray, modifier = Modifier.padding(start = 16.dp)
            )
            if (tasks.isEmpty()) {

                    Column(modifier = Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
                        Image(
                            painter = painterResource(R.drawable.folder),
                            contentDescription = "no tasks",
                            modifier = Modifier.size(100.dp)
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text("No task present", fontSize = 20.sp, fontWeight = FontWeight.Medium)
                    }
                }else{
                LazyColumn(modifier = Modifier.padding(horizontal = 12.dp), verticalArrangement = Arrangement.spacedBy(16.dp), contentPadding = PaddingValues(vertical =  16.dp)) {
                    items(tasks, key = {it.id}) {it->
                        TaskCard(task = it,
                            onEditClick = {
                                taskToEdit = it
                                showDialog=true
                                          },
                            onDeleteClick = {
                                viewModel.delete(it)
                            },
                            onCheckChange = {checked->
                                viewModel.update(it.copy(isDone = checked))
                            })
                    }
                }
            }
        }

    }
    if (showDialog) {
        TaskEditorDialog(task =taskToEdit , onSave = {newName->
                    if (taskToEdit==null){
                        viewModel.addTask(TaskItem(taskName = newName, isDone = false))
                    }else{
                        taskToEdit?.let {it->
                            viewModel.update(it.copy(taskName =newName ))
                        }
                    }
            showDialog=false
            taskToEdit=null
        },
            onCancel = {showDialog=false
            taskToEdit=null})
    }
}


class ZigZagShape(
    private val zigZagHeight: Float = 20f,
    private val zigZagWidth: Float = 40f
) : Shape {

    override fun createOutline(
        size: Size,
        layoutDirection: LayoutDirection,
        density: Density
    ): Outline {

        val path = Path()

        // Top ZigZag
        path.moveTo(0f, zigZagHeight)

        var x = 0f
        while (x < size.width) {
            path.lineTo(x + zigZagWidth / 2, 0f)
            path.lineTo(x + zigZagWidth, zigZagHeight)
            x += zigZagWidth
        }

        // Right side
        path.lineTo(size.width, size.height - zigZagHeight)

        // Bottom ZigZag
        x = size.width
        while (x > 0) {
            path.lineTo(x - zigZagWidth / 2, size.height)
            path.lineTo(x - zigZagWidth, size.height - zigZagHeight)
            x -= zigZagWidth
        }

        // Left side
        path.close()

        return Outline.Generic(path)
    }
}
