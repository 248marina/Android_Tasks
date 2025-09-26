package com.example.drawer

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.navigation.NavController
import androidx.navigation.Navigation
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.NavigationUI

class MainActivity : AppCompatActivity() {
    lateinit var navController: NavController
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        //1. reference to navhost
        //reference 3ala el controller 3an tari2 enni 3amalt reference 3ala el navHostFragment w 2oltlha el navcontroller
       val navHost = supportFragmentManager.findFragmentById(R.id.fragments) as NavHostFragment //find fragment of main by id
        navController = navHost.navController
        NavigationUI.setupActionBarWithNavController(this,navController)
    }

    override fun onSupportNavigateUp(): Boolean { //el fun di 34an a3ml back
        return super.onSupportNavigateUp() || navController.navigateUp()
    }
}