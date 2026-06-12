package com.example.a210080_laiweiyang_drnazatul_project1.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.expandVertically
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.a210080_laiweiyang_drnazatul_project1.data.ProfileUiState



// Main screen
@Composable
fun ProfileScreen(
    uiState: ProfileUiState,
    onNameSave: (String) -> Unit,
    onEmailSave: (String) -> Unit,
    onPhoneSave: (String) -> Unit
) {
    // Local editable state
    var editingField by remember { mutableStateOf<String?>(null) }
    var nameInput    by remember { mutableStateOf("") }
    var emailInput   by remember { mutableStateOf("") }
    var phoneInput   by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .background(MaterialTheme.colorScheme.background)
    ) {

        // 1. Avatar + name card
        ProfileAvatarCard(
            displayName = uiState.displayName
        )

        // 2. Impact Stats Row
        ImpactStatsRow(
            totalDonated  = uiState.totalDonated,
            donationCount = uiState.donationCount
        )

        Spacer(Modifier.height(24.dp))

        // 3. Account Information
        SectionHeader(title = "Account Information", icon = Icons.Default.Person)

        Column(
            modifier = Modifier.padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            ProfileInfoRow(
                label         = "Full Name",
                value         = uiState.displayName,
                icon          = Icons.Default.AccountCircle,
                isEditing     = editingField == "name",
                inputValue    = nameInput,
                keyboardType  = KeyboardType.Text,
                onInputChange = { nameInput = it },
                onEditClick   = {
                    nameInput    = uiState.displayName
                    editingField = "name"
                },
                onSaveClick   = {
                    if (nameInput.isNotBlank()) {
                        onNameSave(nameInput)
                        editingField = null
                    }
                },
                onCancelClick = { editingField = null }
            )

            ProfileInfoRow(
                label         = "Email Address",
                value         = uiState.email,
                icon          = Icons.Default.Email,
                isEditing     = editingField == "email",
                inputValue    = emailInput,
                keyboardType  = KeyboardType.Email,
                onInputChange = { emailInput = it },
                onEditClick   = {
                    emailInput   = uiState.email
                    editingField = "email"
                },
                onSaveClick   = {
                    if (emailInput.isNotBlank()) {
                        onEmailSave(emailInput)
                        editingField = null
                    }
                },
                onCancelClick = { editingField = null }
            )

            ProfileInfoRow(
                label         = "Phone Number",
                value         = uiState.phone,
                icon          = Icons.Default.Phone,
                isEditing     = editingField == "phone",
                inputValue    = phoneInput,
                keyboardType  = KeyboardType.Phone,
                onInputChange = { phoneInput = it },
                onEditClick   = {
                    phoneInput   = if (uiState.phone == "Not set") "" else uiState.phone
                    editingField = "phone"
                },
                onSaveClick   = {
                    onPhoneSave(phoneInput.ifBlank { "Not set" })
                    editingField = null
                },
                onCancelClick = { editingField = null }
            )
        }

        Spacer(Modifier.height(24.dp))

        // 4. Sign Out Button
        OutlinedButton(
            onClick  = { /* TODO: sign out */ },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            colors   = ButtonDefaults.outlinedButtonColors(
                contentColor = MaterialTheme.colorScheme.error
            )
        ) {
            Icon(
                imageVector        = Icons.AutoMirrored.Filled.ExitToApp,
                contentDescription = null,
                modifier           = Modifier.size(18.dp)
            )
            Spacer(Modifier.width(8.dp))
            Text("Sign Out")
        }

        Spacer(Modifier.height(32.dp))
    }
}

