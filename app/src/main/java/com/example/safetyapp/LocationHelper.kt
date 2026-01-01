package com.example.safetyapp

import android.annotation.SuppressLint
import android.content.Context
import android.location.Location
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices

object LocationHelper {
    @SuppressLint("MissingPermission")
    fun getLastLocation(context: Context, onResult: (Location?) -> Unit) {
        val fusedLocationClient: FusedLocationProviderClient = LocationServices.getFusedLocationProviderClient(context)
        fusedLocationClient.lastLocation
            .addOnSuccessListener { location: Location? ->
                onResult(location)
            }
            .addOnFailureListener {
                onResult(null)
            }
    }
}