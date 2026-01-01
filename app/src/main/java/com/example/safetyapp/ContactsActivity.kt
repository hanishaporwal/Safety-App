package com.example.safetyapp

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton

class ContactsActivity : AppCompatActivity() {
    private lateinit var contactsAdapter: ContactsAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_contacts)

        val initialContacts = ContactsStorage.loadContacts(this)
        val recyclerView = findViewById<RecyclerView>(R.id.contactsRecyclerView)
        contactsAdapter = ContactsAdapter(this, initialContacts)
        recyclerView.adapter = contactsAdapter
        recyclerView.layoutManager = LinearLayoutManager(this)

        findViewById<MaterialButton>(R.id.addContactBtn).setOnClickListener {
            if (contactsAdapter.itemCount >= 6) {
                Toast.makeText(this, "Maximum 6 contacts allowed!", Toast.LENGTH_SHORT).show()
            } else {
                contactsAdapter.addEmptyContact()
            }
        }
        findViewById<MaterialButton>(R.id.saveContactsBtn).setOnClickListener {
            val contacts = contactsAdapter.getContacts().filter { it.name.isNotBlank() && it.phone.isNotBlank() }
            ContactsStorage.saveContacts(this, contacts)
            Toast.makeText(this, "Contacts saved!", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}