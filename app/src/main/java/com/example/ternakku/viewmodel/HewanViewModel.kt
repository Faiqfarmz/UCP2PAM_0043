
package com.example.ternakku.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ternakku.data.model.HewanRequest
import com.example.ternakku.data.repository.TernakRepository
import com.google.gson.Gson
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class HewanUiState(
    val isLoading: Boolean = false,
    val hewanList: List<com.example.ternakku.data.model.Hewan> = emptyList(),
    val message: String = "",
    val isSuccess: Boolean = false
)

class HewanViewModel(
    private val repository: TernakRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(HewanUiState())
    val uiState: StateFlow<HewanUiState> = _uiState.asStateFlow()

    fun getAllHewan(token: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)

            try {
                val response = repository.getAllHewan(token)

                if (response.isSuccessful) {
                    val result = response.body()

                    _uiState.value = HewanUiState(
                        hewanList = result?.data ?: emptyList(),
                        message = result?.message ?: "Data berhasil diambil",
                        isSuccess = true
                    )
                } else {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        message = response.errorBody()?.string()
                            ?: "Gagal mengambil data"
                    )
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    message = e.message ?: "Terjadi kesalahan"
                )
            }
        }
    }

    fun createHewan(token: String, hewan: HewanRequest) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)

            try {
                // Menampilkan JSON request di Logcat
                Log.d(
                    "TERNakKU_REQUEST",
                    Gson().toJson(hewan)
                )

                val response = repository.createHewan(token, hewan)

                if (response.isSuccessful) {
                    getAllHewan(token)

                    _uiState.value = _uiState.value.copy(
                        message = response.body()?.message
                            ?: "Data berhasil ditambahkan",
                        isSuccess = true
                    )
                } else {
                    val errorMessage = response.errorBody()?.string()
                        ?: "Gagal menambahkan data"

                    Log.e("TERNakKU_ERROR", errorMessage)

                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        message = errorMessage,
                        isSuccess = false
                    )
                }
            } catch (e: Exception) {
                Log.e("TERNakKU_ERROR", "Create hewan gagal", e)

                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    message = e.message ?: "Terjadi kesalahan",
                    isSuccess = false
                )
            }
        }
    }

    fun updateHewan(token: String, id: Int, hewan: HewanRequest) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)

            try {
                val response = repository.updateHewan(token, id, hewan)

                if (response.isSuccessful) {
                    getAllHewan(token)

                    _uiState.value = _uiState.value.copy(
                        message = response.body()?.message
                            ?: "Data berhasil diperbarui",
                        isSuccess = true
                    )
                } else {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        message = response.errorBody()?.string()
                            ?: "Gagal memperbarui data",
                        isSuccess = false
                    )
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    message = e.message ?: "Terjadi kesalahan",
                    isSuccess = false
                )
            }
        }
    }

    fun deleteHewan(token: String, id: Int) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)

            try {
                val response = repository.deleteHewan(token, id)

                if (response.isSuccessful) {
                    getAllHewan(token)

                    _uiState.value = _uiState.value.copy(
                        message = response.body()?.message
                            ?: "Data berhasil dihapus",
                        isSuccess = true
                    )
                } else {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        message = response.errorBody()?.string()
                            ?: "Gagal menghapus data",
                        isSuccess = false
                    )
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    message = e.message ?: "Terjadi kesalahan",
                    isSuccess = false
                )
            }
        }
    }

    fun resetState() {
        _uiState.value = _uiState.value.copy(
            message = "",
            isSuccess = false
        )
    }
}
