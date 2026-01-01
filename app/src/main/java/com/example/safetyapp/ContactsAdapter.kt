package com.example.safetyapp

import android.content.Context
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ContactsAdapter(
    private val context: Context,
    private val contacts: MutableList<EmergencyContact>
) : RecyclerView.Adapter<ContactsAdapter.ContactViewHolder>() {

    fun addEmptyContact() {
        contacts.add(EmergencyContact())
        notifyItemInserted(contacts.size - 1)
    }

    fun getContacts(): List<EmergencyContact> = contacts

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ContactViewHolder {
        val view = LayoutInflater.from(context).inflate(R.layout.item_contact, parent, false)
        return ContactViewHolder(view)
    }

    override fun getItemCount() = contacts.size

    override fun onBindViewHolder(holder: ContactViewHolder, position: Int) {
        val contact = contacts[position]
        holder.priorityText.text = "Priority ${position + 1}"
        holder.nameEdit.setText(contact.name)
        holder.phoneEdit.setText(contact.phone)
        holder.deleteBtn.setOnClickListener {
            contacts.removeAt(position)
            notifyDataSetChanged()
        }
        holder.upBtn.setOnClickListener {
            if (position > 0) {
                val moved = contacts.removeAt(position)
                contacts.add(position - 1, moved)
                notifyDataSetChanged()
            }
        }
        holder.downBtn.setOnClickListener {
            if (position < contacts.size - 1) {
                val moved = contacts.removeAt(position)
                contacts.add(position + 1, moved)
                notifyDataSetChanged()
            }
        }
        holder.nameEdit.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                contact.name = s.toString()
            }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })
        holder.phoneEdit.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                contact.phone = s.toString()
            }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })
    }

    class ContactViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val priorityText: TextView = view.findViewById(R.id.priorityText)
        val nameEdit: EditText = view.findViewById(R.id.nameEdit)
        val phoneEdit: EditText = view.findViewById(R.id.phoneEdit)
        val deleteBtn: ImageButton = view.findViewById(R.id.deleteBtn)
        val upBtn: ImageButton = view.findViewById(R.id.upBtn)
        val downBtn: ImageButton = view.findViewById(R.id.downBtn)
    }
}