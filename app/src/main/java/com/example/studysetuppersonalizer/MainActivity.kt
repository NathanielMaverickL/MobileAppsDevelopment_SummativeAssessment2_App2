package com.example.studysetuppersonalizer

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import com.example.studysetuppersonalizer.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Apply saved dark mode preference before layout loads
        val prefs = getSharedPreferences("StudySetup", Context.MODE_PRIVATE)
        val isDark = prefs.getBoolean("darkMode", false)
        AppCompatDelegate.setDefaultNightMode(
            if (isDark) AppCompatDelegate.MODE_NIGHT_YES
            else AppCompatDelegate.MODE_NIGHT_NO
        )

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Set switch to match saved state
        binding.switchDarkMode.isChecked = isDark

        // Dark mode toggle
        binding.switchDarkMode.setOnCheckedChangeListener { _, isChecked ->
            prefs.edit().putBoolean("darkMode", isChecked).apply()
            AppCompatDelegate.setDefaultNightMode(
                if (isChecked) AppCompatDelegate.MODE_NIGHT_YES
                else AppCompatDelegate.MODE_NIGHT_NO
            )
        }

        binding.btnStartSetup.setOnClickListener {
            startActivity(Intent(this, SetupActivity::class.java))
        }

        binding.btnViewSetup.setOnClickListener {
            startActivity(Intent(this, ViewSetupActivity::class.java))
        }

        binding.btnInstructions.setOnClickListener {
            showInstructionsDialog()
        }
    }

    private fun showInstructionsDialog() {
        AlertDialog.Builder(this)
            .setTitle("📖 How to Use This App")
            .setMessage(
                "Welcome to Study Setup Personalizer!\n\n" +
                        "🎯 GETTING STARTED\n" +
                        "Tap 'Start Setup' to begin choosing your ideal study environment.\n\n" +
                        "🎵 MUSIC\n" +
                        "Choose the background sound that helps you focus best.\n\n" +
                        "💡 LIGHTING\n" +
                        "Select your preferred lighting condition.\n\n" +
                        "⚡ MODE\n" +
                        "Pick Focus for deep work, or Chill for relaxed studying.\n\n" +
                        "💾 SAVING\n" +
                        "Tap 'Save Setup' when done. Your choices are stored on your device.\n\n" +
                        "👁️ VIEWING\n" +
                        "Tap 'View My Setup' anytime to see or edit your saved preferences.\n\n" +
                        "🌙 DARK MODE\n" +
                        "Use the toggle on the home screen to switch themes."
            )
            .setPositiveButton("Let's Go! 🚀") { dialog, _ -> dialog.dismiss() }
            .setCancelable(true)
            .show()
    }
}