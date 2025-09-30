package com.example.lab2

import android.util.Log
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener


//This file handles the database operations
//Fetches from the company node
//Provides callback


class CompanyDatabaseConnection {
    private val db = FirebaseDatabase.getInstance(
        "https://companies-b7617-default-rtdb.europe-west1.firebasedatabase.app"
    )
    private val companiesRef = db.getReference("companies")

    //Below is a callback
    fun observeCompanies(onUpdate: (List<CompanyModel>) -> Unit) {
        companiesRef.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val list = mutableListOf<CompanyModel>()
                for (child in snapshot.children) {
                    val company = child.getValue(CompanyModel::class.java)
                    if (company != null) {
                        if (company.id.isNullOrBlank()) company.id = child.key
                        list.add(company)
                    }
                }
                Log.d("CompanyRepo", "Fetched companies: $list")
                onUpdate(list)
            }

            override fun onCancelled(error: DatabaseError) {
                Log.e("CompanyRepo", "Database error: ${error.message}")
                onUpdate(emptyList())
            }
        })
    }
}