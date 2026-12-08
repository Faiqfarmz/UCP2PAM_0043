
package com.example.ternakku.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ternakku.data.repository.TernakRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class AuthUiState(
    val isLoading: Boolean = false,
    val message: String = "",
    val token: String = "",
    val isSuccess: Boolean = false
)

class AuthViewModel(
    private val repository: TernakRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(AuthUiState())
    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()

    fun register(username: String, email: String, password: String) {
        viewModelScope.launch {
            _uiState.value = AuthUiState(isLoading = true)

            try {
                val response = repository.register(username, email, password)

                if (response.isSuccessful) {
                    _uiState.value = AuthUiState(
                        message = response.body()?.message ?: "Registrasi berhasil",
                        isSuccess = true
                    )
                } else {
                    _uiState.value = AuthUiState(
                        message = response.errorBody()?.string()
                            ?: "Registrasi gagal"
                    )
                }
            } catch (e: Exception) {
                _uiState.value = AuthUiState(
                    message = e.message ?: "Terjadi kesalahan"
                )
            }
        }
    }

    fun login(email: String, password: String) {
        viewModelScope.launch {
            _uiState.value = AuthUiState(isLoading = true)

            try {
                val response = repository.login(email, password)

                if (response.isSuccessful) {
                    val result = response.body()

                    if (result != null) {
                        _uiState.value = AuthUiState(
                            message = result.message,
                            token = result.token,
                            isSuccess = true
                        )
                    } else {
                        _uiState.value = AuthUiState(
                            message = "Respons login kosong"
                        )
                    }
                } else {
                    _uiState.value = AuthUiState(
                        message = response.errorBody()?.string()
                            ?: "Login gagal"
                    )
                }
            } catch (e: Exception) {
                _uiState.value = AuthUiState(
                    message = e.message ?: "Terjadi kesalahan"
                )
            }
        }
    }

    fun resetState() {
        _uiState.value = AuthUiState()
    }
}
