package com.example.subscriptionstracker.ui.theme.screens.subscriptions

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.subscriptionstracker.data.SubscriptionViewModel
import com.example.subscriptionstracker.navigation.ROUTE_DASHBOARD
import com.example.subscriptionstracker.ui.theme.SubscriptionsTrackerTheme
import java.time.LocalDate
import java.time.format.DateTimeFormatter

// Defined missing enums and data class to fix compilation errors and provide a working UI.
// These models were previously imported from a non-existent package 'com.subscriptionmemory'.
enum class BillingCycle { Monthly, Yearly }
enum class Category { Entertainment, Utilities, Food, Other }

data class Subscription(
    val id: String,
    val name: String,
    val amount: Double,
    val billingCycle: BillingCycle,
    val category: Category,
    val nextRenewalDate: Long,
    val reminderDaysBefore: Int,
    val isActive: Boolean
)

/**
 * Screen that displays the list of subscriptions.
 * Currently serves as a wrapper for SubscriptionDetailScreen to satisfy AppNavHost navigation.
 */
@Composable
fun ViewSubscriptionsScreen(navController: NavController) {
    // This function matches the navigation route in AppNavHost.kt
    SubscriptionDetailScreen(
        subscriptionId = "1",
        viewModel = SubscriptionViewModel(),
        navController = navController
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SubscriptionDetailScreen(
    subscriptionId: String,
    viewModel: SubscriptionViewModel,
    navController: NavController
) {
    // Mock data used to fix render issues and provide a preview,
    // as the project's data models and ViewModel are currently incomplete or mismatched.
    val subscription = remember {
        Subscription(
            id = subscriptionId,
            name = "Netflix",
            amount = 15.99,
            billingCycle = BillingCycle.Monthly,
            category = Category.Entertainment,
            nextRenewalDate = LocalDate.now().plusDays(10).toEpochDay(),
            reminderDaysBefore = 2,
            isActive = true
        )
    }

    var showDeleteDialog by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(subscription.name) },
                navigationIcon = {
                    IconButton(onClick = { navController.navigate(ROUTE_DASHBOARD) }) {
                        // Use AutoMirrored version for better RTL support
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back",)
                    }
                },
                actions = {
                    IconButton(onClick = { showDeleteDialog = true }) {
                        Icon(Icons.Default.Delete, contentDescription = "Delete")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Amount Card
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "$${"%.2f".format(subscription.amount)}",
                        style = MaterialTheme.typography.headlineLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = "/${subscription.billingCycle.name.lowercase()}",
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
            }

            // Details
            DetailItem("Category", subscription.category.name)
            DetailItem(
                "Next Renewal",
                LocalDate.ofEpochDay(subscription.nextRenewalDate)
                    .format(DateTimeFormatter.ofPattern("MMM dd, yyyy"))
            )
            DetailItem("Reminder", "${subscription.reminderDaysBefore} days before")
            DetailItem("Status", if (subscription.isActive) "Active" else "Inactive")

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = {
                    // Placeholder for renewal logic using the viewModel
                    // viewModel.updateSubscription(...)
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Mark as Paid (Renew Now)")
            }
        }
    }

    if (showDeleteDialog) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog = false },
            title = { Text("Delete Subscription") },
            text = { Text("Are you sure you want to delete ${subscription.name}?") },
            confirmButton = {
                TextButton(
                    onClick = {
                        showDeleteDialog = false
                        navController.popBackStack()
                    }
                ) {
                    Text("Delete", color = MaterialTheme.colorScheme.error)
                }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }
}

@Composable
private fun DetailItem(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.Medium
        )
    }
}

@Preview(showBackground = true)
@Composable
fun SubscriptionDetailScreenPreview() {
    SubscriptionsTrackerTheme {
        // Providing a dummy NavController and ViewModel for the preview to render correctly
        val navController = rememberNavController()
        SubscriptionDetailScreen(
            subscriptionId = "1",
            viewModel = SubscriptionViewModel(),
            navController = navController
        )
    }
}
