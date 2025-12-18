package com.example.personaldataapp.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.personaldataapp.vm.PersonViewModel

@Composable
fun ListScreen(vm: PersonViewModel) {
    val people = vm.people.collectAsState().value

    Column(Modifier.padding(16.dp)) {

        Text(
            text = "Lista osób",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(Modifier.height(16.dp))

        if (people.isEmpty()) {
            Text(
                text = "Brak danych.",
                style = MaterialTheme.typography.bodyMedium
            )
        } else {
            LazyColumn {
                items(people, key = { it.id }) { p ->

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 12.dp),
                        shape = RoundedCornerShape(24.dp), // MOCNO zaokrąglone
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surface
                        ),
                        elevation = CardDefaults.cardElevation(
                            defaultElevation = 6.dp
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(20.dp)
                        ) {

                            Text(
                                text = "${p.firstName} ${p.lastName}",
                                style = MaterialTheme.typography.titleMedium
                            )

                            Spacer(Modifier.height(6.dp))
                            Text("Data ur.: ${p.birthDate}")
                            Text("Tel.: ${p.phone}")
                            Text("Email: ${p.email}")
                            Text("Adres: ${p.address}")

                            Spacer(Modifier.height(8.dp))
                            Text(
                                text = "ID: ${p.id}",
                                style = MaterialTheme.typography.labelSmall
                            )
                        }
                    }
                }
            }
        }
    }
}
