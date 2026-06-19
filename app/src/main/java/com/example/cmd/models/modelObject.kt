
// ModelObject.kt
package com.example.cmd.models

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tb_pwds")
data class ModelObject(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val username: String,
    val userpwd: String
)