@Composable
private fun ProfileAvatarCard(
    displayName: String,
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Surface(
            modifier        = Modifier.size(88.dp),
            shape           = CircleShape,
            color           = MaterialTheme.colorScheme.primaryContainer,
            shadowElevation = 4.dp
        ) {
            Box(contentAlignment = Alignment.Center) {
                Text("👤", fontSize = 42.sp)
            }
        }

        Spacer(Modifier.height(4.dp))

        Text(
            text       = displayName,
            style      = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
private fun ImpactStatsRow(
    totalDonated: String,
    donationCount: Int
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        ElevatedCard(
            modifier = Modifier.weight(1f),
            colors   = CardDefaults.elevatedCardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer
            )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(14.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("💰", fontSize = 22.sp)
                Spacer(Modifier.height(4.dp))
                Text(
                    text       = totalDonated,
                    style      = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color      = MaterialTheme.colorScheme.onPrimaryContainer
                )
                Text(
                    text  = "Total Donated",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
        }

        ElevatedCard(
            modifier = Modifier.weight(1f),
            colors   = CardDefaults.elevatedCardColors(
                containerColor = MaterialTheme.colorScheme.secondaryContainer
            )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(14.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("🤝", fontSize = 22.sp)
                Spacer(Modifier.height(4.dp))
                Text(
                    text       = "$donationCount",
                    style      = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color      = MaterialTheme.colorScheme.onSecondaryContainer
                )
                Text(
                    text      = "Donations Made",
                    style     = MaterialTheme.typography.labelSmall,
                    color     = MaterialTheme.colorScheme.onSecondaryContainer,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Composable
private fun SectionHeader(title: String, icon: ImageVector) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Icon(
            imageVector        = icon,
            contentDescription = null,
            tint               = MaterialTheme.colorScheme.primary,
            modifier           = Modifier.size(18.dp)
        )
        Text(
            text       = title,
            style      = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold,
            color      = MaterialTheme.colorScheme.primary
        )
        HorizontalDivider(modifier = Modifier.weight(1f))
    }
}

@Composable
private fun ProfileInfoRow(
    label: String,
    value: String,
    icon: ImageVector,
    isEditing: Boolean,
    inputValue: String,
    keyboardType: KeyboardType = KeyboardType.Text,
    onInputChange: (String) -> Unit,
    onEditClick: () -> Unit,
    onSaveClick: () -> Unit,
    onCancelClick: () -> Unit
) {
    OutlinedCard(
        modifier = Modifier
            .fillMaxWidth()
            .animateContentSize(
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioLowBouncy,
                    stiffness    = Spring.StiffnessLow
                )
            )
    ) {
        Column(modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)) {

            // Static view row
            Row(
                modifier          = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector        = icon,
                    contentDescription = null,
                    tint               = MaterialTheme.colorScheme.primary,
                    modifier           = Modifier.size(20.dp)
                )
                Spacer(Modifier.width(10.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text  = label,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text       = value,
                        style      = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Medium
                    )
                }
                if (!isEditing) {
                    IconButton(
                        onClick  = onEditClick,
                        colors   = IconButtonDefaults.iconButtonColors(
                            containerColor = MaterialTheme.colorScheme.primaryContainer
                        ),
                        modifier = Modifier.size(36.dp)
                    ) {
                        Icon(
                            imageVector        = Icons.Default.Edit,
                            contentDescription = "Edit $label",
                            tint               = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier           = Modifier.size(16.dp)
                        )
                    }
                }
            }

            // Animated edit form
            AnimatedVisibility(
                visible = isEditing,
                enter   = expandVertically(),
                exit    = shrinkVertically()
            ) {
                Column {
                    Spacer(Modifier.height(12.dp))
                    OutlinedTextField(
                        value           = inputValue,
                        onValueChange   = onInputChange,
                        label           = { Text("New $label") },
                        modifier        = Modifier.fillMaxWidth(),
                        singleLine      = true,
                        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
                        leadingIcon     = {
                            Icon(
                                imageVector        = icon,
                                contentDescription = null,
                                modifier           = Modifier.size(18.dp)
                            )
                        },
                        isError = inputValue.isBlank()
                    )
                    if (inputValue.isBlank()) {
                        Text(
                            text     = "This field cannot be empty",
                            style    = MaterialTheme.typography.labelSmall,
                            color    = MaterialTheme.colorScheme.error,
                            modifier = Modifier.padding(start = 4.dp, top = 2.dp)
                        )
                    }
                    Spacer(Modifier.height(10.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button(
                            onClick  = onSaveClick,
                            enabled  = inputValue.isNotBlank(),
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(
                                Icons.Default.Check,
                                contentDescription = null,
                                modifier           = Modifier.size(16.dp)
                            )
                            Spacer(Modifier.width(4.dp))
                            Text("Save")
                        }
                        OutlinedButton(
                            onClick  = onCancelClick,
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("Cancel")
                        }
                    }
                }
            }
        }
    }
}