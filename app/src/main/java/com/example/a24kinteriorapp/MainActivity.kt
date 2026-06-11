package com.example.a24kinteriorapp

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import com.example.a24kinteriorapp.fragment.HomeFragment

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        loadFragment(HomeFragment())

        findViewById<View>(R.id.navHome).setOnClickListener {
            loadFragment(HomeFragment())
        }

//        findViewById<View>(R.id.navSearch).setOnClickListener {
//            loadFragment(SearchFragment())
//        }
//
        findViewById<View>(R.id.navAdd).setOnClickListener {
            startActivity(
                Intent(this, PostPropertyActivity::class.java)
            )
        }

//        findViewById<View>(R.id.navSaved).setOnClickListener {
//            loadFragment(SavedFragment())
//        }
//
//        findViewById<View>(R.id.navMenu).setOnClickListener {
//            loadFragment(MenuFragment())
//        }
    }

    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .commit()
    }
}