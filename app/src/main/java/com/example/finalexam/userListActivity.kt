package com.example.finalexam

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class userListActivity : AppCompatActivity() {

    private lateinit var db: AppDatabase
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: UserAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_user_list) // layout with RecyclerView id recyclerviewUsers

        db = AppDatabase.getDatabase(this)
        recyclerView = findViewById(R.id.recyclerviewUsers)
        recyclerView.layoutManager = LinearLayoutManager(this)

        adapter = UserAdapter { user ->
            // click handling: navigate to details
            val intent = Intent(this, UserDetailsActivity::class.java)
            intent.putExtra(UserDetailsActivity.EXTRA_USER_ID, user.id)
            startActivity(intent)
        }

        recyclerView.adapter = adapter

        loadUsers()
    }

    private fun loadUsers() {
        lifecycleScope.launch {
            val users = withContext(Dispatchers.IO) {
                db.userDao().getAll()
            }
            // supply list to adapter on main thread
            adapter.submitList(users)
        }
    }

    override fun onResume() {
        super.onResume()
        // reload to reflect changes (simple approach)
        loadUsers()
    }
}
