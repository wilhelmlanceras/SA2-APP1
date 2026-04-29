package com.example.lakbaytopilipinas

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import android.graphics.Color

class MainActivity : AppCompatActivity() {

    private val selectedPreferences = mutableSetOf<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val buttons = listOf(
            findViewById<Button>(R.id.btnBeach),
            findViewById<Button>(R.id.btnFood),
            findViewById<Button>(R.id.btnBudget),
            findViewById<Button>(R.id.btnHistory),
            findViewById<Button>(R.id.btnLuxury),
            findViewById<Button>(R.id.btnRelax),
            findViewById<Button>(R.id.btnCold),
            findViewById<Button>(R.id.btnAdventure),
            findViewById<Button>(R.id.btnNightlife)
        )

        val lightGreen = Color.parseColor("#99AD7A")
        val darkGreen = Color.parseColor("#546B41")

        buttons.forEach { button ->

            val key = button.text.toString().trim().lowercase()

            button.setBackgroundColor(lightGreen)
            button.setTextColor(Color.WHITE)

            button.setOnClickListener {

                if (selectedPreferences.contains(key)) {
                    selectedPreferences.remove(key)

                    button.setBackgroundColor(lightGreen)

                } else {
                    selectedPreferences.add(key)

                    button.setBackgroundColor(darkGreen)
                }
            }
        }

        findViewById<Button>(R.id.btnCalculate).setOnClickListener {
            calculateDestination()
        }

        findViewById<Button>(R.id.btnReset).setOnClickListener {
            selectedPreferences.clear()

            buttons.forEach {
                it.setBackgroundColor(lightGreen)
            }
        }
    }

    private fun calculateDestination() {

        val prefs = selectedPreferences

        // ✅ CASE 1: NOTHING SELECTED (GOOD UX FIX)
        if (prefs.isEmpty()) {
            androidx.appcompat.app.AlertDialog.Builder(this)
                .setTitle("No Preferences Selected")
                .setMessage("Please select at least one travel preference to get your best destination match.")
                .setPositiveButton("OK", null)
                .show()
            return
        }

        val scores = mutableMapOf(
            "Cebu" to 0,
            "Palawan" to 0,
            "Boracay" to 0,
            "Baguio" to 0,
            "Vigan" to 0,
            "Siargao" to 0,
            "Bohol" to 0,
            "Davao" to 0,
            "Sagada" to 0,
            "Zambales" to 0,
            "Camiguin" to 0
        )

        fun add(vararg places: String, points: Int) {
            for (place in places) {
                scores[place] = scores[place]!! + points
            }
        }

        if (prefs.contains("beach")) {
            add("Palawan", "Boracay", "Siargao", "Zambales", "Camiguin", points = 3)
        }

        if (prefs.contains("food")) {
            add("Cebu", "Davao", "Vigan", "Bohol", points = 3)
        }

        if (prefs.contains("budget")) {
            add("Vigan", "Zambales", "Davao", "Cebu", points = 3)
        }

        if (prefs.contains("history")) {
            add("Vigan", "Bohol", "Cebu", points = 3)
        }

        if (prefs.contains("luxury")) {
            add("Boracay", "Palawan", points = 3)
        }

        if (prefs.contains("relax")) {
            add("Camiguin", "Bohol", "Boracay", points = 3)
        }

        if (prefs.contains("cold")) {
            add("Baguio", "Sagada", points = 4)
        }

        if (prefs.contains("adventure")) {
            add("Palawan", "Siargao", "Sagada", points = 4)
        }

        if (prefs.contains("nightlife")) {
            add("Boracay", "Cebu", "Davao", points = 3)
        }

        val best = scores.maxByOrNull { it.value }!!.key

        val result = when (best) {
            "Palawan" -> Pair("Palawan", "Island paradise with adventure and nature.")
            "Boracay" -> Pair("Boracay", "Beach life with nightlife and relaxation.")
            "Baguio" -> Pair("Baguio", "Cool climate and scenic views.")
            "Vigan" -> Pair("Vigan", "History, culture, and budget travel.")
            "Siargao" -> Pair("Siargao", "Surfing and island lifestyle.")
            "Bohol" -> Pair("Bohol", "Nature, history, and relaxed travel.")
            "Davao" -> Pair("Davao", "City life with food and safety.")
            "Sagada" -> Pair("Sagada", "Mountains, caves, and adventure.")
            "Zambales" -> Pair("Zambales", "Quick beach getaway.")
            "Camiguin" -> Pair("Camiguin", "Quiet island escape.")
            else -> Pair("Cebu", "Balanced city with food and beaches.")
        }

        val dialog = DestinationDialogFragment(result.first, result.second)
        dialog.show(supportFragmentManager, "destinationDialog")
    }
}