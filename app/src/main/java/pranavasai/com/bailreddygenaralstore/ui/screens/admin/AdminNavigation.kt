package pranavasai.com.bailreddygenaralstore.ui.screens.admin

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import pranavasai.com.bailreddygenaralstore.R
import pranavasai.com.bailreddygenaralstore.ui.screens.common.ProfileScreen

@Composable
fun AdminMainContent() {
    var currentDestination by rememberSaveable { mutableStateOf(AdminDestinations.SALES) }

    NavigationSuiteScaffold(
        navigationSuiteItems = {
            AdminDestinations.entries.forEach {
                item(
                    icon = {
                        Icon(
                            painterResource(it.icon),
                            contentDescription = it.label
                        )
                    },
                    label = { Text(it.label) },
                    selected = it == currentDestination,
                    onClick = { currentDestination = it }
                )
            }
        }
    ) {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            topBar = {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        val title = when(currentDestination) {
                            AdminDestinations.BILLING -> "New Sale"
                            else -> "StoreMaster Pro"
                        }
                        val icon = when(currentDestination) {
                            AdminDestinations.BILLING -> Icons.Default.Menu
                            else -> null
                        }

                        if (icon != null) {
                            Icon(icon, contentDescription = null, tint = Color(0xFF1B5E20))
                            Spacer(modifier = Modifier.width(8.dp))
                        } else {
                            Icon(
                                painter = painterResource(id = R.drawable.ic_storefront),
                                contentDescription = null,
                                modifier = Modifier.size(24.dp),
                                tint = Color(0xFF1B5E20)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                        }
                        
                        Text(
                            text = title,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF1B5E20)
                        )
                    }
                    IconButton(onClick = { }) {
                        Icon(
                            imageVector = Icons.Default.Person,
                            contentDescription = "Profile",
                            modifier = Modifier
                                .size(32.dp)
                                .clip(CircleShape)
                                .background(Color(0xFFF5F5F5))
                                .padding(4.dp)
                        )
                    }
                }
            }
        ) { innerPadding ->
            Box(modifier = Modifier.padding(innerPadding)) {
                when (currentDestination) {
                    AdminDestinations.SALES -> AdminDashboardScreen(
                        onNavigateToBilling = { currentDestination = AdminDestinations.BILLING },
                        onNavigateToInventory = { currentDestination = AdminDestinations.INVENTORY },
                        onNavigateToCustomers = { currentDestination = AdminDestinations.CUSTOMERS },
                        onNavigateToReports = { currentDestination = AdminDestinations.REPORTS }
                    )
                    AdminDestinations.BILLING -> BillingScreen()
                    AdminDestinations.CUSTOMERS -> CustomerManagementScreen()
                    AdminDestinations.INVENTORY -> ProductManagementScreen()
                    AdminDestinations.ALERTS -> NotificationsScreen()
                    AdminDestinations.REPORTS -> ReportsScreen()
                    AdminDestinations.PROFILE -> ProfileScreen()
                }
            }
        }
    }
}

enum class AdminDestinations(
    val label: String,
    val icon: Int,
) {
    SALES("Sales", R.drawable.ic_storefront),
    BILLING("Billing", R.drawable.ic_billing),
    INVENTORY("Inventory", R.drawable.ic_inventory),
    CUSTOMERS("Customers", R.drawable.ic_customers),
    ALERTS("Alerts", R.drawable.ic_alerts),
    REPORTS("Reports", R.drawable.ic_reports),
    PROFILE("Profile", R.drawable.ic_account_box),
}
