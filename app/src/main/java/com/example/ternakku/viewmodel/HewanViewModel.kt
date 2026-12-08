package com.example.ternakku.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ternakku.data.model.Hewan
import com.example.ternakku.data.model.HewanRequest
import com.example.ternakku.data.repository.TernakRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class HewanUiState(
    val isLoading: Boolean = false,
    val hewanList: List<Hewan> = emptyList(),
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
            _uiState.value = _uiState.value.copy(
                isLoading = true,
                message = ""
            )

            try {
                val response = repository.getAllHewan(token)

                if (response.isSuccessful) {
                    val result = response.body()

                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        hewanList = result?.data ?: emptyList(),
                        message = result?.message ?: "Data berhasil diambil",
                        isSuccess = result?.success == true
                    )
                } else {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        message = "Gagal mengambil data hewan"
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
            _uiState.value = _uiState.value.copy(
                isLoading = true,
                message = ""
            )

            try {
                val response = repository.createHewan(token, hewan)

                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    message = response.body()?.message
                        ?: if (response.isSuccessful) "Data berhasil ditambahkan"
                        else "Gagal menambahkan data",
                    isSuccess = response.isSuccessful
                )

                if (response.isSuccessful) {
                    getAllHewan(token)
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

    fun updateHewan(token: String, id: Int, hewan: HewanRequest) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isLoading = true,
                message = ""
            )

            try {
                val response = repository.updateHewan(token, id, hewan)

                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    message = response.body()?.message
                        ?: if (response.isSuccessful) "Data berhasil diubah"
                        else "Gagal mengubah data",
                    isSuccess = response.isSuccessful
                )

                if (response.isSuccessful) {
                    getAllHewan(token)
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
            _uiState.value = _uiState.value.copy(
                isLoading = true,
                message = ""
            )

            try {
                val response = repository.deleteHewan(token, id)

                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    message = response.body()?.message
                        ?: if (response.isSuccessful) "Data berhasil dihapus"
                        else "Gagal menghapus data",
                    isSuccess = response.isSuccessful
                )

                if (response.isSuccessful) {
                    getAllHewan(token)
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
        _uiState.value = HewanUiState()
    }
}
