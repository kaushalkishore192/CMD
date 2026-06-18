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
            UserListScreen(
                users = DataObject.userList.toMutableList(),
                onUserClick = { user ->
                    navController.navigate("detail/${user.userId}")
                }
            )
        }
        composable("detail/{userId}") { backStackEntry ->
            val userId = backStackEntry.arguments?.getString("userId")?.toIntOrNull()
            val user = DataObject.userList.find { it.userId == userId }
            user?.let {
                UserDetailScreen(it, navController)
            }
        }
    }
}

@Composable
fun UserListScreen(users: List<ModelObject>, onUserClick: (ModelObject) -> Unit) {
    LazyColumn(modifier = Modifier.fillMaxSize()) {
        items(users) { user ->
            Text(
                text = "${user.userId}: ${user.username}",
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onUserClick(user) }   // 👈 clickable logic here
                    .padding(16.dp)
            )
        }
    }
}


@Composable
fun UserDetailScreen(user: ModelObject, navController: androidx.navigation.NavController) {
    var editableName by remember { mutableStateOf(user.username) }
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
                val index = DataObject.userList.indexOfFirst { it.userId == user.userId }
                if (index != -1) {
                    DataObject.userList[index] = user.copy(username = editableName)
                }
                isEditing = false
            }) {
                Text("Save")
            }
        } else {
            Text(text = "User ID: ${user.userId}")
            Text(text = "Username: ${user.username}")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row {
            Button(onClick = { isEditing = true }) {
                Text("Edit")
            }
            Spacer(modifier = Modifier.width(8.dp))
            Button(onClick = {
                DataObject.userList.removeAll  { it.userId == user.userId }
                navController.popBackStack() // go back to list
            }) {
                Text("Delete")
            }
        }
    }
}
