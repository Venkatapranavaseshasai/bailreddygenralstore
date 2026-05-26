package pranavasai.com.bailreddygenaralstore.ui.screens.admin

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.TrendingUp
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun AdminDashboardScreen(
    onNavigateToBilling: () -> Unit = {},
    onNavigateToInventory: () -> Unit = {},
    onNavigateToCustomers: () -> Unit = {},
    onNavigateToReports: () -> Unit = {}
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp)
    ) {
        item {
            Text(
                text = "Bali Reddy General Store",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
            Text(
                text = "Daily Store Overview & Management",
                fontSize = 14.sp,
                color = Color.Gray
            )
            Spacer(modifier = Modifier.height(24.dp))
        }

        item {
            AdminStatCard(
                title = "Total Sales",
                value = "₹42,500.00",
                icon = Icons.AutoMirrored.Filled.TrendingUp,
                iconTint = Color(0xFF4CAF50),
                badge = "+12%",
                badgeBg = Color(0xFFE8F5E9),
                badgeText = Color(0xFF2E7D32)
            )
            Spacer(modifier = Modifier.height(16.dp))
        }

        item {
            AdminStatCard(
                title = "Pending Balances",
                value = "₹12,480.00",
                icon = Icons.Default.RequestQuote,
                iconTint = Color(0xFFFF9800),
                badge = null
            )
            Spacer(modifier = Modifier.height(16.dp))
        }

        item {
            AdminStatCard(
                title = "Paid Amount",
                value = "₹30,020.00",
                icon = Icons.Default.Receipt,
                iconTint = Color(0xFF2196F3),
                badge = null
            )
            Spacer(modifier = Modifier.height(16.dp))
        }

        item {
            AdminStatCard(
                title = "Total Customers",
                value = "184",
                icon = Icons.Default.People,
                iconTint = Color(0xFF673AB7),
                badge = "New: 4",
                badgeBg = Color(0xFFF5F5F5),
                badgeText = Color.Gray
            )
            Spacer(modifier = Modifier.height(32.dp))
        }

        item {
            Text(
                text = "Quick Actions",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 16.dp)
            )
        }

        item {
            QuickActionCard(
                title = "Customer Management",
                description = "Track accounts, credit limits, and purchase history.",
                icon = Icons.Default.People,
                iconBg = Color(0xFFE3F2FD),
                iconTint = Color(0xFF1976D2),
                buttons = listOf("Add Customer", "Credit Ledger"),
                onButtonClick = { onNavigateToCustomers() }
            )
            Spacer(modifier = Modifier.height(16.dp))
        }

        item {
            QuickActionCard(
                title = "Billing",
                description = "Start a new checkout and generate digital invoices.",
                icon = Icons.Default.Receipt,
                iconBg = Color(0xFFE8F5E9),
                iconTint = Color(0xFF2E7D32),
                buttons = listOf("Quick Bill", "Open Drafts"),
                containerColor = Color(0xFF388E3C),
                contentColor = Color.White,
                onButtonClick = { if (it == "Quick Bill") onNavigateToBilling() }
            )
            Spacer(modifier = Modifier.height(16.dp))
        }

        item {
            QuickActionCard(
                title = "Product Management",
                description = "Update stock levels, pricing, and category tagging.",
                icon = Icons.Default.Inventory,
                iconBg = Color(0xFFFFF3E0),
                iconTint = Color(0xFFE65100),
                buttons = listOf("View Inventory", "Import Catalog"),
                onButtonClick = { if (it == "View Inventory") onNavigateToInventory() }
            )
            Spacer(modifier = Modifier.height(16.dp))
        }

        item {
            QuickActionCard(
                title = "Reports",
                description = "Detailed financial statements and inventory analysis.",
                icon = Icons.Default.Assessment,
                iconBg = Color(0xFFF5F5F5),
                iconTint = Color.Gray,
                buttons = listOf("Sales Summary", "Profit & Loss"),
                onButtonClick = { onNavigateToReports() }
            )
            Spacer(modifier = Modifier.height(32.dp))
        }

        item {
            RecentSalesSection()
            Spacer(modifier = Modifier.height(24.dp))
        }

        item {
            StorePerformanceCard()
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
fun AdminStatCard(
    title: String,
    value: String,
    icon: ImageVector,
    iconTint: Color,
    badge: String?,
    badgeBg: Color = Color.White,
    badgeText: Color = Color.Black
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, Color(0xFFEEEEEE))
    ) {
        Row(
            modifier = Modifier
                .padding(20.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = iconTint.copy(alpha = 0.1f),
                    modifier = Modifier.size(40.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(imageVector = icon, contentDescription = null, tint = iconTint, modifier = Modifier.size(20.dp))
                    }
                }
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Text(text = title, fontSize = 12.sp, color = Color.Gray)
                    Text(text = value, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                }
            }
            if (badge != null) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = badgeBg
                ) {
                    Text(
                        text = badge,
                        color = badgeText,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun QuickActionCard(
    title: String,
    description: String,
    icon: ImageVector,
    iconBg: Color,
    iconTint: Color,
    buttons: List<String>,
    containerColor: Color = Color.White,
    contentColor: Color = Color.Black,
    onButtonClick: (String) -> Unit = {}
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = containerColor),
        border = if (containerColor == Color.White) BorderStroke(1.dp, Color(0xFFEEEEEE)) else null
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = iconBg,
                    modifier = Modifier.size(56.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(imageVector = icon, contentDescription = null, tint = iconTint, modifier = Modifier.size(28.dp))
                    }
                }
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Text(text = title, fontWeight = FontWeight.Bold, fontSize = 18.sp, color = contentColor)
                    Text(text = description, fontSize = 13.sp, color = contentColor.copy(alpha = 0.7f))
                }
            }
            Spacer(modifier = Modifier.height(20.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                buttons.forEach { buttonLabel ->
                    OutlinedButton(
                        onClick = { onButtonClick(buttonLabel) },
                        modifier = Modifier.height(36.dp),
                        shape = RoundedCornerShape(18.dp),
                        colors = ButtonDefaults.outlinedButtonColors(
                            containerColor = if (containerColor == Color.White) Color(0xFFF5F5F5) else Color.White.copy(alpha = 0.2f),
                            contentColor = contentColor
                        ),
                        border = if (containerColor == Color.White) BorderStroke(1.dp, Color(0xFFE0E0E0)) else null
                    ) {
                        Text(text = buttonLabel, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

@Composable
fun RecentSalesSection() {
    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Bottom
        ) {
            Text(text = "Recent Sales", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Text(text = "View All", fontSize = 14.sp, color = Color(0xFF2E7D32), fontWeight = FontWeight.Bold)
        }
        Spacer(modifier = Modifier.height(16.dp))
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.dp, Color(0xFFEEEEEE))
        ) {
            Column {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFFF5F5F5))
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(text = "Bill ID", fontWeight = FontWeight.Bold, fontSize = 12.sp, modifier = Modifier.weight(1f))
                    Text(text = "Customer", fontWeight = FontWeight.Bold, fontSize = 12.sp, modifier = Modifier.weight(2f))
                    Text(text = "Amount", fontWeight = FontWeight.Bold, fontSize = 12.sp, textAlign = TextAlign.End, modifier = Modifier.weight(1.5f))
                }
                SaleRow("#4629", "Ravi Kumar", "₹1,248")
                HorizontalDivider(color = Color(0xFFEEEEEE), modifier = Modifier.padding(horizontal = 16.dp))
                SaleRow("#4628", "S. Lakshmi", "₹950")
                HorizontalDivider(color = Color(0xFFEEEEEE), modifier = Modifier.padding(horizontal = 16.dp))
                SaleRow("#4627", "Mohammad Ali", "₹3,420")
            }
        }
    }
}

