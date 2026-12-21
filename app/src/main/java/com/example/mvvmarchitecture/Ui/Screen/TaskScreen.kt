package com.example.mvvmarchitecture.Ui.Screen

import android.graphics.drawable.Icon
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon

import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.google.android.material.floatingactionbutton.FloatingActionButton
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.mvvmarchitecture.Ui.Theme.darkGray
import com.example.mvvmarchitecture.viewmodel.TaskViewModel
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.runtime.key
import kotlinx.coroutines.NonCancellable.key
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import com.example.mvvmarchitecture.data.room_database.TaskItem

@Composable
fun TodoListScreen(viewmodel: TaskViewModel){

    val tasks by viewmodel.allTask.collectAsState()

    var TaskToEdit by remember { mutableStateOf<TaskItem?>(null) }
    var showEditDailog by remember { mutableStateOf(false) }

    Scaffold(
        floatingActionButton ={
            ExtendedFloatingActionButton(
                onClick = { TaskToEdit = null
                          showEditDailog = true},
                shape = RoundedCornerShape(20.dp),
                containerColor = darkGray,
                contentColor = Color.White,
                elevation = FloatingActionButtonDefaults.elevation(8.dp)

            ) {
                Icon(
                    imageVector = Icons.Default.Add, contentDescription = "Add icon"
                )
                Text(
                    text = "New Task",

                    modifier = Modifier.padding(start = 8.dp)
                )
            }

        }
    ) { innerpadding ->

        Column() {
            Text(
                text = "My Task",
                modifier = Modifier.padding(innerpadding).padding(top = 32.dp).padding(horizontal = 24.dp),
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,

                color = darkGray
            )
            Text(
                text = "${tasks.filter { !it.isDone }.size} remaining today",
                color = Color.Gray,
                modifier = Modifier.padding(horizontal = 24.dp)
            )
            Spacer(modifier = Modifier.height(40.dp))
            if (tasks.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ){
                    Text(text = "No Tasks")
                }
            }
            else {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding = PaddingValues(bottom = 18.dp),
                    modifier = Modifier.padding(20.dp)
                ) {
                    items(

                            items = tasks,
                            key = { it.id}
                    ){ task ->

                        TodoItem(
                            item = task,
                            onEditClick = {
                                TaskToEdit = task
                                showEditDailog = true
                            },
                            onDeleteClick = { viewmodel.deleteTask(task)},
                            onCheckChange = {checked -> viewmodel.updateTask(task.copy(isDone = checked))}
                        )



                    }
                }
            }
        }


    }
    if (showEditDailog ){
        TaskEditorDialog(task = TaskToEdit,
            onSave = { newName ->
                if(TaskToEdit == null){
                    viewmodel.addTask(TaskItem(taskName = newName, isDone = false))
                } else {
                    TaskToEdit?.let { currenttask->
                        viewmodel.updateTask(currenttask.copy(taskName = newName))
                    }
                }
                showEditDailog = false
                TaskToEdit = null

            },
            onCancel = {
                showEditDailog = false
                TaskToEdit = null
            })
    }
}