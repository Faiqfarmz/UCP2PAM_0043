
package com.example.ternakku.ui.screen.hewan

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.ternakku.data.model.HewanRequest
import com.example.ternakku.viewmodel.HewanViewModel

@Composable
fun EditHewanScreen(
    token: String,
    hewanId: Int,
    viewModel: HewanViewModel,
    onBack: () -> Unit
) {
    val state by viewModel.uiState.collectAsState()

    val hewan = state.hewanList.find { it.id == hewanId }

    var nama by remember(hewan?.id) {
        mutableStateOf(hewan?.nama ?: "")
    }
    var jenis by remember(hewan?.id) {
        mutableStateOf(hewan?.jenis ?: "")
    }
    var tanggalLahir by remember(hewan?.id) {
        mutableStateOf(hewan?.tanggalLahir ?: "")
    }
    var harga by remember(hewan?.id) {
        mutableStateOf(hewan?.harga?.toString() ?: "")
    }
    var status by remember(hewan?.id) {
        mutableStateOf(hewan?.status ?: "tersedia")
    }

    LaunchedEffect(token) {
        if (state.hewanList.isEmpty()) {
            viewModel.getAllHewan(token)
        }
    }

    LaunchedEffect(state.isSuccess) {
        if (state.isSuccess) {
            viewModel.resetState()
            onBack()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        Text(
            text = "Edit Data Hewan",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(20.dp))

        if (state.isLoading && hewan == null) {
            CircularProgressIndicator()
        } else if (hewan == null) {
            Text("Data hewan tidak ditemukan.")

            TextButton(onClick = onBack) {
                Text("Kembali")
            }
        } else {
            OutlinedTextField(
                value = nama,
                onValueChange = { nama = it },
                label = { Text("Nama Hewan") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(10.dp))

            OutlinedTextField(
                value = jenis,
                onValueChange = { jenis = it },
                label = { Text("Jenis Hewan") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(10.dp))

            OutlinedTextField(
                value = tanggalLahir,
                onValueChange = { tanggalLahir = it },
                label = { Text("Tanggal Lahir (YYYY-MM-DD)") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(10.dp))

            OutlinedTextField(
                value = harga,
                onValueChange = { harga = it },
                label = { Text("Harga") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(10.dp))

            OutlinedTextField(
                value = status,
                onValueChange = { status = it },
                label = { Text("Status") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = {
                    viewModel.updateHewan(
                        token,
                        hewanId,
                        HewanRequest(
                            nama = nama.trim(),
                            jenis = jenis.trim(),
                            tanggalLahir = tanggalLahir.trim().ifBlank { null },
                            harga = harga.toIntOrNull() ?: 0,
                            status = status.trim()
                        )
                    )
                },
                enabled = !state.isLoading &&
                        nama.isNotBlank() &&
                        jenis.isNotBlank() &&
                        harga.toIntOrNull() != null &&
                        status.isNotBlank(),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Simpan Perubahan")
            }

            TextButton(onClick = onBack) {
                Text("Kembali")
            }
        }

        if (state.message.isNotBlank()) {
            Text(state.message)
        }
    }
}
