package com.example.lab2


import android.app.Application
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.ktx.Firebase

//This application runs first,
class MyApplication : Application() {
    override fun onCreate() {
        super.onCreate()

        try {
            FirebaseDatabase.getInstance().setPersistenceEnabled(true)
        } catch (e: Exception) {
        }
    }
}