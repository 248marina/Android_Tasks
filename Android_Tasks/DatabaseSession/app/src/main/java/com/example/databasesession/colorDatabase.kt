package com.example.databasesession

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [ColorTable::class],
    version = 1
)
abstract class colorDatabase : RoomDatabase(){
    abstract fun colorDao(): colorDao

    companion object {
        @Volatile
        private var INSTANCE: colorDatabase? = null

        fun getInstance(context: Context): colorDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    colorDatabase::class.java,
                    "color_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}