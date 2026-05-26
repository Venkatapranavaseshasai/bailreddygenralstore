package pranavasai.com.bailreddygenaralstore.ui.screens.admin

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun NotificationsScreen() {
    var paymentAlerts by remember { mutableStateOf(true) }
    var stockUpdates by remember { mutableStateOf(true) }
    var newArrivals by remember { mutableStateOf(false) }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = { },
                containerColor = Color(0xFF2E7D32),
                contentColor = Color.White,
                shape = CircleShape
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add")
            }
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(16.dp)
        ) {
            item {
                Text(
                    text = "Notifications Center",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
                Text(
                    text = "Stay updated with store activities, inventory alerts, and customer payments.",
                    fontSize = 14.sp,
                    color = Color.Gray
                )
                Spacer(modifier = Modifier.height(24.dp))
            }

            // Summary Cards
            item {
                NotificationSummaryCard("Critical Alerts", "4 Pending", Icons.Default.Warning, Color(0xFFFFEBEE), Color(0xFFC62828))
                Spacer(modifier = Modifier.height(12.dp))
                NotificationSummaryCard("Reminders", "8 Unpaid", Icons.Default.Payments, Color(0xFFE3F2FD), Color(0xFF1976D2))
                Spacer(modifier = Modifier.height(12.dp))
                NotificationSummaryCard("Updates", "12 New Items", Icons.Default.CheckCircle, Color(0xFFE8F5E9), Color(0xFF2E7D32))
                Spacer(modifier = Modifier.height(32.dp))
            }

            item {
                Text(text = "Recent Notifications", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Spacer(modifier = Modifier.height(16.dp))
            }

            // Low Stock Alert
            item {
                NotificationItem(
                    title = "Low Stock Alert: Organic Rice (5kg)",
                    description = "Stock level has dropped to 3 units. Reorder recommended immediately to avoid sales interruption.",
                    time = "18m ago",
                    icon = Icons.Default.Inventory,
                    iconBg = Color(0xFFFFEBEE),
                    iconTint = Color(0xFFC62828),
                    actions = listOf("Order Now" to Color(0xFF2E7D32), "View Details" to Color(0xFFEEEEEE))
                )
                Spacer(modifier = Modifier.height(16.dp))
            }

            // Payment Reminder
            item {
                NotificationItem(
                    title = "Payment Reminder: Rajesh Kumar",
                    description = "Invoice #INV-9042 for ₹1,240.00 is overdue by 3 days. Send a WhatsApp nudge?",
                    time = "2h ago",
                    icon = Icons.Default.Payments,
                    iconBg = Color(0xFFE3F2FD),
                    iconTint = Color(0xFF1976D2),
                    actions = listOf("Nudge Client" to Color(0xFF1976D2), "View Invoice" to Color(0xFFEEEEEE))
                )
                Spacer(modifier = Modifier.height(16.dp))
            }

            // New Product
            item {
                NotificationItem(
                    title = "New Product: Artisanal Honey Batch",
                    description = "A new shipment of pure forest honey has arrived. Update your storefront display to boost sales.",
                    time = "5h ago",
                    icon = Icons.Default.Campaign,
                    iconBg = Color(0xFFE8F5E9),
                    iconTint = Color(0xFF2E7D32),
                    hasImage = true,
                    actions = listOf("Manage Catalog" to Color(0xFF1B5E20), "Dismiss" to Color(0xFFEEEEEE))
                )
                Spacer(modifier = Modifier.height(16.dp))
            }

            // Inventory Summary Card
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF388E3C))
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Text("Inventory Summary", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                        Text(
                            "Your store health is looking good, but 2 categories need attention.",
                            color = Color.White.copy(alpha = 0.8f),
                            fontSize = 13.sp
                        )
                        Spacer(modifier = Modifier.height(20.dp))
                        InventoryStatusRow("Dairy Products", "Low", Color(0xFFC62828))
                        Spacer(modifier = Modifier.height(12.dp))
                        InventoryStatusRow("Cleaning Supplies", "Full", Color.White.copy(alpha = 0.2f), textColor = Color.White)
                    }
                }
                Spacer(modifier = Modifier.height(24.dp))
            }

            // Notification Settings
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F5F5))
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Notification Settings", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                        Spacer(modifier = Modifier.height(16.dp))
                        SettingsToggle("Payment Alerts", paymentAlerts) { paymentAlerts = it }
                        SettingsToggle("Stock Level Updates", stockUpdates) { stockUpdates = it }
                        SettingsToggle("New Arrivals", newArrivals) { newArrivals = it }
                    }
                }
                Spacer(modifier = Modifier.height(48.dp))
            }
        }
    }
}

@Composable
fun NotificationSummaryCard(title: String, value: String, icon: ImageVector, bg: Color, iconColor: Color) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = bg,
                modifier = Modifier.size(40.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(icon, contentDescription = null, tint = iconColor, modifier = Modifier.size(20.dp))
                }
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(title, fontSize = 12.sp, color = Color.Gray)
                Text(value, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = iconColor)
            }
        }
    }
}

@Composable
fun NotificationItem(
    title: String,
    description: String,
    time: String,
    icon: ImageVector,
    iconBg: Color,
    iconTint: Color,
    hasImage: Boolean = false,
    actions: List<Pair<String, Color>> = emptyList()
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.Top) {
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = iconBg,
                    modifier = Modifier.size(40.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(icon, contentDescription = null, tint = iconTint, modifier = Modifier.size(20.dp))
                    }
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(title, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(description, fontSize = 13.sp, color = Color.Gray, lineHeight = 18.sp)
                }
                Text(time, fontSize = 11.sp, color = Color.Gray)
            }

            if (hasImage) {
                Spacer(modifier = Modifier.height(12.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(120.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(Color(0xFFF5F5F5)),
                    contentAlignment = Alignment.Center
                ) {
                    // Placeholder for image
                    Icon(Icons.Default.Image, contentDescription = null, tint = Color.LightGray, modifier = Modifier.size(48.dp))
                }
            }

            if (actions.isNotEmpty()) {
                Spacer(modifier = Modifier.height(16.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    actions.forEach { (label, color) ->
                        Button(
                            onClick = { },
                            modifier = Modifier.height(36.dp),
                            shape = RoundedCornerShape(18.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = color,
                                contentColor = if (color == Color(0xFFEEEEEE)) Color.Black else Color.White
                            ),
                            contentPadding = PaddingValues(horizontal = 16.dp)
                        ) {
                            Text(label, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun InventoryStatusRow(category: String, status: String, badgeBg: Color, textColor: Color = Color.White) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(8.dp))
            .background(Color.White.copy(alpha = 0.1f))
            .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(category, color = Color.White, fontSize = 14.sp)
        Surface(
            shape = RoundedCornerShape(4.dp),
            color = badgeBg
        ) {
            Text(
                status,
                color = textColor,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
            )
        }
    }
}

@Composable
fun SettingsToggle(label: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(label, fontSize = 14.sp)
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(
                checkedThumbColor = Color.White,
                checkedTrackColor = Color(0xFF2E7D32)
            )
        )
    }
}
