package com.example.a210080_laiweiyang_drnazatul_project1.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.a210080_laiweiyang_drnazatul_project1.data.DataSource
import com.example.a210080_laiweiyang_drnazatul_project1.data.DonationUiState

@Composable
fun DonateFormScreen(
    uiState: DonationUiState,
    onDonorNameChange: (String) -> Unit,
    onDonorEmailChange: (String) -> Unit,
    onDonorPhoneChange: (String) -> Unit,
    onAmountChange: (String) -> Unit,
    onPaymentMethodChange: (String) -> Unit,
    onNextClick: () -> Unit,
    onCancelClick: () -> Unit
) {
    val isFormValid = uiState.donorName.isNotBlank()
            && uiState.donorEmail.isNotBlank()
            && uiState.donationAmount.isNotBlank()
            && uiState.paymentMethod.isNotBlank()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        // Campaign Info Banner
        ElevatedCard(
            modifier = Modifier.fillMaxWidth(),
            colors   = CardDefaults.elevatedCardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer
            )
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Text(
                    text  = "Donating to:",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
                Text(
                    text       = uiState.campaignTitle,
                    style      = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color      = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
        }

        // Section header
        Row(
            verticalAlignment     = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text       = "Your Information",
                style      = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            Surface(
                shape = MaterialTheme.shapes.small,
                color = MaterialTheme.colorScheme.secondaryContainer
            ) {
                Row(
                    modifier              = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                    verticalAlignment     = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(3.dp)
                ) {
                    Icon(
                        imageVector        = Icons.Default.Info,
                        contentDescription = null,
                        modifier           = Modifier.size(11.dp),
                        tint               = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                    Text(
                        text     = "Pre-filled from profile",
                        style    = MaterialTheme.typography.labelSmall,
                        color    = MaterialTheme.colorScheme.onSecondaryContainer,
                        fontSize = 10.sp
                    )
                }
            }
        }

        // Name
        OutlinedTextField(
            value         = uiState.donorName,
            onValueChange = onDonorNameChange,
            label         = { Text("Full Name") },
            placeholder   = { Text("e.g. Ahmad bin Ali") },
            modifier      = Modifier.fillMaxWidth(),
            singleLine    = true,
            leadingIcon   = {
                Icon(Icons.Default.AccountCircle, contentDescription = null)
            }
        )

        // Email
        OutlinedTextField(
            value           = uiState.donorEmail,
            onValueChange   = onDonorEmailChange,
            label           = { Text("Email Address") },
            placeholder     = { Text("e.g. ahmad@email.com") },
            modifier        = Modifier.fillMaxWidth(),
            singleLine      = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            leadingIcon     = {
                Icon(Icons.Default.Email, contentDescription = null)
            }
        )

        // Phone
        OutlinedTextField(
            value           = uiState.donorPhone,
            onValueChange   = onDonorPhoneChange,
            label           = { Text("Phone Number") },
            placeholder     = { Text("e.g. 012-3456789") },
            modifier        = Modifier.fillMaxWidth(),
            singleLine      = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
            leadingIcon     = {
                Icon(Icons.Default.Phone, contentDescription = null)
            }
        )

        HorizontalDivider()

        // Donation Amount
        Text(
            text       = "Donation Amount",
            style      = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )

        Text(
            text  = "Quick Select",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier              = Modifier.fillMaxWidth()
        ) {
            DataSource.suggestedAmounts.forEach { amt ->
                val numericAmt = amt.removePrefix("RM ")
                FilterChip(
                    selected = uiState.donationAmount == numericAmt,
                    onClick  = { onAmountChange(numericAmt) },
                    label    = { Text(amt, style = MaterialTheme.typography.labelSmall) },
                    modifier = Modifier.weight(1f)
                )
            }
        }

        OutlinedTextField(
            value           = uiState.donationAmount,
            onValueChange   = onAmountChange,
            label           = { Text("Custom Amount (RM)") },
            placeholder     = { Text("e.g. 25") },
            modifier        = Modifier.fillMaxWidth(),
            singleLine      = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            prefix          = { Text("RM ") }
        )

        HorizontalDivider()

        // Payment Method
        Text(
            text       = "Payment Method",
            style      = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )

        DataSource.paymentMethods.forEach { method ->
            Row(
                modifier          = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = uiState.paymentMethod == method,
                    onClick  = { onPaymentMethodChange(method) }
                )
                Text(
                    text     = method,
                    style    = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(start = 4.dp)
                )
            }
        }

        Spacer(Modifier.height(8.dp))

        // Action Buttons
        Button(
            onClick  = onNextClick,
            enabled  = isFormValid,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Review Donation")
        }
        OutlinedButton(
            onClick  = onCancelClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Cancel")
        }

        Spacer(Modifier.height(8.dp))
    }
}
