// AppDatabase.kt
package com.example.cmd.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import net.sqlcipher.database.SQLiteDatabase
import net.sqlcipher.database.SupportFactory
import com.example.cmd.models.ModelObject

@Database(entities = [ModelObject::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun pwdDao(): PwdDao

    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            val passphrase: ByteArray = SQLiteDatabase.getBytes("123456".toCharArray()) // 👈 constant key
            val factory = SupportFactory(passphrase)

            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "encrypted_pwds_db"
                )
                    .openHelperFactory(factory) // 🔐 SQLCipher integration
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
