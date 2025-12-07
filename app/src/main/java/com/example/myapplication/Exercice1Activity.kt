package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class Exercice1Activity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    CheckBoxScreen()
                }
            }
        }
    }
}

@Composable
fun CheckBoxScreen() {
    val iphoneChecked = remember { mutableStateOf(false) }
    val androidChecked = remember { mutableStateOf(false) }
    val windowsChecked = remember { mutableStateOf(false) }
    val showDialog = remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.Start
    ) {
        RowCheckbox("iPhone", iphoneChecked)
        RowCheckbox("Android", androidChecked)
        RowCheckbox("Windows Phone", windowsChecked)

        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = {
            showDialog.value = true
        }) {
            Text("DISPLAY")
        }
    }

    if (showDialog.value) {
        val msg = "iPhone: ${iphoneChecked.value}\n" +
                "Android: ${androidChecked.value}\n" +
                "Windows Phone: ${windowsChecked.value}"

        AlertDialog(
            onDismissRequest = {
                showDialog.value = false
            },
            title = {
                Text("Sélections")
            },
            text = {
                Text(msg)
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        showDialog.value = false
                    }
                ) {
                    Text("OK")
                }
            }
        )
    }
}

@Composable
fun RowCheckbox(label: String, checkedState: MutableState<Boolean>) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.padding(vertical = 4.dp)
    ) {
        Checkbox(
            checked = checkedState.value,
            onCheckedChange = { checkedState.value = it }
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(text = label)
    }
}