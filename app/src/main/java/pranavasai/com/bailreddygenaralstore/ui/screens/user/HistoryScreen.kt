package pranavasai.com.bailreddygenaralstore.ui.screens.user

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun HistoryScreen() {
    var searchQuery by remember { mutableStateOf("") }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp)
    ) {
        item {
            Text(
                text = "Purchase History",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
            Text(
                text = "Track your past orders and digital receipts.",
                fontSize = 14.sp,
                color = Color.Gray
            )
            Spacer(modifier = Modifier.height(24.dp))
        }

        item {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Search by bill ID or item name...", fontSize = 14.sp) },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = Color(0xFFF5F5F5),
                    unfocusedContainerColor = Color(0xFFF5F5F5),
                    unfocusedBorderColor = Color.Transparent
                )
            )
            Spacer(modifier = Modifier.height(24.dp))
        }

        items(userPurchaseHistory) { purchase ->
            UserPurchaseCard(purchase)
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
fun UserPurchaseCard(purchase: UserPurchase) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, Color(0xFFEEEEEE))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = Color(0xFFF5F5F5),
                        modifier = Modifier.size(40.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(Icons.Default.ShoppingBag, contentDescription = null, tint = Color.Gray)
                        }
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(text = purchase.title, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                        Text(text = purchase.id, fontSize = 12.sp, color = Color.Gray)
                    }
                }
                Column(horizontalAlignment = Alignment.End) {
                    Text(text = purchase.amount, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    Surface(
                        shape = RoundedCornerShape(4.dp),
                        color = if (purchase.status == "PAID") Color(0xFFE8F5E9) else Color(0xFFFFEBEE)
                    ) {
                        Text(
                            text = purchase.status,
                            color = if (purchase.status == "PAID") Color(0xFF2E7D32) else Color(0xFFC62828),
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
            HorizontalDivider(color = Color(0xFFF5F5F5))
            Spacer(modifier = Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(text = purchase.date, fontSize = 12.sp, color = Color.Gray)
                Text(text = "${purchase.itemCount} Items", fontSize = 12.sp, color = Color.Gray)
                Text(text = "View Receipt", color = Color(0xFF1976D2), fontSize = 12.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

data class UserPurchase(
    val title: String,
    val id: String,
    val date: String,
    val amount: String,
    val itemCount: Int,
    val status: String
)

val userPurchaseHistory = listOf(
    UserPurchase("Monthly Grocery Haul", "INV-9042", "24 Oct 2023, 11:45 AM", "₹1,240.00", 14, "PAID"),
    UserPurchase("Daily Essentials", "INV-9035", "22 Oct 2023, 08:20 PM", "₹450.00", 5, "PAID"),
    UserPurchase("Bakery Items", "INV-9021", "19 Oct 2023, 10:15 AM", "₹188.50", 3, "PAID"),
    UserPurchase("Household Supplies", "INV-8998", "15 Oct 2023, 04:30 PM", "₹2,100.00", 8, "PAID")
)
