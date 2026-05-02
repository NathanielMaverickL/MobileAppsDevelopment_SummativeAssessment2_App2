package com.example.studysetuppersonalizer

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.studysetuppersonalizer.databinding.ActivityViewSetupBinding

class ViewSetupActivity : AppCompatActivity() {

    private lateinit var binding: ActivityViewSetupBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityViewSetupBinding.inflate(layoutInflater)
        setContentView(binding.root)

        loadFromSharedPreferences()

        binding.btnEditSetup.setOnClickListener {
            startActivity(Intent(this, SetupActivity::class.java))
        }
    }

    private fun loadFromSharedPreferences() {
        val prefs = getSharedPreferences("StudySetup", Context.MODE_PRIVATE)
        binding.tvMusic.text = prefs.getString("music", "Not set yet")
        binding.tvLighting.text = prefs.getString("lighting", "Not set yet")
        binding.tvMode.text = prefs.getString("mode", "Not set yet")
    }
}