@Composable
fun SaleRow(id: String, customer: String, amount: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = id, fontSize = 13.sp, color = Color.Gray, modifier = Modifier.weight(1f))
        Text(text = customer, fontSize = 13.sp, fontWeight = FontWeight.Medium, modifier = Modifier.weight(2f))
        Text(text = amount, fontSize = 13.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.End, modifier = Modifier.weight(1.5f))
    }
}

@Composable
fun StorePerformanceCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF64B5F6))
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text(text = "Store Performance", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Text(
                text = "Your store is performing 15% better than last month. Keep it up!",
                color = Color.White.copy(alpha = 0.8f),
                fontSize = 13.sp
            )
            Spacer(modifier = Modifier.height(24.dp))
            
            Column {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(text = "Sales Goal", color = Color.White, fontSize = 12.sp)
                    Text(text = "85%", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }
                Spacer(modifier = Modifier.height(8.dp))
                LinearProgressIndicator(
                    progress = { 0.85f },
                    modifier = Modifier.fillMaxWidth().height(6.dp).clip(CircleShape),
                    color = Color(0xFF0D47A1),
                    trackColor = Color.White.copy(alpha = 0.3f)
                )
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color(0xFF1565C0))
                    .padding(16.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.BarChart,
                    contentDescription = null,
                    tint = Color.White.copy(alpha = 0.5f),
                    modifier = Modifier.fillMaxSize()
                )
            }
        }
    }
}
