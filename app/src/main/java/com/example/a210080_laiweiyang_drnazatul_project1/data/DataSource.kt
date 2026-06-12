package com.example.a210080_laiweiyang_drnazatul_project1.data

data class CampaignItem(
    val title: String,
    val amount: String,
    val progress: Float,
    val imageRes: Int,
    val description: String = "",
    val targetAmount: String = ""
)

object DataSource {
    val paymentMethods = listOf(
        "Credit / Debit Card",
        "Online Banking (FPX)",
        "eWallet (Touch 'n Go)",
        "eWallet (GrabPay)"
    )

    val suggestedAmounts = listOf("RM 5", "RM 10", "RM 20", "RM 50", "RM 100")
}
