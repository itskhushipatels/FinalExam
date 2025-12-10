package com.example.finalexam

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class AddUserActivity : AppCompatActivity() {

    private lateinit var nameEt: EditText
    private lateinit var emailEt: EditText
    private lateinit var ageEt: EditText
    private lateinit var saveBtn: Button
    private lateinit var db: AppDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_user) // create this layout with EditTexts + Button

        nameEt = findViewById(R.id.editTextName)
        emailEt = findViewById(R.id.editTextEmail)
        ageEt = findViewById(R.id.editTextAge)
        saveBtn = findViewById(R.id.buttonSave)

        db = AppDatabase.getDatabase(this)

        saveBtn.setOnClickListener {
            onSaveClicked()
        }
    }

    private fun onSaveClicked() {
        val name = nameEt.text.toString().trim()
        val email = emailEt.text.toString().trim()
        val ageText = ageEt.text.toString().trim()

        // Basic validation
        if (name.isEmpty()) {
            nameEt.error = "Name required"
            return
        }
        if (email.isEmpty()) {
            emailEt.error = "Email required"
            return
        }
        val age = ageText.toIntOrNull()
        if (age == null) {
            ageEt.error = "Valid age required"
            return
        }

        // Insert using coroutine on IO dispatcher
        lifecycleScope.launch {
            // Move DB work to IO dispatcher
            val newId = withContext(Dispatchers.IO) {
                db.userDao().insert(User(name = name, email = email, age = age))
            }

            // Back on Main dispatcher for UI actions
            if (newId > 0) {
                Toast.makeText(this@AddUserActivity, "User saved (id=$newId)", Toast.LENGTH_SHORT).show()
                finish() // close the activity and return to list
            } else {
                Toast.makeText(this@AddUserActivity, "Error saving user", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
