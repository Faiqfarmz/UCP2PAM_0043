
package com.example.ternakku.ui.screen.hewan

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.ternakku.viewmodel.HewanViewModel
import androidx.compose.material3.ExperimentalMaterial3Api

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    token: String,
    viewModel: HewanViewModel,
    onTambahClick: () -> Unit,
    onEditClick: (Int) -> Unit,
    onLogout: () -> Unit
) {
    val state by viewModel.uiState.collectAsState()
    var searchQuery by remember { mutableStateOf("") }

    LaunchedEffect(token) {
        viewModel.getAllHewan(token)
    }

    val filteredHewan = state.hewanList.filter {
        it.nama.contains(searchQuery, ignoreCase = true) ||
                it.jenis.contains(searchQuery, ignoreCase = true)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("TernakKU") },
                actions = {
                    TextButton(onClick = onLogout) {
                        Text("Logout")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onTambahClick) {
                Text("+")
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            Text(
                text = "Daftar Hewan Ternak",
                style = MaterialTheme.typography.headlineSmall
            )

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                label = { Text("Cari nama atau jenis hewan") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(12.dp))

            if (state.isLoading) {
                LinearProgressIndicator(
                    modifier = Modifier.fillMaxWidth()
                )
            }

            if (state.message.isNotBlank()) {
                Text(
                    text = state.message,
                    style = MaterialTheme.typography.bodySmall
                )
            }

            if (filteredHewan.isEmpty() && !state.isLoading) {
                Text(
                    text = "Belum ada data hewan.",
                    modifier = Modifier.padding(top = 16.dp)
                )
            } else {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(filteredHewan) { hewan ->
                        Card(
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp)
                            ) {
                                Text(
                                    text = hewan.nama,
                                    style = MaterialTheme.typography.titleMedium
                                )

                                Text("Jenis: ${hewan.jenis}")
                                Text("Tanggal lahir: ${hewan.tanggalLahir ?: "-"}")
                                Text("Harga: Rp ${hewan.harga}")
                                Text("Status: ${hewan.status}")

                                Spacer(modifier = Modifier.height(8.dp))

                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    OutlinedButton(
                                        onClick = {
                                            onEditClick(hewan.id)
                                        }
                                    ) {
                                        Text("Edit")
                                    }

                                    OutlinedButton(
                                        onClick = {
                                            viewModel.deleteHewan(
                                                token,
                                                hewan.id
                                            )
                                        }
                                    ) {
                                        Text("Hapus")
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
