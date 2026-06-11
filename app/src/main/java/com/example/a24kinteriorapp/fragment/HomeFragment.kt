package com.example.a24kinteriorapp.fragment

import com.example.a24kinteriorapp.R
import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.fragment.app.Fragment
class HomeFragment : Fragment(R.layout.fragment_home) {

    private lateinit var tabBuy: LinearLayout
    private lateinit var tabRent: LinearLayout
    private lateinit var tabCommercial: LinearLayout
    private lateinit var banner: ImageView
    private lateinit var tabPlots: LinearLayout
    private lateinit var layoutViewMore: LinearLayout

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        tabBuy = view.findViewById(R.id.tabBuy)
        tabRent = view.findViewById(R.id.tabRent)
        tabCommercial = view.findViewById(R.id.tabCommercial)
        tabPlots = view.findViewById(R.id.tabPlots)
        banner = view.findViewById(R.id.banner)
        layoutViewMore = view.findViewById(R.id.layoutViewMore)
        selectTab(tabBuy)
        tabBuy.setOnClickListener {
            selectTab(tabBuy)
        }
        tabRent.setOnClickListener {
            selectTab(tabRent)
        }
        tabCommercial.setOnClickListener {
            selectTab(tabCommercial)
        }
        tabPlots.setOnClickListener {
            selectTab(tabPlots)
        }
        banner.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, DetailsFragment())
                .addToBackStack(null)
                .commit()
        }
        layoutViewMore.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, FeaturedPropertiesFragment())
                .addToBackStack(null)
                .commit()
        }


    }

    private fun selectTab(selectedTab: LinearLayout) {
        val tabs = arrayOf(
            tabBuy,
            tabRent,
            tabCommercial,
            tabPlots
        )

        tabs.forEach { tab ->
            val isSelected = tab == selectedTab
            tab.setBackgroundResource(
                if (isSelected)
                    R.drawable.bg_tab_item_selected
                else
                    R.drawable.bg_tab_item_unselected
            )

            for (i in 0 until tab.childCount) {
                val child = tab.getChildAt(i)
                if (child is TextView) {
                    child.setTextColor(
                        if (isSelected)
                            Color.BLACK
                        else
                            Color.WHITE
                    )
                }
            }
        }
    }
}