package com.example.a210080_laiweiyang_drnazatul_project1

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.*
import com.example.a210080_laiweiyang_drnazatul_project1.screens.*


enum class FundRakyatScreen {
    Home,
    CampaignDetail,
    DonateForm,
    DonationSummary,
    Activity,
    Profile
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FundRakyatAppBar(
    currentScreen: FundRakyatScreen,
    canNavigateBack: Boolean,
    navigateUp: () -> Unit,
    modifier: Modifier = Modifier
) {
    val title = when (currentScreen) {
        FundRakyatScreen.Home -> "FundRakyat"
        FundRakyatScreen.CampaignDetail -> "Campaign Details"
        FundRakyatScreen.DonateForm -> "Make a Donation"
        FundRakyatScreen.DonationSummary -> "Donation Summary"
        FundRakyatScreen.Activity -> "My Activity"
        FundRakyatScreen.Profile -> "My Profile"
    }

    TopAppBar(
        title = { Text(title, style = MaterialTheme.typography.titleLarge) },
        navigationIcon = {
            if (canNavigateBack) {
                IconButton(onClick = navigateUp) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back"
                    )
                }
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primary,
            titleContentColor = MaterialTheme.colorScheme.onPrimary,
            navigationIconContentColor = MaterialTheme.colorScheme.onPrimary,
            actionIconContentColor = MaterialTheme.colorScheme.onPrimary
        ),
        modifier = modifier
    )
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FundRakyatApp(
    donationViewModel: DonationViewModel = viewModel(),
    profileViewModel: ProfileViewModel = viewModel()
) {
    val navController: NavHostController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()

    val currentScreen = FundRakyatScreen.valueOf(
        backStackEntry?.destination?.route ?: FundRakyatScreen.Home.name
    )

    val topLevelScreens = setOf(
        FundRakyatScreen.Home,
        FundRakyatScreen.Activity,
        FundRakyatScreen.Profile
    )

    Scaffold(
        topBar = {
            FundRakyatAppBar(
                currentScreen = currentScreen,
                canNavigateBack = navController.previousBackStackEntry != null
                        && currentScreen !in topLevelScreens,
                navigateUp = { navController.navigateUp() }
            )
        },
        bottomBar = {
            AppBottomNav(
                currentScreen = currentScreen,
                onHomeClick = {
                    navController.navigate(FundRakyatScreen.Home.name) {
                        popUpTo(FundRakyatScreen.Home.name) { inclusive = true }
                    }
                },
                onActivityClick = {
                    navController.navigate(FundRakyatScreen.Activity.name) {
                        popUpTo(FundRakyatScreen.Home.name)
                    }
                },
                onProfileClick = {
                    navController.navigate(FundRakyatScreen.Profile.name) {
                        popUpTo(FundRakyatScreen.Home.name)
                    }
                }
            )
        }
    ) { innerPadding ->

        val donationUiState by donationViewModel.uiState.collectAsState()
        val profileUiState by profileViewModel.uiState.collectAsState()

        NavHost(
            navController = navController,
            startDestination = FundRakyatScreen.Home.name,
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            // Screen 1: Home
            composable(route = FundRakyatScreen.Home.name) {
                HomeScreen(
                    profileUiState = profileUiState,
                    onProfileEditSave = { name -> profileViewModel.setDisplayName(name) },
                    onCampaignClick = { campaign ->
                        donationViewModel.selectCampaign(campaign.title)
                        navController.navigate(FundRakyatScreen.CampaignDetail.name)
                    }
                )
            }

            // Screen 2: Campaign Detail
            composable(route = FundRakyatScreen.CampaignDetail.name) {
                CampaignDetailScreen(
                    campaignTitle = donationUiState.campaignTitle,
                    onDonateClick = {
                        donationViewModel.prefillFromProfile(
                            name  = profileUiState.displayName,
                            email = profileUiState.email,
                            phone = profileUiState.phone
                        )
                        navController.navigate(FundRakyatScreen.DonateForm.name)
                    },
                    onCancelClick = { navController.navigateUp() }
                )
            }

            // Screen 3: Donate Form
            composable(route = FundRakyatScreen.DonateForm.name) {
                DonateFormScreen(
                    uiState = donationUiState,
                    onDonorNameChange = { donationViewModel.setDonorName(it) },
                    onDonorEmailChange = { donationViewModel.setDonorEmail(it) },
                    onDonorPhoneChange = { donationViewModel.setDonorPhone(it) },
                    onAmountChange = { donationViewModel.setDonationAmount(it) },
                    onPaymentMethodChange = { donationViewModel.setPaymentMethod(it) },
                    onNextClick = {
                        donationViewModel.confirmDonation()
                        navController.navigate(FundRakyatScreen.DonationSummary.name)
                    },
                    onCancelClick = {
                        donationViewModel.resetDonation()
                        navController.popBackStack(FundRakyatScreen.Home.name, inclusive = false)
                    }
                )
            }

            // Screen 4: Donation Summary
            composable(route = FundRakyatScreen.DonationSummary.name) {
                DonationSummaryScreen(
                    uiState = donationUiState,
                    onDoneClick = {
                        profileViewModel.recordDonation(donationUiState.donationAmount)
                        donationViewModel.resetDonation()
                        navController.popBackStack(FundRakyatScreen.Home.name, inclusive = false)
                    }
                )
            }

            // Screen 5: Activity
            composable(route = FundRakyatScreen.Activity.name) {
                ActivityScreen(profileUiState = profileUiState)
            }

            // Screen 6: Profile
            composable(route = FundRakyatScreen.Profile.name) {
                ProfileScreen(
                    uiState      = profileUiState,
                    onNameSave   = { profileViewModel.setDisplayName(it) },
                    onEmailSave  = { profileViewModel.setEmail(it) },
                    onPhoneSave  = { profileViewModel.setPhone(it) }
                )
            }
        }
    }
}
