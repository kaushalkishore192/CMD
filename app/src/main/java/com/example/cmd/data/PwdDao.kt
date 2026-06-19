// PwdDao.kt
package com.example.cmd.data

import androidx.room.*
import com.example.cmd.models.ModelObject

@Dao
interface PwdDao {
    @Query("SELECT * FROM tb_pwds")
    fun getAll(): List<ModelObject>

    @Insert
    fun insert(pwd: ModelObject)

    @Update
    fun update(pwd: ModelObject)

    @Delete
    fun delete(pwd: ModelObject)
}

