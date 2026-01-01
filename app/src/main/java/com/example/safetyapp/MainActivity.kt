package com.example.safetyapp

import android.Manifest
import android.app.AlertDialog
import android.content.Intent
import android.content.pm.PackageManager
import android.location.Location
import android.net.Uri
import android.os.Bundle
import android.os.CountDownTimer
import android.os.Handler
import android.os.Looper
import android.telephony.SmsManager
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import com.google.android.material.button.MaterialButton

class MainActivity : AppCompatActivity() {

    private val PERMISSIONS_REQUEST_CODE = 1001
    private var tapCount = 0
    private val tapHandler = Handler(Looper.getMainLooper())
    private lateinit var panicButton: MaterialButton

    private var isCallingSequence = false
    private var callTimeoutTimer: CountDownTimer? = null

    private val requiredPermissions = arrayOf(
        Manifest.permission.ACCESS_FINE_LOCATION,
        Manifest.permission.ACCESS_COARSE_LOCATION,
        Manifest.permission.SEND_SMS,
        Manifest.permission.CALL_PHONE,
        Manifest.permission.READ_CONTACTS
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        if (!hasAllPermissions()) {
            ActivityCompat.requestPermissions(this, requiredPermissions, PERMISSIONS_REQUEST_CODE)
        }

        panicButton = findViewById(R.id.panicButton)
        panicButton.setOnClickListener {
            tapCount++
            tapHandler.removeCallbacksAndMessages(null)
            tapHandler.postDelayed({
                if (tapCount >= 5) {
                    startEmergencyCalls()
                } else if (tapCount >= 3) {
                    sendEmergencySMS()
                }
                tapCount = 0
            }, 1000)
        }

        findViewById<Button>(R.id.contactsBtn).setOnClickListener {
            startActivity(Intent(this, ContactsActivity::class.java))
        }

        findViewById<Button>(R.id.settingsBtn).setOnClickListener {
            startActivity(Intent(this, SettingsActivity::class.java))
        }
    }

    private fun hasAllPermissions(): Boolean {
        return requiredPermissions.all {
            ActivityCompat.checkSelfPermission(this, it) == PackageManager.PERMISSION_GRANTED
        }
    }

    private fun getEmergencyContacts(): List<EmergencyContact> {
        return ContactsStorage.loadContacts(this)
    }

    private fun sendEmergencySMS() {
        val contacts = getEmergencyContacts()
        if (contacts.isEmpty()) {
            Toast.makeText(this, "No emergency contacts saved!", Toast.LENGTH_SHORT).show()
            return
        }
        LocationHelper.getLastLocation(this) { location: Location? ->
            val msg = buildEmergencyMessage(location)
            val smsManager = SmsManager.getDefault()
            for (contact in contacts) {
                if (contact.phone.isNotBlank()) {
                    smsManager.sendTextMessage(contact.phone, null, msg, null, null)
                }
            }
            Toast.makeText(this, "Emergency SMS sent to all contacts.", Toast.LENGTH_LONG).show()
        }
    }

    private fun buildEmergencyMessage(location: Location?): String {
        val base = "EMERGENCY! I need help. My location:"
        return if (location != null) {
            "$base https://maps.google.com/?q=${location.latitude},${location.longitude}"
        } else {
            "$base Location not available."
        }
    }

    private fun startEmergencyCalls() {
        val contacts = getEmergencyContacts()
        if (contacts.isEmpty()) {
            Toast.makeText(this, "No emergency contacts saved!", Toast.LENGTH_SHORT).show()
            return
        }
        isCallingSequence = true
        callNextContactWithTimeout(contacts, 0)
    }

    private fun callNextContactWithTimeout(contacts: List<EmergencyContact>, index: Int) {
        if (!isCallingSequence) return // User canceled

        if (index >= contacts.size) {
            isCallingSequence = false
            Toast.makeText(this, "All calls attempted.", Toast.LENGTH_SHORT).show()
            return
        }
        val phone = contacts[index].phone
        if (phone.isNotBlank()) {
            val intent = Intent(Intent.ACTION_CALL)
            intent.data = Uri.parse("tel:$phone")
            if (ActivityCompat.checkSelfPermission(this, Manifest.permission.CALL_PHONE) == PackageManager.PERMISSION_GRANTED) {
                showCallingDialog(contacts, index)
                startActivity(intent)
                // Changed here: Timer is now 10 seconds (10000 ms)
                callTimeoutTimer = object : CountDownTimer(10000, 1000) {
                    override fun onTick(millisUntilFinished: Long) {}
                    override fun onFinish() {
                        callNextContactWithTimeout(contacts, index + 1)
                    }
                }.start()
            }
        } else {
            callNextContactWithTimeout(contacts, index + 1)
        }
    }

    private fun showCallingDialog(contacts: List<EmergencyContact>, index: Int) {
        val dialog = AlertDialog.Builder(this)
            .setTitle("Calling ${contacts[index].name}")
            .setMessage("If not picked in 10s, next contact will be called.\nTap Cancel to stop the sequence.")
            .setCancelable(false)
            .setNegativeButton("Cancel") { d, _ ->
                isCallingSequence = false
                callTimeoutTimer?.cancel()
                d.dismiss()
            }.create()
        dialog.show()
    }

    override fun onRequestPermissionsResult(requestCode: Int, permissions: Array<out String>, grantResults: IntArray) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == PERMISSIONS_REQUEST_CODE) {
            if (!hasAllPermissions()) {
                Toast.makeText(this, "Please grant all permissions for the app to work.", Toast.LENGTH_LONG).show()
                finish()
            }
        }
    }
}