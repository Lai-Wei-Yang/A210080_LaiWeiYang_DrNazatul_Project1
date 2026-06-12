package com.example.a210080_laiweiyang_drnazatul_project1.data

data class DonationUiState(
    val donorName: String = "",

    val donorEmail: String = "",

    val donorPhone: String = "",

    val campaignTitle: String = "",

    val donationAmount: String = "",

    val paymentMethod: String = "",

    val isConfirmed: Boolean = false
)
