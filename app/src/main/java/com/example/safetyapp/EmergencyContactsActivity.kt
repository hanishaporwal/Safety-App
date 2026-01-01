package com.example.safetyapp

import android.os.Bundle
import android.text.InputType
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.safetyapp.databinding.ActivityEmergencyContactsBinding
import com.example.safetyapp.model.Contact
import com.example.safetyapp.repo.ContactsRepository

class EmergencyContactsActivity : AppCompatActivity() {
    private lateinit var binding: ActivityEmergencyContactsBinding
    private var contacts = mutableListOf<Contact>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEmergencyContactsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        loadContacts()
        renderContacts()

        binding.btnAddContact.setOnClickListener {
            if (contacts.size >= 6) {
                Toast.makeText(this, "Maximum 6 contacts allowed", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val name = binding.etContactName.text.toString().trim()
            val phone = binding.etContactPhone.text.toString().trim()
            if (name.isBlank() || phone.isBlank()) {
                Toast.makeText(this, "Enter name and phone", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val priority = contacts.size + 1
            contacts.add(Contact(name, phone, priority))
            ContactsRepository.saveContacts(this, contacts)
            renderContacts()
            binding.etContactName.setText("")
            binding.etContactPhone.setText("")
        }

        binding.btnSaveContacts.setOnClickListener {
            ContactsRepository.saveContacts(this, contacts)
            Toast.makeText(this, "Contacts saved", Toast.LENGTH_SHORT).show()
        }
    }

    private fun loadContacts() {
        contacts = ContactsRepository.getContacts(this)
    }

    private fun renderContacts() {
        binding.llContactsContainer.removeAllViews()
        contacts.sortedBy { it.priority }.forEachIndexed { idx, contact ->
            val view = layoutInflater.inflate(R.layout.item_contact, null)
            val priorityText = view.findViewById<TextView>(R.id.priorityText)
            val nameEdit = view.findViewById<EditText>(R.id.nameEdit)
            val phoneEdit = view.findViewById<EditText>(R.id.phoneEdit)
            val deleteBtn = view.findViewById<ImageButton>(R.id.deleteBtn)
            priorityText.text = "Priority ${contact.priority}"
            nameEdit.setText(contact.name)
            phoneEdit.setText(contact.phone)
            deleteBtn.setOnClickListener {
                contacts.removeAt(idx)
                // Reassign priorities
                contacts.forEachIndexed { i, c -> c.priority = i + 1 }
                ContactsRepository.saveContacts(this, contacts)
                renderContacts()
            }
            binding.llContactsContainer.addView(view)
        }
    }
}