package com.example.databasesession

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleCoroutineScope
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        val prefs = getSharedPreferences("USER_INFO",MODE_PRIVATE)
        val editor = prefs.edit()
        /*editor.putString("name","Marina")
        editor.commit()*/
        val get = prefs.getString("username","N/A")
        Log.i("meassage","name: $get")


        val colorDao = colorDatabase.getInstance(application).colorDao()
        val newColor = ColorTable(20,"blue")
        val newCol = ColorTable(500,"black")

        lifecycleScope.launch (Dispatchers.IO){
            colorDao.insertColor(newColor)
            colorDao.insertColor(newCol)
            colorDao.deleteColor(newColor)
            colorDao.deleteColor(newCol)

            val list = colorDao.getAllColors()
            withContext(Dispatchers.Main){
                Toast.makeText(this@MainActivity,list.size.toString(), Toast.LENGTH_SHORT).show()
                var i = 0
                while(i < list.size){
                    Log.i("data","name: ${list[i]}")
                    i++
                }
            }
        }
    }
}