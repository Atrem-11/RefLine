package com.example.refline

import android.os.Bundle
import android.util.Log
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ReferenceActivity : AppCompatActivity() {

    private val referenceIcons = listOf(
        R.drawable.ic_refrigerant,
        R.drawable.ic_temperature,
        R.drawable.ic_pressure,
        R.drawable.ic_phase,
        R.drawable.ic_cycle,
        R.drawable.ic_heat_transfer
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContentView(R.layout.activity_reference)

        ViewCompat.setOnApplyWindowInsetsListener(
            findViewById(R.id.referenceRoot)
        ) { view, insets ->

            val systemBars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars()
            )

            view.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                systemBars.bottom
            )

            insets
        }

        NavigationManager.setup(
            this,
            R.id.navReference
        )

        loadReference()
    }

    private fun loadReference() {

        val container = findViewById<LinearLayout>(
            R.id.referenceContainer
        )

        val repository = ReferenceRepository(this)

        container.removeAllViews()

        try {

            val items = repository.loadItems()

            items.forEachIndexed { index, item ->

                val card = layoutInflater.inflate(
                    R.layout.item_reference,
                    container,
                    false
                )

                val icon = card.findViewById<ImageView>(
                    R.id.itemIcon
                )

                val title = card.findViewById<TextView>(
                    R.id.itemTitle
                )

                val description = card.findViewById<TextView>(
                    R.id.itemDescription
                )

                icon.setImageResource(
                    referenceIcons.getOrElse(index) {
                        R.drawable.ic_reference
                    }
                )

                title.text = item.title
                description.text = item.description

                container.addView(card)
            }

        } catch (exception: Exception) {

            Log.e(
                "RefLine",
                "Failed to load reference",
                exception
            )

            container.removeAllViews()

            val errorText = TextView(this).apply {

                text = getString(
                    R.string.reference_error
                )

                textSize = 16f

                setTextColor(
                    ContextCompat.getColor(
                        this@ReferenceActivity,
                        R.color.ref_text_primary
                    )
                )
            }

            container.addView(errorText)
        }
    }
}
