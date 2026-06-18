// MainActivity.kt
package com.example.cmd

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.*
import androidx.compose.runtime.Composable

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            OpenListButton {
                startActivity(Intent(this, ListActivity::class.java))
            }
        }
    }
}

@Composable
fun OpenListButton(onClick: () -> Unit) {
    Button(onClick = onClick) {
        Text("Open List")
    }
}
