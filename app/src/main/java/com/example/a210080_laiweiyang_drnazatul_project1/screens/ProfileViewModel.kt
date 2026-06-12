package com.example.a210080_laiweiyang_drnazatul_project1.screens

import androidx.lifecycle.ViewModel
import com.example.a210080_laiweiyang_drnazatul_project1.data.ProfileUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update


class ProfileViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(ProfileUiState())
    val uiState: StateFlow<ProfileUiState> = _uiState.asStateFlow()

    fun setDisplayName(name: String) {
        _uiState.update { it.copy(displayName = name) }
    }

    fun setEmail(email: String) {
        _uiState.update { it.copy(email = email) }
    }

    fun setPhone(phone: String) {
        _uiState.update { it.copy(phone = phone) }
    }

    fun recordDonation(amount: String) {
        val current = _uiState.value
        val numericAmount = amount.replace(Regex("[^0-9.]"), "").toDoubleOrNull() ?: 0.0
        val currentTotal = current.totalDonated.replace(Regex("[^0-9.]"), "").toDoubleOrNull() ?: 0.0
        val newTotal = currentTotal + numericAmount
        _uiState.update {
            it.copy(
                totalDonated = "RM %.2f".format(newTotal),
                donationCount = it.donationCount + 1
            )
        }
    }
}
