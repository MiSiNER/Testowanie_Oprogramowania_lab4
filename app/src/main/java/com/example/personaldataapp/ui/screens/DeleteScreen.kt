package com.example.personaldataapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.personaldataapp.vm.PersonViewModel

@Composable
fun DeleteScreen(vm: PersonViewModel) {
    val people = vm.people.collectAsState().value
    val openDialog = remember { mutableStateOf(false) }

    Column(Modifier.padding(16.dp)) {

        Text(
            text = "Usuń rekord",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(Modifier.height(16.dp))

        Button(
            onClick = { openDialog.value = true },
            enabled = people.isNotEmpty(),
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp),
            shape = MaterialTheme.shapes.extraLarge,
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary
            )
        ) {
            Text("Usuń wszystko")
        }

        Spacer(Modifier.height(16.dp))

        if (people.isEmpty()) {
            Text(
                text = "Brak danych do usunięcia.",
                style = MaterialTheme.typography.bodyMedium
            )
        } else {
            Text(
                text = "Kliknij „Usuń” przy wybranej osobie:",
                style = MaterialTheme.typography.bodyMedium
            )

            Spacer(Modifier.height(12.dp))

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(people, key = { it.id }) { p ->

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surface
                        ),
                        elevation = CardDefaults.cardElevation(
                            defaultElevation = 4.dp
                        )
                    ) {
                        Row(
                            modifier = Modifier
                                .padding(16.dp)
                                .fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {

                            Column(Modifier.weight(1f)) {
                                Text(
                                    text = "${p.firstName} ${p.lastName}",
                                    style = MaterialTheme.typography.titleMedium
                                )
                                Text(
                                    text = "ID: ${p.id}",
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }

                            Button(
                                onClick = { vm.deleteById(p.id) },
                                shape = MaterialTheme.shapes.large,
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MaterialTheme.colorScheme.secondary
                                )
                            ) {
                                Text("Usuń")
                            }
                        }
                    }
                }
            }
        }
    }

    if (openDialog.value) {
        AlertDialog(
            onDismissRequest = { openDialog.value = false },
            title = { Text("Potwierdź") },
            text = { Text("Na pewno usunąć wszystkie rekordy?") },
            confirmButton = {
                TextButton(onClick = {
                    vm.deleteAll()
                    openDialog.value = false
                }) {
                    Text("Usuń")
                }
            },
            dismissButton = {
                TextButton(onClick = { openDialog.value = false }) {
                    Text("Anuluj")
                }
            }
        )
    }
}
