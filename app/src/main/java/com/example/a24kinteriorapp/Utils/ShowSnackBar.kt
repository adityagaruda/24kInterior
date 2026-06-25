package com.example.a24kinteriorapp.Utils

import android.view.View
import com.google.android.material.snackbar.Snackbar

class ShowSnackBar {
    fun showSnackbar(view: View, message: String) {
        Snackbar.make(
            view,
            message,
            Snackbar.LENGTH_LONG
        ).show()
    }
}