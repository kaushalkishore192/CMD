// ListActivity.kt
package com.example.cmd

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.cmd.data.DataObject
import com.example.cmd.models.ModelObject
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.clickable


class ListActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AppNav()
        }
    }
}

@Composable
fun AppNav() {
    val navController = rememberNavController()
    NavHost(navController, startDestination = "list") {
        composable("list") {
            PwdListScreen(
                pwds = DataObject.pwdList.toMutableList(),
                onPwdClick = { pwd ->
                    navController.navigate("detail/${pwd.id}")
                }
            )
        }
        composable("detail/{id}") { backStackEntry ->
            val id = backStackEntry.arguments?.getString("id")?.toIntOrNull()
            val pwd = DataObject.pwdList.find { it.id == id }
            pwd?.let {
                PwdDetailScreen(it, navController)
            }
        }
    }
}

@Composable
fun PwdListScreen(pwds: List<ModelObject>, onPwdClick: (ModelObject) -> Unit) {
    LazyColumn(modifier = Modifier.fillMaxSize()) {
        items(pwds) { pwd ->
            Text(
                text = "${pwd.username}",
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onPwdClick(pwd) }   // 👈 clickable logic here
                    .padding(top=16.dp, start = 15.dp)
            )
            Text(
                text = "${pwd.userpwd}",
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onPwdClick(pwd) }   // 👈 clickable logic here
                    .padding(top=2.dp, bottom = 16.dp, start = 15.dp)
            )
        }
    }
}


@Composable
fun PwdDetailScreen(pwd: ModelObject, navController: androidx.navigation.NavController) {
    var editableName by remember { mutableStateOf(pwd.username) }
    var isEditing by remember { mutableStateOf(false) }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        if (isEditing) {
            OutlinedTextField(
                value = editableName,
                onValueChange = { editableName = it },
                label = { Text("Username") }
            )
            Button(onClick = {
                // Save changes
                val index = DataObject.pwdList.indexOfFirst { it.id == pwd.id }
                if (index != -1) {
                    DataObject.pwdList[index] = pwd.copy(username = editableName)
                }
                isEditing = false
            }) {
                Text("Save")
            }
        } else {
            Text(text = "Pwd ID: ${pwd.id}")
            Text(text = "Username: ${pwd.username}")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row {
            Button(onClick = { isEditing = true }) {
                Text("Edit")
            }
            Spacer(modifier = Modifier.width(8.dp))
            Button(onClick = {
                DataObject.pwdList.removeAll  { it.id == pwd.id }
                navController.popBackStack() // go back to list
            }) {
                Text("Delete")
            }
        }
    }
}
