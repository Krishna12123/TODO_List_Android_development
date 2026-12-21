package com.example.mvvmarchitecture.Ui.Screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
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
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import com.example.mvvmarchitecture.Ui.Theme.darkGray
import com.example.mvvmarchitecture.data.room_database.TaskItem

@OptIn(ExperimentalMaterial3Api::class)

@Composable
fun TaskEditorDialog(
    task: TaskItem?,
    onSave : (String)-> Unit,
    onCancel : ()-> Unit
){
    var tasName by remember { mutableStateOf(task?.taskName ?: "") }

    ModalBottomSheet (
        onDismissRequest = onCancel,
        containerColor = Color.White
    )

    {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp)
                .navigationBarsPadding()
        ) {
            Text(
                text = if(task == null) "Create New Task" else "Update task",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
            )
            Spacer(modifier = Modifier.height(24.dp))
            OutlinedTextField(
                value = tasName,
                onValueChange = { tasName = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = {Text("Add Your task")},
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = darkGray,
                    unfocusedTextColor = Color.Gray
                ),
                shape = RoundedCornerShape(16.dp)
            )
            Spacer(modifier = Modifier.height(24.dp))
            Button(
                onClick = {onSave(tasName.trim())},
                modifier = Modifier.fillMaxWidth().height(54.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color.Black),
                enabled = tasName.isNotBlank()
                ) {
                Text("Save Task",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                    )
            }

        }
    }

}