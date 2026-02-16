package com.example.hellocompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.hellocompose.ui.theme.HelloComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HelloComposeTheme {
                HelloComposeApp()
            }
        }
    }
}

@Composable
fun HelloComposeApp() {
    var name by remember { mutableStateOf("Студент") }

    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {
            Text(
                text = "Привіт, $name!",
                style = MaterialTheme.typography.headlineMedium
            )
            Button(onClick = { name = "Світ" }) {
                Text("Натисни")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewHello() {
    HelloComposeTheme {
        HelloComposeApp()
    }
}
