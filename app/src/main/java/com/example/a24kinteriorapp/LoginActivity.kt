package com.example.a24kinteriorapp

import android.app.ProgressDialog
import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.os.Bundle
import android.text.SpannableString
import android.text.Spanned
import android.text.style.ForegroundColorSpan
import android.text.style.StyleSpan
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.a24kinteriorapp.ApiService.RetrofitClient
import com.example.a24kinteriorapp.Utils.NetworkUtils
import com.example.a24kinteriorapp.Utils.ShowSnackBar
import com.example.a24kinteriorapp.model.response.LoginResponse
import com.google.android.material.snackbar.Snackbar
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class LoginActivity : AppCompatActivity() {

    private lateinit var prefManager: PrefManager

    private lateinit var etPhone: EditText
    private lateinit var etPin: EditText
    private lateinit var btnLogin: AppCompatButton

    private var progressDialog: ProgressDialog? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)
        prefManager = PrefManager(this)
        etPhone = findViewById(R.id.etEmail)
        etPin = findViewById(R.id.etPassword)
        btnLogin = findViewById(R.id.btnLogin)
        val tvLogin = findViewById<TextView>(R.id.tvSignup)
        val ivBack = findViewById<ImageView>(R.id.ivBack)
        val text = "Don't have a account? SignUp."
        val spannable = SpannableString(text)
        val start = text.indexOf("SignUp")
        val end = start + "SignUp".length
        spannable.setSpan(
            ForegroundColorSpan(Color.parseColor("#D4A62A")),
            start,
            end,
            Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
        )
        spannable.setSpan(
            StyleSpan(Typeface.BOLD),
            start,
            end,
            Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
        )
        tvLogin.text = spannable
        tvLogin.setOnClickListener {
            startActivity(Intent(this, SignUpActivity::class.java))
            finish()
        }
        ivBack.setOnClickListener {
            finish()
        }
        btnLogin.setOnClickListener {

            val phone = etPhone.text.toString().trim()
            val pin = etPin.text.toString().trim()

            when {
                phone.isEmpty() -> {
                    ShowSnackBar().showSnackbar(
                        findViewById(android.R.id.content),
                        "Enter Mobile Number"
                    )
                }

                pin.isEmpty() -> {
                    ShowSnackBar().showSnackbar(
                        findViewById(android.R.id.content),
                        "Enter PIN"
                    )
                }

                !NetworkUtils.isInternetAvailable(this) -> {
                    ShowSnackBar().showSnackbar(
                        findViewById(android.R.id.content),
                        "No Internet Connection"
                    )
                }

                else -> {
                    loginApi(phone, pin)
                }
            }
        }
    }

    private fun loginApi(phone: String, pin: String) {
        progressDialog = ProgressDialog(this)
        progressDialog?.setMessage("Please wait...")
        progressDialog?.setCancelable(false)
        progressDialog?.show()

        RetrofitClient.apiService.login("login", phone, pin)
            .enqueue(object : Callback<LoginResponse> {
            override fun onResponse(call: Call<LoginResponse>, response: Response<LoginResponse>) {
                progressDialog?.dismiss()
                when (response.code()) {
                    200 -> {
                        val body = response.body()
                        if (body?.resultCode == "200") {
                            prefManager.saveUser(body.user_id ?: "", body.user_name ?: "")
                            ShowSnackBar().showSnackbar(
                                findViewById(android.R.id.content),
                                body.message
                            )
                            startActivity(Intent(this@LoginActivity, MainActivity::class.java))
                            finish()

                        } else {
                            ShowSnackBar().showSnackbar(
                                findViewById(android.R.id.content),
                                body?.message ?: "Login Failed"
                            )
                        }
                    }
                    400 -> {
                        ShowSnackBar().showSnackbar(
                            findViewById(android.R.id.content),
                             "Bad Request"
                        )
                    }
                    401 -> {
                        ShowSnackBar().showSnackbar(
                            findViewById(android.R.id.content),
                            "Unauthorized"
                        )
                    }
                    404 -> {
                        ShowSnackBar().showSnackbar(
                            findViewById(android.R.id.content),
                            "API Not Found"
                        )
                    }
                    500 -> {
                        ShowSnackBar().showSnackbar(
                            findViewById(android.R.id.content),
                            "Server Error"
                        )
                    }
                    else -> {
                        ShowSnackBar().showSnackbar(
                            findViewById(android.R.id.content),
                            "Error : ${response.code()}"
                        )
                    }
                }
            }
            override fun onFailure(call: Call<LoginResponse>, t: Throwable) {
                progressDialog?.dismiss()
                ShowSnackBar().showSnackbar(
                    findViewById(android.R.id.content),
                    t.localizedMessage ?: "Something went wrong"
                )
            }
        })
    }

}