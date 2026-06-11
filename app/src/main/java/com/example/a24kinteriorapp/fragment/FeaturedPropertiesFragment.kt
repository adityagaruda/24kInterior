package com.example.a24kinteriorapp.fragment

import android.graphics.Color
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import com.example.a24kinteriorapp.R

class FeaturedPropertiesFragment : Fragment(R.layout.fragment_featured_properties) {
    private lateinit var tvBudget: TextView
    private lateinit var tvLocation: TextView
    private lateinit var tvPropertyType: TextView
    private lateinit var tvBhk: TextView
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        view.findViewById<ImageView>(R.id.btnBack).setOnClickListener {
                parentFragmentManager.popBackStack()
            }
        tvBudget = view.findViewById(R.id.tvBudget)
        tvLocation = view.findViewById(R.id.tvLocation)
        tvPropertyType = view.findViewById(R.id.tvPropertyType)
        tvBhk = view.findViewById(R.id.tvBhk)
        selectFilter(tvBudget)
        tvBudget.setOnClickListener {
            selectFilter(tvBudget)
        }

        tvLocation.setOnClickListener {
            selectFilter(tvLocation)
        }

        tvPropertyType.setOnClickListener {
            selectFilter(tvPropertyType)
        }

        tvBhk.setOnClickListener {
            selectFilter(tvBhk)
        }

    }
    private fun selectFilter(selected: TextView) {

        val filters = listOf(
            tvBudget,
            tvLocation,
            tvPropertyType,
            tvBhk
        )

        filters.forEach { filter ->

            val isSelected = filter == selected

            filter.setBackgroundResource(
                if (isSelected)
                    R.drawable.bg_filter_selected
                else
                    R.drawable.bg_filter_unselected
            )

            filter.setTextColor(
                if (isSelected)
                    Color.WHITE
                else
                    Color.BLACK
            )
        }
    }
}