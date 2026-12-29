package com.example.refline

import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.SeekBar
import android.widget.Spinner
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.content.Intent
import android.widget.Button


class MainActivity : AppCompatActivity() {

    private var selectedModel = DemoModel.MODEL_1
    private var temperature = 20

    private lateinit var temperatureText: TextView
    private lateinit var demoChart: DemoChartView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(
            findViewById(R.id.main)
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

        temperatureText = findViewById(R.id.temperatureText)
        demoChart = findViewById(R.id.demoChart)

        val modelSpinner =
            findViewById<Spinner>(R.id.modelSpinner)

        val temperatureSlider =
            findViewById<SeekBar>(R.id.temperatureSlider)

        val adapter = ArrayAdapter.createFromResource(
            this,
            R.array.demo_models,
            android.R.layout.simple_spinner_item
        )

        adapter.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item
        )

        modelSpinner.adapter = adapter

        modelSpinner.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {

                override fun onItemSelected(
                    parent: AdapterView<*>?,
                    view: View?,
                    position: Int,
                    id: Long
                ) {
                    selectedModel = DemoModel.entries[position]
                    updateScreen()
                }

                override fun onNothingSelected(
                    parent: AdapterView<*>?
                ) = Unit
            }

        temperatureSlider.setOnSeekBarChangeListener(
            object : SeekBar.OnSeekBarChangeListener {

                override fun onProgressChanged(
                    seekBar: SeekBar?,
                    progress: Int,
                    fromUser: Boolean
                ) {
                    temperature = progress - 30
                    updateScreen()
                }

                override fun onStartTrackingTouch(
                    seekBar: SeekBar?
                ) = Unit

                override fun onStopTrackingTouch(
                    seekBar: SeekBar?
                ) = Unit
            }
        )

        findViewById<Button>(
            R.id.openReferenceButton
        ).setOnClickListener {

            val intent = Intent(
                this,
                ReferenceActivity::class.java
            )

            startActivity(intent)
        }

        findViewById<Button>(
            R.id.openSettingsButton
        ).setOnClickListener {

            val intent = Intent(
                this,
                SettingsActivity::class.java
            )

            startActivity(intent)
        }



        updateScreen()
    }


    private fun updateScreen() {

        temperatureText.text = getString(
            R.string.temperature_value,
            temperature
        )

        demoChart.updateChart(
            temperature,
            selectedModel
        )
    }
}
