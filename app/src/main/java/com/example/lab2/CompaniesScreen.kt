package com.example.lab2

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.CardDefaults

@Composable
fun CompaniesScreen(viewModel: CompaniesViewModel) {
    val companies by viewModel.companies.collectAsState()


    LazyColumn(modifier = Modifier.padding(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {

        item {
            Text(
                text = "Simon's List of Companies:",
                style = MaterialTheme.typography.headlineSmall,
                modifier = Modifier.padding(20.dp)
            )
        }

        items(companies) { company ->
            CompanyItem(company)
        }
    }
}


@Composable
fun CompanyItem(company: CompanyModel) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 4.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(text = company.name ?: "Unnamed", style = MaterialTheme.typography.headlineSmall)
            Text(
                text = (company.industry ?: "Unknown") + " — " + (company.city ?: ""),
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}