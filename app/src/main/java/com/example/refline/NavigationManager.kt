package com.example.refline

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

object NavigationManager {

    fun setup(
        activity: AppCompatActivity,
        selectedItem: Int
    ) {

        val navigation =
            activity.findViewById<BottomNavigationView>(
                R.id.bottomNavigation
            )

        navigation.menu.findItem(selectedItem).isChecked = true

        navigation.setOnItemSelectedListener { item ->

            if (item.itemId == selectedItem) {
                return@setOnItemSelectedListener true
            }

            val target = when (item.itemId) {

                R.id.navSlider ->
                    MainActivity::class.java

                R.id.navReference ->
                    ReferenceActivity::class.java

                R.id.navSettings ->
                    SettingsActivity::class.java

                else ->
                    return@setOnItemSelectedListener false
            }

            val intent = Intent(activity, target).apply {

                addFlags(
                    Intent.FLAG_ACTIVITY_CLEAR_TOP or
                            Intent.FLAG_ACTIVITY_SINGLE_TOP
                )
            }

            activity.startActivity(intent)

            if (activity !is MainActivity) {
                activity.finish()
            }

            false
        }
    }

    fun refresh(
        activity: AppCompatActivity,
        selectedItem: Int
    ) {

        val navigation =
            activity.findViewById<BottomNavigationView>(
                R.id.bottomNavigation
            )

        navigation.menu.findItem(selectedItem).isChecked = true
    }
}
