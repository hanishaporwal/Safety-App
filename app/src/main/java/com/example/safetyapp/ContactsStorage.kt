package com.example.safetyapp

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

object ContactsStorage {
    private const val PREFS_NAME = "emergency_contacts"
    private const val KEY = "contacts_list"

    fun saveContacts(context: Context, contacts: List<EmergencyContact>) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val json = Gson().toJson(contacts)
        prefs.edit().putString(KEY, json).apply()
    }

    fun loadContacts(context: Context): MutableList<EmergencyContact> {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val json = prefs.getString(KEY, null)
        return if (json != null) {
            val type = object : TypeToken<List<EmergencyContact>>() {}.type
            Gson().fromJson<List<EmergencyContact>>(json, type).toMutableList()
        } else mutableListOf()
    }
}