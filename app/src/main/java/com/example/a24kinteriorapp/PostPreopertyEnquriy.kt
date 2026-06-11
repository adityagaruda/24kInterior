package com.example.a24kinteriorapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class PostPreopertyEnquriy : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_post_preoperty_enquriy)
        findViewById<ImageView>(R.id.ivBack).setOnClickListener {
            finish()
        }
        findViewById<Button>(R.id.btnNext).setOnClickListener {
            startActivity(Intent(this, EnquiriesActivity::class.java))
        }
    }
}