package com.example.drawer

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.ActionBar
import androidx.appcompat.app.AppCompatActivity
import androidx.drawerlayout.widget.DrawerLayout
import androidx.navigation.NavController
import androidx.navigation.Navigation
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.NavigationUI
import com.google.android.material.navigation.NavigationView

class SecondActivity : AppCompatActivity() {
    lateinit var drawerLayout: DrawerLayout
    lateinit var navController: NavController
    lateinit var navigationView: NavigationView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_second)
        drawerLayout = findViewById(R.id.main)

        val actionBar = supportActionBar
        actionBar?.setHomeAsUpIndicator(R.drawable.ic_launcher_foreground) //34an azhr sora fl drawer
        actionBar?.setDisplayHomeAsUpEnabled(true)

        //reference 3ala el navhost
        val navHost = supportFragmentManager.findFragmentById(R.id.fragmentPage) as NavHostFragment
        navController = navHost.navController

        navigationView = findViewById(R.id.drawer)
        NavigationUI.setupWithNavController(navigationView, navController)
    }

/*override fun onOptionsItemSelected(item: MenuItem): Boolean {
    when(item.itemId){
        R.id.loginFragment -> Navigation
    }
    return super.onOptionsItemSelected(item)
}
*/
}