package com.example.safetyapp.repo

import android.content.Context
import android.content.SharedPreferences
import com.example.safetyapp.model.Contact
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

object ContactsRepository {
    private const val PREFS_NAME = "contacts_prefs"
    private const val CONTACTS_KEY = "contacts_list"

    fun saveContacts(context: Context, contacts: List<Contact>) {
        val prefs: SharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit().putString(CONTACTS_KEY, Gson().toJson(contacts)).apply()
    }

    fun getContacts(context: Context): MutableList<Contact> {
        val prefs: SharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val json = prefs.getString(CONTACTS_KEY, "[]")
        val type = object : TypeToken<MutableList<Contact>>() {}.type
        return Gson().fromJson(json, type)
    }
}