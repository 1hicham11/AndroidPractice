package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class Exercice2Activity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    ImageSelectionScreen()
                }
            }
        }
    }
}

@Composable
fun ImageSelectionScreen() {
    var selectedImage by remember { mutableStateOf(1) }

    // Références aux images locales
    val imageResources = mapOf(
        1 to R.drawable.a,
        2 to R.drawable.b,
        3 to R.drawable.c,
        4 to R.drawable.d
    )

    val teamNames = mapOf(
        1 to "Arsenal",
        2 to "Manchester City",
        3 to "Liverpool",
        4 to "Manchester United"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.Start
    ) {
        Text(
            text = "Sélectionner une image :",
            fontSize = 18.sp,
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        // RadioButton pour Image 1
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(vertical = 4.dp)
        ) {
            RadioButton(
                selected = selectedImage == 1,
                onClick = { selectedImage = 1 }
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text("Image 1")
        }

        // RadioButton pour Image 2
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(vertical = 4.dp)
        ) {
            RadioButton(
                selected = selectedImage == 2,
                onClick = { selectedImage = 2 }
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text("Image 2")
        }

        // RadioButton pour Image 3
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(vertical = 4.dp)
        ) {
            RadioButton(
                selected = selectedImage == 3,
                onClick = { selectedImage = 3 }
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text("Image 3")
        }

        // RadioButton pour Image 4
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(vertical = 4.dp)
        ) {
            RadioButton(
                selected = selectedImage == 4,
                onClick = { selectedImage = 4 }
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text("Image 4")
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Affichage de l'image sélectionnée
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Image(
                    painter = painterResource(id = imageResources[selectedImage] ?: R.drawable.a),
                    contentDescription = "Image ${teamNames[selectedImage]}",
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .padding(8.dp),
                    contentScale = ContentScale.Fit
                )
            }
        }
    }
}