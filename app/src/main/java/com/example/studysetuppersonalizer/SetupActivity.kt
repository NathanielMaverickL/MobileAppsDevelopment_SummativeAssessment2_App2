package com.example.studysetuppersonalizer

import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.studysetuppersonalizer.databinding.ActivitySetupBinding

class SetupActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySetupBinding

    private var selectedMusic = ""
    private var selectedLighting = ""
    private var selectedMode = ""

    // Track which button is selected per group
    private var selectedMusicBtn: Button? = null
    private var selectedLightingBtn: Button? = null
    private var selectedModeBtn: Button? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySetupBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // MUSIC
        binding.btnLofi.setOnClickListener {
            selectedMusic = "Lo-fi"
            highlightButton(binding.btnLofi, "music")
            updateSelectionDisplay()
        }
        binding.btnSilence.setOnClickListener {
            selectedMusic = "Silence"
            highlightButton(binding.btnSilence, "music")
            updateSelectionDisplay()
        }
        binding.btnCafeNoise.setOnClickListener {
            selectedMusic = "Cafe Noise"
            highlightButton(binding.btnCafeNoise, "music")
            updateSelectionDisplay()
        }

        // LIGHTING
        binding.btnBright.setOnClickListener {
            selectedLighting = "Bright"
            highlightButton(binding.btnBright, "lighting")
            updateSelectionDisplay()
        }
        binding.btnDim.setOnClickListener {
            selectedLighting = "Dim"
            highlightButton(binding.btnDim, "lighting")
            updateSelectionDisplay()
        }

        // MODE
        binding.btnFocus.setOnClickListener {
            selectedMode = "Focus"
            highlightButton(binding.btnFocus, "mode")
            updateSelectionDisplay()
        }
        binding.btnChill.setOnClickListener {
            selectedMode = "Chill"
            highlightButton(binding.btnChill, "mode")
            updateSelectionDisplay()
        }

        // SAVE
        binding.btnSaveSetup.setOnClickListener {
            if (selectedMusic.isEmpty() || selectedLighting.isEmpty() || selectedMode.isEmpty()) {
                Toast.makeText(this, "Please select all options first!", Toast.LENGTH_SHORT).show()
            } else {
                saveToSharedPreferences()
                Toast.makeText(this, "Setup saved! ✓", Toast.LENGTH_SHORT).show()
                startActivity(Intent(this, ViewSetupActivity::class.java))
            }
        }
    }

    private fun highlightButton(clicked: Button, group: String) {
        // Reset previous selection in this group
        when (group) {
            "music" -> {
                selectedMusicBtn?.setBackgroundColor(Color.parseColor("#B2C9AD"))
                selectedMusicBtn?.setTextColor(Color.parseColor("#4A6741"))
                selectedMusicBtn = clicked
            }
            "lighting" -> {
                selectedLightingBtn?.setBackgroundColor(Color.parseColor("#B2C9AD"))
                selectedLightingBtn?.setTextColor(Color.parseColor("#4A6741"))
                selectedLightingBtn = clicked
            }
            "mode" -> {
                selectedModeBtn?.setBackgroundColor(Color.parseColor("#B2C9AD"))
                selectedModeBtn?.setTextColor(Color.parseColor("#4A6741"))
                selectedModeBtn = clicked
            }
        }
        // Highlight the clicked button
        clicked.setBackgroundColor(Color.parseColor("#4A6741"))
        clicked.setTextColor(Color.WHITE)
    }

    private fun updateSelectionDisplay() {
        binding.tvCurrentSelections.text =
            "Selected: ${selectedMusic.ifEmpty { "?" }} | " +
                    "${selectedLighting.ifEmpty { "?" }} | " +
                    "${selectedMode.ifEmpty { "?" }}"
    }

    private fun saveToSharedPreferences() {
        val prefs = getSharedPreferences("StudySetup", Context.MODE_PRIVATE)
        prefs.edit()
            .putString("music", selectedMusic)
            .putString("lighting", selectedLighting)
            .putString("mode", selectedMode)
            .apply()
    }
}