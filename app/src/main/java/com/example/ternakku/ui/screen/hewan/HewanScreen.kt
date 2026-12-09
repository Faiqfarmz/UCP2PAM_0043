
package com.example.ternakku.ui.screen.hewan

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.ternakku.data.model.HewanRequest
import com.example.ternakku.viewmodel.HewanViewModel
import java.text.SimpleDateFormat
import java.util.Locale

@Composable
fun TambahHewanScreen(
    token: String,
    viewModel: HewanViewModel,
    onBack: () -> Unit
) {
    val state by viewModel.uiState.collectAsState()

    var nama by remember { mutableStateOf("") }
    var jenis by remember { mutableStateOf("") }
    var tanggalLahir by remember { mutableStateOf("") }
    var harga by remember { mutableStateOf("") }
    var status by remember { mutableStateOf("tersedia") }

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
            text = "Tambah Data Hewan",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(20.dp))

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
            label = { Text("Tanggal Lahir (DD-MM-YYYY)") },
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
                val tanggalFormat = try {
                    if (tanggalLahir.isBlank()) {
                        null
                    } else {
                        val inputFormat = SimpleDateFormat(
                            "dd-MM-yyyy",
                            Locale.getDefault()
                        ).apply {
                            isLenient = false
                        }

                        val outputFormat = SimpleDateFormat(
                            "yyyy-MM-dd",
                            Locale.US
                        )

                        val parsedDate = inputFormat.parse(tanggalLahir.trim())
                        parsedDate?.let { outputFormat.format(it) }
                    }
                } catch (e: Exception) {
                    null
                }

                viewModel.createHewan(
                    token,
                    HewanRequest(
                        nama = nama.trim(),
                        jenis = jenis.trim(),
                        tanggalLahir = tanggalFormat,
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
            if (state.isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.size(20.dp),
                    color = MaterialTheme.colorScheme.onPrimary
                )
            } else {
                Text("Simpan")
            }
        }

        TextButton(onClick = onBack) {
            Text("Kembali")
        }

        if (state.message.isNotBlank()) {
            Text(state.message)
        }
    }
}
