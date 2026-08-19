package com.example.test8.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.test8.model.Booking

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListScreen(
    lists: List<Booking>,
    navController: NavController
){
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Active Bookings", style = MaterialTheme.typography.headlineMedium)
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = {navController.navigate("form")}) {
                Icon(Icons.Filled.Add, contentDescription = "Add")
            }
        }
    ) {innerPadding ->
        if (lists.isEmpty()){
            Box(modifier = Modifier.fillMaxSize().padding(innerPadding)){
                Text("No data in list")
            }
        }else {
            Card(
                modifier = Modifier.fillMaxSize().padding(innerPadding).padding(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            ) {
                LazyColumn (
                    modifier = Modifier.fillMaxWidth().padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    items(lists, key = {it.id}){
                        booking ->
                        BookingCard(booking, navController)
                    }
                }
            }
        }
    }
}

@Composable
fun BookingCard(
    booking: Booking,
    navController: NavController
){
    Card(modifier = Modifier.fillMaxWidth().padding(16.dp).clickable(onClick = {navController.navigate("detail/${booking.id}")})) {
        Row(
        modifier = Modifier.fillMaxWidth().padding(8.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
            Text(booking.id.toString(), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Spacer(Modifier.width(8.dp))
            Column(
                modifier = Modifier.padding(8.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Text(buildString {
                    append(booking.ic)
                    append(" ---> ")
                    append(booking.name)
                }, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)

                Text(buildString {
                    append(booking.venue)
                    append(" & ")
                    append(booking.type)
                }, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)

            }

    }

    }
}