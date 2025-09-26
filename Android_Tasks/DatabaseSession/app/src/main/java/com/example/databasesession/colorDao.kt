package com.example.databasesession
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query

@Dao
interface colorDao {
    @Insert
    suspend fun insertColor (color: ColorTable): Long

    @Query("Select * from ColorTable")
    suspend fun getAllColors(): List<ColorTable>

    @Delete
    suspend fun deleteColor (color: ColorTable): Int
}