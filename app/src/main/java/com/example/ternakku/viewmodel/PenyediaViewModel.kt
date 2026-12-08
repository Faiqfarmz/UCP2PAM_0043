package com.example.ternakku.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.ternakku.data.remote.RetrofitClient
import com.example.ternakku.data.repository.TernakRepository

class PenyediaViewModel(
    private val repository: TernakRepository
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {
        return when {
            modelClass.isAssignableFrom(AuthViewModel::class.java) -> {
                AuthViewModel(repository) as T
            }

            modelClass.isAssignableFrom(HewanViewModel::class.java) -> {
                HewanViewModel(repository) as T
            }

            else -> throw IllegalArgumentException(
                "Unknown ViewModel class: ${modelClass.name}"
            )
        }
    }

    companion object {
        fun create(): PenyediaViewModel {
            val repository = TernakRepository(
                RetrofitClient.instance
            )

            return PenyediaViewModel(repository)
        }
    }
}
