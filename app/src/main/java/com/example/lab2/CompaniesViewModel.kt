package com.example.lab2

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

//Stores list of companies in a stateflow, so compose can react to changes
//Sits between CompanyDatabaseConnection and CompaniesScreen

class CompaniesViewModel(private val repo: CompanyDatabaseConnection = CompanyDatabaseConnection()) : ViewModel() {
    private val _companies = MutableStateFlow<List<CompanyModel>>(emptyList())
    val companies: StateFlow<List<CompanyModel>> = _companies


    init {
        observe()
    }

//Here is the state update
//Calls observeCompanies and updates _companies
    private fun observe() {
        repo.observeCompanies { list ->
            viewModelScope.launch {
                _companies.value = list
            }
        }
    }
}