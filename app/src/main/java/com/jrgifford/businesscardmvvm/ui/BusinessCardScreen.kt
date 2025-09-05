package com.jrgifford.businesscardmvvm.ui

import androidx.compose.material3.ExperimentalMaterial3Api

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DividerDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.jrgifford.businesscardmvvm.model.BusinessCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BusinessCardScreen(
    state: UiState,
    onShare: () -> Unit
) {
    Scaffold { inner ->
        when {
            state.loading -> Loading(modifier = Modifier.padding(inner))
            state.card != null -> CardContent(
                modifier = Modifier.padding(inner),
                card = state.card,
                onShare = onShare
            )

            else -> ErrorState(
                modifier = Modifier.padding(inner),
                message = state.error ?: "Unknown error"
            )
        }
    }
}


@Composable
private fun Loading(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) { CircularProgressIndicator() }
}


@Composable
private fun ErrorState(modifier: Modifier = Modifier, message: String) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Error: ${'$'}message", style = MaterialTheme.typography.bodyLarge)
        Spacer(Modifier.height(12.dp))
        Text("Please try again")
    }
}


@Composable
private fun CardContent(
    modifier: Modifier = Modifier,
    card: BusinessCard,
    onShare: () -> Unit
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    card.name,
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(card.title, style = MaterialTheme.typography.titleMedium)
                HorizontalDivider(
                    Modifier.padding(vertical = 8.dp),
                    DividerDefaults.Thickness,
                    DividerDefaults.color
                )
                InfoRow(
                    icon = { Icon(Icons.Default.Email, contentDescription = null) },
                    text = card.email
                )
                InfoRow(
                    icon = { Icon(Icons.Default.Phone, contentDescription = null) },
                    text = card.phone
                )
                InfoRow(
                    icon = { Icon(Icons.Default.Language, contentDescription = null) },
                    text = card.website
                )
                InfoRow(
                    icon = { Icon(Icons.Default.LocationOn, contentDescription = null) },
                    text = card.location
                )
                if (card.bio.isNotBlank()) {
                    HorizontalDivider(
                        Modifier.padding(vertical = 8.dp),
                        DividerDefaults.Thickness,
                        DividerDefaults.color
                    )
                    Text(card.bio, style = MaterialTheme.typography.bodyMedium)
                }
            }
        }
        Button(onClick = onShare) { Text("Share") }
    }
}


@Composable
private fun InfoRow(icon: @Composable () -> Unit, text: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        icon()
        Spacer(Modifier.width(18.dp))
        Text(text = text, style = MaterialTheme.typography.bodyLarge) // ✅ not "${'$'}text"
    }
}