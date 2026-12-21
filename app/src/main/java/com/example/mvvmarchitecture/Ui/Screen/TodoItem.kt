package com.example.mvvmarchitecture.Ui.Screen

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.RadioButtonChecked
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mvvmarchitecture.Ui.Theme.darkGray
import com.example.mvvmarchitecture.data.room_database.TaskItem

@Composable
fun TodoItem(
    item: TaskItem,
    onEditClick: () -> Unit,
    onDeleteClick: ()-> Unit,
    onCheckChange: (Boolean)-> Unit
){

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            if (item.isDone) Color.Red.copy(alpha = 0.4f) else Color.Green.copy(alpha = 0.4f)
        ),
        border = BorderStroke(width = 1.dp,Color.Gray)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = { onCheckChange(!item.isDone)},
                modifier = Modifier.size(24.dp)
            ) {
                Icon(
                    imageVector = if (item.isDone) Icons.Default.RadioButtonChecked else Icons.Default.RadioButtonUnchecked,
                    contentDescription = "Check button",
                    tint = if (item.isDone)Color.Green else Color.Gray
                )
            }
            Spacer(
                modifier = Modifier.width(4.dp)
            )
            Text(
                text = item.taskName,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.weight(1f),
                textDecoration = if(item.isDone) TextDecoration.LineThrough else null
            )

            Row {
                IconButton(onClick = onEditClick) {
                    Icon(imageVector = Icons.Default.Edit,
                        contentDescription = "Edit button",
                        tint = darkGray,
                        modifier = Modifier.size(24.dp)
                    )
                }
                IconButton(onClick = onDeleteClick) {
                    Icon(imageVector = Icons.Default.Delete,
                        contentDescription = "Edit Delete",
                        tint = darkGray,
                        modifier = Modifier.size(24.dp)
                    )
                }
            }
        }
    }
}