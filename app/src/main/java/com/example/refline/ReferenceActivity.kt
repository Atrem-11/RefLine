package com.example.refline

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ReferenceActivity : AppCompatActivity() {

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

        findViewById<Button>(R.id.backButton)
            .setOnClickListener {
                finish()
            }

        loadReference()
    }

    private fun loadReference() {

        val container = findViewById<LinearLayout>(
            R.id.referenceContainer
        )

        val repository = ReferenceRepository(this)

        try {

            val items = repository.loadItems()

            items.forEach { item ->

                val card = layoutInflater.inflate(
                    R.layout.item_reference,
                    container,
                    false
                )

                card.findViewById<TextView>(
                    R.id.itemTitle
                ).text = item.title

                card.findViewById<TextView>(
                    R.id.itemDescription
                ).text = item.description

                container.addView(card)
            }

        } catch (exception: Exception) {

            Log.e(
                "RefLine",
                "Failed to load reference",
                exception
            )

            val errorText = TextView(this).apply {
                text = getString(R.string.reference_error)
                textSize = 16f
            }

            container.addView(errorText)
        }
    }
}
