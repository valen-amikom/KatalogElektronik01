package com.example.projectbp2

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.EditText
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.example.projectbp2.R
import com.example.projectbp2.ui.SharedViewModel
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    private val sharedViewModel: SharedViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.nav_host) as NavHostFragment

        val navController = navHostFragment.navController

        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNav)
        bottomNav.setupWithNavController(navController)

        val topBar = findViewById<View>(R.id.topBar)
        val etSearch = findViewById<EditText>(R.id.etSearch)

        etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                sharedViewModel.setSearchQuery(s.toString())
            }

            override fun afterTextChanged(s: Editable?) {}
        })

        // Listener untuk mengatur visibilitas UI
        navController.addOnDestinationChangedListener { _, destination, _ ->
            when (destination.id) {
                R.id.homeFragment -> {
                    bottomNav.visibility = View.VISIBLE
                    topBar.visibility = View.VISIBLE
                }
                R.id.profileFragment -> {
                    bottomNav.visibility = View.VISIBLE
                    topBar.visibility = View.GONE
                }
                R.id.detailFragment, R.id.aboutFragment -> {
                    bottomNav.visibility = View.GONE
                    topBar.visibility = View.GONE
                }
                else -> {
                    bottomNav.visibility = View.VISIBLE
                    topBar.visibility = View.VISIBLE
                }
            }
        }
    }
}
