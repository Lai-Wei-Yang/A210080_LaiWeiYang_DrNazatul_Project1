package com.example.a210080_laiweiyang_drnazatul_project1.screens

import androidx.lifecycle.ViewModel
import com.example.a210080_laiweiyang_drnazatul_project1.data.DonationUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class DonationViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(DonationUiState())
    val uiState: StateFlow<DonationUiState> = _uiState.asStateFlow()

    fun selectCampaign(campaignTitle: String) {
        _uiState.update { it.copy(campaignTitle = campaignTitle) }
    }

    fun setDonorName(name: String) {
        _uiState.update { it.copy(donorName = name) }
    }

    fun setDonorEmail(email: String) {
        _uiState.update { it.copy(donorEmail = email) }
    }

    fun setDonorPhone(phone: String) {
        _uiState.update { it.copy(donorPhone = phone) }
    }

    fun prefillFromProfile(name: String, email: String, phone: String) {
        _uiState.update { current ->
            current.copy(
                donorName  = current.donorName.ifBlank { name },
                donorEmail = current.donorEmail.ifBlank { email },
                donorPhone = current.donorPhone.ifBlank {
                    if (phone == "Not set") "" else phone
                }
            )
        }
    }

    fun setDonationAmount(amount: String) {
        _uiState.update { it.copy(donationAmount = amount) }
    }

    fun setPaymentMethod(method: String) {
        _uiState.update { it.copy(paymentMethod = method) }
    }

    fun confirmDonation() {
        _uiState.update { it.copy(isConfirmed = true) }
    }

    fun resetDonation() {
        _uiState.value = DonationUiState()
    }
}
