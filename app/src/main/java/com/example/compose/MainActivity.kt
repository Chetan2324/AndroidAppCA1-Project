package com.example.compose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.Red
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.compose.ui.theme.ComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            previewFunction()
            }
        }
    }
@Preview(showBackground = true, widthDp = 250, heightDp = 450)
@Composable
fun previewFunction(){

    val name = remember { mutableStateOf("") }
    val regNo = remember { mutableStateOf("") }
    val level = remember { mutableStateOf("") }
    val date = remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "AI Workshop",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 10.dp)
        )

        Image(
            painter = painterResource(id = R.drawable.chetan),
            contentDescription = "Image",
            modifier = Modifier
                .size(90.dp)
                .padding(bottom = 10.dp)
        )

        Column {

            TextField(
                value = name.value,
                onValueChange = { name.value = it },
                label = { Text(text = "Your Name") },
                modifier = Modifier.padding(bottom = 8.dp)
            )

            TextField(
                value = regNo.value,
                onValueChange = { regNo.value = it },
                label = { Text(text = "Registration Number") },
                modifier = Modifier.padding(bottom = 8.dp)
            )

            TextField(
                value = level.value,
                onValueChange = { level.value = it },
                label = { Text(text = "Enter Workshop Level") },
                modifier = Modifier.padding(bottom = 8.dp)
            )

            TextField(
                value = date.value,
                onValueChange = { date.value = it },
                label = { Text(text = "Enter Workshop Date") },
                modifier = Modifier.padding(bottom = 12.dp)
            )

            Button(
                onClick = {},
                modifier = Modifier.fillMaxWidth()
            )
            {
                Text(text = "Enroll Now")
            }
        }
    }
}




