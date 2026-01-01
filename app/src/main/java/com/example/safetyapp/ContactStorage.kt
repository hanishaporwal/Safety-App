package com.example.safetyapp

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

object ContactStorage {
    private const val PREF_NAME = "contacts_shared"
    private const val KEY = "contacts"

    fun save(context: Context, contacts: List<EmergencyContact>) {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        val json = Gson().toJson(contacts)
        prefs.edit().putString(KEY, json).apply()
    }

    fun load(context: Context): MutableList<EmergencyContact> {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        val json = prefs.getString(KEY, null) ?: return mutableListOf()
        val type = object : TypeToken<MutableList<EmergencyContact>>() {}.type
        return Gson().fromJson(json, type)
    }
}