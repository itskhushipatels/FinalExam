package com.example.finalexam

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class UserDetailsActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_USER_ID = "extra_user_id"
    }

    private lateinit var tvName: TextView
    private lateinit var tvEmail: TextView
    private lateinit var tvAge: TextView
    private lateinit var db: AppDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_user_details)

        tvName = findViewById(R.id.tvName)
        tvEmail = findViewById(R.id.tvEmail)
        tvAge = findViewById(R.id.tvAge)

        db = AppDatabase.getDatabase(this)

        val userId = intent.getIntExtra(EXTRA_USER_ID, -1)

        if (userId == -1) {
            tvName.text = "Invalid user"
            return
        }

        lifecycleScope.launch {
            val user = withContext(Dispatchers.IO) {
                db.userDao().getById(userId)
            }

            if (user != null) {
                tvName.text = user.name
                tvEmail.text = user.email
                tvAge.text = user.age.toString()
            } else {
                tvName.text = "User not found"
            }
        }
    }
}
