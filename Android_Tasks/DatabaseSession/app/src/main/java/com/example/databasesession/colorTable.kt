package com.example.databasesession

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class ColorTable(@PrimaryKey val id_color:Int, val color_name:String)

