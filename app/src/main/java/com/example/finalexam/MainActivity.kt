package com.example.finalexam

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnAddUser = findViewById<Button>(R.id.buttonAddUser)
        val btnViewUsers = findViewById<Button>(R.id.buttonViewUsers)

        btnAddUser.setOnClickListener {
            val intent = Intent(this, AddUserActivity::class.java)
            startActivity(intent)
        }

        btnViewUsers.setOnClickListener {
            val intent = Intent(this, userListActivity::class.java)
            startActivity(intent)
        }
    }
}
