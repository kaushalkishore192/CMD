#!/usr/bin/env kotlin

// DataObject.kt
package com.example.cmd.data

import androidx.compose.runtime.mutableStateListOf
import com.example.cmd.models.ModelObject

object DataObject {
    val userList = mutableStateListOf(
        ModelObject(1, "Alice"),
        ModelObject(2, "Bob"),
        ModelObject(3, "Charlie")
    )
}
