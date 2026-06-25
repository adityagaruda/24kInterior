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
import android.util.Patterns
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.a24kinteriorapp.ApiService.RetrofitClient
import com.example.a24kinteriorapp.Utils.NetworkUtils
import com.example.a24kinteriorapp.Utils.ShowSnackBar
import com.example.a24kinteriorapp.model.response.SignupResponse
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.snackbar.Snackbar
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class SignUpActivity : AppCompatActivity() {
    private var selectedRole = "buyer"
    private var progressDialog: ProgressDialog? = null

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

            val name = etName.text.toString().trim()
            val mobile = etMobile.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString().trim()

            when {
                name.isEmpty() -> {
                    ShowSnackBar().showSnackbar(
                        findViewById(android.R.id.content),
                        "Enter Name"
                    )

                }

                mobile.isEmpty() -> {
                    ShowSnackBar().showSnackbar(
                        findViewById(android.R.id.content),
                        "Enter Mobile Number"
                    )
                }

                mobile.length != 10 -> {
                    ShowSnackBar().showSnackbar(
                        findViewById(android.R.id.content),
                        "Enter Valid Mobile Number"
                    )
                }

                email.isEmpty() -> {
                    ShowSnackBar().showSnackbar(
                        findViewById(android.R.id.content),
                        "Enter Email"
                    )

                }

                !Patterns.EMAIL_ADDRESS.matcher(email).matches() -> {
                    ShowSnackBar().showSnackbar(
                        findViewById(android.R.id.content),
                        "Enter Valid Email"
                    )
                }

                password.isEmpty() -> {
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
                    signupApi(
                        name,
                        mobile,
                        email,
                        password,
                        selectedRole
                    )
                }
            }
        }
        // -------------------- ROLE SELECTION --------------------

        tvBuyer.setOnClickListener {
            selectedRole = "buyer"
            selectRole("Buyer", tvBuyer, tvSeller, tvAgent)
        }
        tvSeller.setOnClickListener {
            selectedRole = "seller"
            selectRole("Seller", tvSeller, tvBuyer, tvAgent)
        }
        tvAgent.setOnClickListener {
            selectedRole = "agent"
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
    private fun signupApi(
        name: String,
        phone: String,
        email: String,
        pin: String,
        userType: String) {

        progressDialog = ProgressDialog(this)
        progressDialog?.setMessage("Please wait...")
        progressDialog?.setCancelable(false)
        progressDialog?.show()

        RetrofitClient.apiService.signup(
            module = "signup",
            phone = phone,
            pin = pin,
            email = email,
            name = name,
            userType = userType
        ).enqueue(object : Callback<SignupResponse> {

            override fun onResponse(call: Call<SignupResponse>, response: Response<SignupResponse>)
            {
                progressDialog?.dismiss()
                if (response.isSuccessful) {
                    val body = response.body()

                    if (body?.resultCode == "200") {
                        val sharedPreferences = getSharedPreferences("MyAppPrefs", MODE_PRIVATE)
                        sharedPreferences.edit()
                            .putString("USER_ID", body.user_id)
                            .apply()
                        ShowSnackBar().showSnackbar(
                            findViewById(android.R.id.content),
                            body.message ?: "Registration Successful"
                        )
                        startActivity(Intent(this@SignUpActivity, MainActivity::class.java))
                        finish()

                    } else {
                        ShowSnackBar().showSnackbar(
                            findViewById(android.R.id.content),
                            body?.message ?: "Registration Failed"
                        )
                    }
                }
                else {
                    when (response.code()) {
                        400 -> ShowSnackBar().showSnackbar(
                            findViewById(android.R.id.content),
                            "Bad Request"
                        )
                        401 -> ShowSnackBar().showSnackbar(
                            findViewById(android.R.id.content),
                            "Unauthorized"
                        )

                        404 -> ShowSnackBar().showSnackbar(
                            findViewById(android.R.id.content),
                            "API Not Found"
                        )
                        500 -> ShowSnackBar().showSnackbar(
                            findViewById(android.R.id.content),
                            "Server Error"
                        )
                        else -> ShowSnackBar().showSnackbar(
                            findViewById(android.R.id.content),
                            "Error Code : ${response.code()}"
                        )
                    }
                }
            }

            override fun onFailure(
                call: Call<SignupResponse>,
                t: Throwable) {
                progressDialog?.dismiss()
                ShowSnackBar().showSnackbar(
                    findViewById(android.R.id.content),
                    t.localizedMessage ?: "Something went wrong"
                )
            }
        })
    }
}