package com.example.a24kinteriorapp

import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.os.Bundle
import android.text.SpannableString
import android.text.Spanned
import android.text.style.ForegroundColorSpan
import android.text.style.StyleSpan
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.textfield.TextInputEditText

class SignUpActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_sign_up)

        // -------------------- FIND VIEWS --------------------
        val tvLogin = findViewById<TextView>(R.id.tvLogin)
        val btnSignup = findViewById<Button>(R.id.btnSignup)

        val tvBuyer = findViewById<TextView>(R.id.tvBuyer)
        val tvSeller = findViewById<TextView>(R.id.tvSeller)
        val tvAgent = findViewById<TextView>(R.id.tvAgent)

        val etName = findViewById<TextInputEditText>(R.id.etName)
        val etMobile = findViewById<TextInputEditText>(R.id.etMobile)
        val etEmail = findViewById<TextInputEditText>(R.id.etEmail)
        val etPassword = findViewById<TextInputEditText>(R.id.etPassword)

        // -------------------- LOGIN TEXT SPAN --------------------
        val text = "Already have an account? Login"
        val spannable = SpannableString(text)

        val start = text.indexOf("Login")
        val end = start + "Login".length

        spannable.setSpan(ForegroundColorSpan(Color.parseColor("#D4A62A")),
            start, end, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)

        spannable.setSpan(StyleSpan(Typeface.BOLD), start, end, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)
        tvLogin.text = spannable

        tvLogin.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish()
        }


        // -------------------- SIGNUP CLICK --------------------
        btnSignup.setOnClickListener {
            val name = etName.text.toString()
            val mobile = etMobile.text.toString()
            val email = etEmail.text.toString()
            val password = etPassword.text.toString()

            Toast.makeText(this, "Signup clicked", Toast.LENGTH_SHORT).show()
        }

        // -------------------- ROLE SELECTION --------------------
        tvBuyer.setOnClickListener {
            selectRole("Buyer", tvBuyer, tvSeller, tvAgent)
        }

        tvSeller.setOnClickListener {
            selectRole("Seller", tvSeller, tvBuyer, tvAgent)
        }

        tvAgent.setOnClickListener {
            selectRole("Agent", tvAgent, tvBuyer, tvSeller)
        }
    }

    // -------------------- ROLE UI CHANGE --------------------
    private fun selectRole(
        selected: String,
        active: TextView,
        inactive1: TextView,
        inactive2: TextView
    ) {
        active.setBackgroundResource(R.drawable.bg_segment_selected)
        active.setTextColor(Color.WHITE)

        inactive1.setBackgroundColor(Color.TRANSPARENT)
        inactive1.setTextColor(Color.parseColor("#666666"))

        inactive2.setBackgroundColor(Color.TRANSPARENT)
        inactive2.setTextColor(Color.parseColor("#666666"))
    }
}