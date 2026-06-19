#!/usr/bin/env kotlin

// DataObject.kt
package com.example.cmd.data

import androidx.compose.runtime.mutableStateListOf
import com.example.cmd.models.ModelObject

object DataObject {
    val pwdList = mutableStateListOf(
        ModelObject(1, "Alice","1234"),
        ModelObject(2, "Bob" ,"1234" ),
        ModelObject(3, "Charlie" ,"1234")
    )
}
