package com.example.mvvmarchitecture

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.material3.Text
import com.example.mvvmarchitecture.Ui.Screen.TodoListScreen
import com.example.mvvmarchitecture.viewmodel.TaskViewModel
import com.example.mvvmarchitecture.viewmodel.TaskViewModelFactory

class MainActivity : ComponentActivity() {
    private val viewmodel: TaskViewModel by viewModels{
        TaskViewModelFactory(application)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            TodoListScreen(viewmodel)
        }
    }
}