package com.example.a24kinteriorapp

import android.os.Bundle
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.a24kinteriorapp.Adapetr.PostPropertyAdapter
import com.example.a24kinteriorapp.model.PropertyModel

class PostPropertyActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_post_property)
        findViewById<ImageView>(R.id.btnBack).setOnClickListener {
            finish()
        }
        val recycler = findViewById<RecyclerView>(R.id.recyclerProperties)
        recycler.layoutManager = LinearLayoutManager(this)
        val propertyList = arrayListOf(
            PropertyModel(
                R.drawable.banner,
                "3 BHK Apartment in Noida",
                "Sector 76, Noida",
                "1500 sq.ft | 3 BHK"
            ),
            PropertyModel(
                R.drawable.banner,
                "2 BHK Apartment in Noida",
                "Sector 62, Noida",
                "1200 sq.ft | 2 BHK"
            ),
            PropertyModel(
                R.drawable.banner,
                "4 BHK Villa",
                "Greater Noida",
                "2500 sq.ft | 4 BHK"
            )
        )
        recycler.adapter = PostPropertyAdapter(propertyList)
    }
}