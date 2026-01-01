package com.example.safetyapp

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import com.google.android.material.button.MaterialButton

class SettingsActivity : AppCompatActivity() {

    private lateinit var locationStatus: TextView
    private lateinit var locationToggle: Switch
    private lateinit var themeGroup: RadioGroup
    private lateinit var clearContactsBtn: MaterialButton
    private lateinit var aboutText: TextView

    private var locationSharingEnabled = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        locationStatus = findViewById(R.id.locationStatus)
        locationToggle = findViewById(R.id.locationSwitch)
        themeGroup = findViewById(R.id.themeRadioGroup)
        clearContactsBtn = findViewById(R.id.clearContactsBtn)
        aboutText = findViewById(R.id.aboutText)

        locationToggle.isChecked = locationSharingEnabled
        locationToggle.setOnCheckedChangeListener { _, isChecked ->
            locationSharingEnabled = isChecked
            Toast.makeText(this, if (isChecked) "Location sharing enabled" else "Location sharing disabled", Toast.LENGTH_SHORT).show()
        }

        themeGroup.setOnCheckedChangeListener { _, checkedId ->
            when (checkedId) {
                R.id.themeLight -> AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
                R.id.themeDark -> AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
                R.id.themeAuto -> AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM)
            }
        }

        clearContactsBtn.setOnClickListener {
            ContactsStorage.saveContacts(this, emptyList())
            Toast.makeText(this, "All emergency contacts cleared.", Toast.LENGTH_SHORT).show()
        }

        aboutText.text = "Safety App v1.0\nCreated for emergency help. Press the Panic Button 3 times for SMS, 5 times to call contacts in sequence. Developed with ❤️."

        updateLocationStatus()
    }

    private fun updateLocationStatus() {
        LocationHelper.getLastLocation(this) { location ->
            if (location != null) {
                locationStatus.text = "📍 Last location:\n${location.latitude}, ${location.longitude}\n(Tap to copy)"
                locationStatus.setOnClickListener {
                    val clipboard = getSystemService(CLIPBOARD_SERVICE) as android.content.ClipboardManager
                    val clip = android.content.ClipData.newPlainText("Location", "${location.latitude},${location.longitude}")
                    clipboard.setPrimaryClip(clip)
                    Toast.makeText(this, "Location copied!", Toast.LENGTH_SHORT).show()
                }
            } else {
                locationStatus.text = "📍 Last location: Not available"
            }
        }
    }
}