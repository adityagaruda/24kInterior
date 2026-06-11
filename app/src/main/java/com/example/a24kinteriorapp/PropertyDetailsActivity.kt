package com.example.a24kinteriorapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class PropertyDetailsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_property_details)
        findViewById<ImageView>(R.id.btnBack).setOnClickListener {
            finish()
        }

        val image = intent.getIntExtra("image", R.drawable.banner)
        val title = intent.getStringExtra("title")
        val location = intent.getStringExtra("location")
        val details = intent.getStringExtra("details")

        findViewById<ImageView>(R.id.ivProperty).setImageResource(image)
        findViewById<TextView>(R.id.tvTitle).text = title
        findViewById<TextView>(R.id.tvLocation).text = location
        findViewById<TextView>(R.id.tvDetails).text = details
        findViewById<Button>(R.id.btnSendEnquiry).setOnClickListener {
            startActivity(
                Intent(
                    this,
                    PostPreopertyEnquriy::class.java
                )
            )
        }
    }
}