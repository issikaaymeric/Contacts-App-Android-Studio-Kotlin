package com.example.contactsapp

import android.content.Context
import android.content.Intent
import android.view.*
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class Adapter(
    private val context: Context,
    private var contactsArrayList: ArrayList<Contacts>
) : RecyclerView.Adapter<Adapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(context).inflate(R.layout.contacts_rv_item, parent, false)
        return ViewHolder(view)
    }

    fun filterList(filterList: ArrayList<Contacts>) {
        contactsArrayList = filterList
        notifyItemRangeChanged(0, itemCount)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val contact = contactsArrayList[position]
        holder.contactTV.text = contact.userName
        holder.itemView.setOnClickListener {
            val intent = Intent(context, ContactDetailActivity::class.java).apply {
                putExtra("name", contact.userName)
                putExtra("contact", contact.contactNumber)
            }
            context.startActivity(intent)
        }
    }

    override fun getItemCount() = contactsArrayList.size

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val contactTV: TextView = itemView.findViewById(R.id.contactName)
    }
}