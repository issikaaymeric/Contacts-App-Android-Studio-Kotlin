package com.example.contactsapp

import android.content.Intent
import android.os.Bundle
import android.provider.ContactsContract
import android.widget.*
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity

class CreateNewContactActivity : AppCompatActivity() {

    private lateinit var nameEdt: EditText
    private lateinit var phoneEdt: EditText
    private lateinit var emailEdt: EditText

    // ✅ Modern Activity Result API — replaces startActivityForResult + onActivityResult
    private val addContactLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == RESULT_OK) {
            Toast.makeText(this, "Contact added!", Toast.LENGTH_SHORT).show()
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        } else {
            Toast.makeText(this, "Cancelled.", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_create_new_contact)

        nameEdt = findViewById(R.id.enterName)
        phoneEdt = findViewById(R.id.enterNumber)
        emailEdt = findViewById(R.id.enterEmail)

        findViewById<Button>(R.id.saveButton).setOnClickListener {
            val name = nameEdt.text.toString().trim()
            val phone = phoneEdt.text.toString().trim()
            val email = emailEdt.text.toString().trim()

            if (name.isEmpty() || phone.isEmpty() || email.isEmpty()) {
                Toast.makeText(this, "Please fill all fields.", Toast.LENGTH_SHORT).show()
            } else {
                val intent = Intent(ContactsContract.Intents.Insert.ACTION).apply {
                    type = ContactsContract.RawContacts.CONTENT_TYPE
                    putExtra(ContactsContract.Intents.Insert.NAME, name)
                    putExtra(ContactsContract.Intents.Insert.PHONE, phone)
                    putExtra(ContactsContract.Intents.Insert.EMAIL, email)
                }
                addContactLauncher.launch(intent) // ✅ replaces startActivityForResult
            }
        }
    }
}