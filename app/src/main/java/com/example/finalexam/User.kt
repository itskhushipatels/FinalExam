package com.example.finalexam

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class User(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,       // primary key, auto generated
    val name: String,      // required
    val email: String,     // required
    val age: Int           // required
)
