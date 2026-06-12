package com.example.a210080_laiweiyang_drnazatul_project1.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.a210080_laiweiyang_drnazatul_project1.R
import com.example.a210080_laiweiyang_drnazatul_project1.data.CampaignItem

@Composable
fun CampaignDetailScreen(
    campaignTitle: String,
    onDonateClick: () -> Unit,
    onCancelClick: () -> Unit
) {
    // Find matching campaign data from the same list used in HomeScreen
    val campaigns = listOf(
        CampaignItem(
            title = "Emergency Medical Fund",
            amount = "RM 4,500",
            progress = 0.45f,
            imageRes = R.drawable.med_fund,
            description = "Help cover urgent medical bills for underprivileged families who cannot afford hospital treatments. Every ringgit counts toward ensuring no one is turned away from care due to financial hardship.",
            targetAmount = "RM 10,000"
        ),
        CampaignItem(
            title = "School Books for Sarawak",
            amount = "RM 1,200",
            progress = 0.22f,
            imageRes = R.drawable.books_sarawak,
            description = "Provide textbooks and stationery to students in rural Sarawak who have limited access to educational resources. A good education starts with the right tools.",
            targetAmount = "RM 5,500"
        ),
        CampaignItem(
            title = "Flood Relief — Kelantan",
            amount = "RM 8,900",
            progress = 0.78f,
            imageRes = R.drawable.flood_kelantan,
            description = "Support flood victims in Kelantan with food packs, clean water, and temporary shelter assistance. Your help brings relief to families who have lost everything.",
            targetAmount = "RM 11,400"
        )
    )

    val campaign = campaigns.find { it.title == campaignTitle }
        ?: CampaignItem(
            title = campaignTitle,
            amount = "RM 0",
            progress = 0f,
            imageRes = R.drawable.pic1,
            description = "Support this important cause.",
            targetAmount = "RM 10,000"
        )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        // Big Image
        Image(
            painter = painterResource(id = campaign.imageRes),
            contentDescription = campaign.title,
            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp),
            contentScale = ContentScale.Crop
        )

        Column(modifier = Modifier.padding(16.dp)) {
            // Campaign Title
            Text(
                text = campaign.title,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(12.dp))

            // Progress Section
            ElevatedCard(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.elevatedCardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            Text(
                                text = "Raised",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                            Text(
                                text = campaign.amount,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        }
                        Column(horizontalAlignment = Alignment.End) {
                            Text(
                                text = "Goal",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                            Text(
                                text = campaign.targetAmount,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        }
                    }
                    Spacer(Modifier.height(10.dp))
                    LinearProgressIndicator(
                        progress = { campaign.progress },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(10.dp)
                            .clip(CircleShape),
                        color = MaterialTheme.colorScheme.primary,
                        trackColor = MaterialTheme.colorScheme.surface
                    )
                    Spacer(Modifier.height(6.dp))
                    Text(
                        text = "${(campaign.progress * 100).toInt()}% of goal reached",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
            }

            Spacer(Modifier.height(16.dp))

            // About Section
            Text(
                text = "About This Campaign",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = campaign.description,
                style = MaterialTheme.typography.bodyMedium,
                textAlign = TextAlign.Justify
            )

            Spacer(Modifier.height(24.dp))

            HorizontalDivider()

            Spacer(Modifier.height(16.dp))

            // Action Buttons
            Button(
                onClick = onDonateClick,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Donate Now", style = MaterialTheme.typography.labelLarge)
            }
            Spacer(Modifier.height(8.dp))
            OutlinedButton(
                onClick = onCancelClick,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Back")
            }
        }
    }
}
