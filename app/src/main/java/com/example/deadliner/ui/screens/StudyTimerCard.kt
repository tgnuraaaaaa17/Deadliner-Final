package com.example.deadliner.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

@Composable
fun StudyTimerCard(
    minutes: String,
    secondsLeft: Int?,
    isRunning: Boolean,
    error: String?,
    onMinutesChange: (String) -> Unit,
    onStart: () -> Unit,
    onStop: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text("Study timer", style = MaterialTheme.typography.titleMedium)

        OutlinedTextField(
            value = minutes,
            onValueChange = onMinutesChange,
            label = { Text("Minutes (1–180)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true,
            enabled = !isRunning,
            modifier = Modifier.fillMaxWidth()
        )

        if (secondsLeft != null) {
            val time = "%02d:%02d".format(secondsLeft / 60, secondsLeft % 60)
            Text("Time left: $time", style = MaterialTheme.typography.bodyLarge)
        }

        if (error != null) {
            Text(error, color = MaterialTheme.colorScheme.error)
        }

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = onStart, enabled = !isRunning) {
                Text("Start")
            }

            if (isRunning) {
                OutlinedButton(onClick = onStop) {
                    Text("Stop")
                }
            }
        }
    }
}