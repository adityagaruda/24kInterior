package com.example.a24kinteriorapp

import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.os.Bundle
import android.text.SpannableString
import android.text.Spanned
import android.text.style.ForegroundColorSpan
import android.text.style.StyleSpan
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)
        val tvLogin = findViewById<TextView>(R.id.tvSignup)
        val ivBack = findViewById<ImageView>(R.id.ivBack)
        val btnLogin = findViewById<AppCompatButton>(R.id.btnLogin)
        val text = "Don't have a account? SignUp."
        val spannable = SpannableString(text)

        val start = text.indexOf("SignUp")
        val end = start + "SignUp".length
        spannable.setSpan(ForegroundColorSpan(Color.parseColor("#D4A62A")),
            start, end, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)
        spannable.setSpan(StyleSpan(Typeface.BOLD), start, end, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)
        tvLogin.text = spannable

        tvLogin.setOnClickListener {
            val intent = Intent(this, SignUpActivity::class.java)
            startActivity(intent)
            finish()
        }
        ivBack.setOnClickListener {
            finish()
        }
        btnLogin.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}