package com.example.a210080_laiweiyang_drnazatul_project1.screens

import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.a210080_laiweiyang_drnazatul_project1.R
import com.example.a210080_laiweiyang_drnazatul_project1.data.CampaignItem
import com.example.a210080_laiweiyang_drnazatul_project1.data.ProfileUiState

@Composable
fun HomeScreen(
    profileUiState: ProfileUiState,
    onProfileEditSave: (String) -> Unit,
    onCampaignClick: (CampaignItem) -> Unit
) {
    var nameInput by remember { mutableStateOf("") }
    var isEditing by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Profile Card
        ElevatedCard(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .animateContentSize(
                    animationSpec = spring(
                        dampingRatio = Spring.DampingRatioLowBouncy,
                        stiffness = Spring.StiffnessLow
                    )
                ),
            shape = MaterialTheme.shapes.medium,
            colors = CardDefaults.elevatedCardColors(
                containerColor = MaterialTheme.colorScheme.surface
            ),
            elevation = CardDefaults.elevatedCardElevation(defaultElevation = 2.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Surface(
                        modifier = Modifier.size(48.dp),
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.primaryContainer
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text("👤", fontSize = 24.sp)
                        }
                    }
                    Spacer(Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Hello, ${profileUiState.displayName} 👋",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Let's make a difference today",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                    IconButton(
                        onClick = { isEditing = !isEditing },
                        colors = IconButtonDefaults.iconButtonColors(
                            containerColor = if (isEditing) MaterialTheme.colorScheme.errorContainer
                            else MaterialTheme.colorScheme.primaryContainer
                        )
                    ) {
                        Icon(
                            imageVector = if (isEditing) Icons.Default.Close else Icons.Default.Edit,
                            contentDescription = null
                        )
                    }
                }
                if (isEditing) {
                    Spacer(Modifier.height(12.dp))
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedTextField(
                            value = nameInput,
                            onValueChange = { nameInput = it },
                            label = { Text("Your Name") },
                            modifier = Modifier.weight(1f),
                            singleLine = true
                        )
                        Button(onClick = {
                            if (nameInput.isNotBlank()) {
                                onProfileEditSave(nameInput)
                                nameInput = ""
                                isEditing = false
                            }
                        }) { Text("Save") }
                    }
                }
            }
        }

        // Category Chips
        Text(
            text = "What to do?",
            modifier = Modifier.padding(start = 16.dp),
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )
        Row(
            modifier = Modifier
                .horizontalScroll(rememberScrollState())
                .padding(vertical = 8.dp, horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            listOf("❤️ Donation", "👜 Fundraise", "🐱 KitaNeko", "🌙 Fidyah", "🐮 Qurban").forEach { label ->
                SuggestionChip(onClick = { }, label = { Text(label) })
            }
        }

        Spacer(Modifier.height(8.dp))

        // Banner
        ElevatedCard(
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp)
                .padding(horizontal = 16.dp),
            shape = MaterialTheme.shapes.large,
            elevation = CardDefaults.elevatedCardElevation(defaultElevation = 4.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.pic1),
                contentDescription = "Banner",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
        }

        Spacer(Modifier.height(16.dp))

        // Campaign List
        Text(
            text = "Suggested for You",
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )

        val campaigns = listOf(
            CampaignItem(
                title = "Emergency Medical Fund",
                amount = "RM 4,500",
                progress = 0.45f,
                imageRes = R.drawable.med_fund,
                description = "Help cover urgent medical bills for underprivileged families who cannot afford hospital treatments.",
                targetAmount = "RM 10,000"
            ),
            CampaignItem(
                title = "School Books for Sarawak",
                amount = "RM 1,200",
                progress = 0.22f,
                imageRes = R.drawable.books_sarawak,
                description = "Provide textbooks and stationery to students in rural Sarawak who have limited access to educational resources.",
                targetAmount = "RM 5,500"
            ),
            CampaignItem(
                title = "Flood Relief — Kelantan",
                amount = "RM 8,900",
                progress = 0.78f,
                imageRes = R.drawable.flood_kelantan,
                description = "Support flood victims in Kelantan with food packs, clean water, and temporary shelter assistance.",
                targetAmount = "RM 11,400"
            )
        )

        campaigns.forEach { item ->
            OutlinedCard(
                onClick = { onCampaignClick(item) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 4.dp),
                shape = MaterialTheme.shapes.medium
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        painter = painterResource(id = item.imageRes),
                        contentDescription = null,
                        modifier = Modifier
                            .size(72.dp)
                            .clip(MaterialTheme.shapes.small),
                        contentScale = ContentScale.Crop
                    )
                    Spacer(Modifier.width(16.dp))
                    Column {
                        Text(
                            text = item.title,
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(Modifier.height(4.dp))
                        LinearProgressIndicator(
                            progress = { item.progress },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(8.dp)
                                .clip(CircleShape),
                            color = MaterialTheme.colorScheme.primary,
                            trackColor = MaterialTheme.colorScheme.primaryContainer
                        )
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = "${item.amount} raised · ${(item.progress * 100).toInt()}%",
                            style = MaterialTheme.typography.labelSmall
                        )
                    }
                }
            }
        }
        Spacer(Modifier.height(16.dp))
    }
}
