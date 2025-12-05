package com.example.userlistapp.viewmodel

import androidx.lifecycle.*
import com.example.userlistapp.model.User
import com.example.userlistapp.network.NetworkModule
import com.example.userlistapp.repo.UserRepository
import kotlinx.coroutines.launch

sealed class UiState {
    object Loading : UiState()
    data class Success(val users: List<User>) : UiState()
    data class Error(val message: String) : UiState()
}

class UserViewModel : ViewModel() {
    private val repo = UserRepository(NetworkModule.userApi)
    private val _uiState = MutableLiveData<UiState>(UiState.Loading)
    val uiState: LiveData<UiState> = _uiState

    fun loadUsers() {
        _uiState.value = UiState.Loading
        viewModelScope.launch {
            try {
                val resp = repo.fetchUsers()
                if (resp.isSuccessful) {
                    _uiState.value = UiState.Success(resp.body() ?: emptyList())
                } else {
                    _uiState.value = UiState.Error("Server error: ${resp.code()}")
                }
            } catch (e: Exception) {
                _uiState.value = UiState.Error(e.localizedMessage ?: "Unknown error")
            }
        }
    }
}
