package pranavasai.com.bailreddygenaralstore.ui.screens.admin

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomerManagementScreen() {
    var searchQuery by remember { mutableStateOf("") }
    var selectedCustomer by remember { mutableStateOf<CustomerData?>(null) }

    if (selectedCustomer != null) {
        CustomerDetailDialog(
            customer = selectedCustomer!!
        ) {
            selectedCustomer = null
        }
    }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = { },
                containerColor = Color(0xFF2E7D32),
                contentColor = Color.White,
                shape = RoundedCornerShape(16.dp)
            ) {
                Icon(Icons.Default.PersonAdd, contentDescription = "Add Customer")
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
                    text = "Customers",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
                Text(
                    text = "Manage your customer relationships and outstanding udhaar.",
                    fontSize = 14.sp,
                    color = Color.Gray
                )
                Spacer(modifier = Modifier.height(24.dp))
            }

            // Search Bar
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { searchQuery = it },
                        modifier = Modifier.weight(1f),
                        placeholder = { Text("Search by name or phone...", fontSize = 14.sp) },
                        leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = Color(0xFFF5F5F5),
                            unfocusedContainerColor = Color(0xFFF5F5F5),
                            unfocusedBorderColor = Color.Transparent,
                            focusedBorderColor = Color(0xFF2E7D32)
                        )
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Surface(
                        modifier = Modifier.size(56.dp),
                        shape = RoundedCornerShape(12.dp),
                        color = Color(0xFFF5F5F5)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(Icons.Default.FilterList, contentDescription = "Filter")
                        }
                    }
                }
                Spacer(modifier = Modifier.height(24.dp))
            }

            // Summary Cards
            item {
                SummaryCard(title = "Total Customers", value = "1,284", containerColor = Color.White, contentColor = Color.Black)
                Spacer(modifier = Modifier.height(12.dp))
                SummaryCard(title = "Total Outstanding Udhaar", value = "₹42,350", containerColor = Color(0xFF388E3C), contentColor = Color.White)
                Spacer(modifier = Modifier.height(12.dp))
                SummaryCard(title = "Active This Month", value = "856", containerColor = Color.White, contentColor = Color.Black)
                Spacer(modifier = Modifier.height(32.dp))
            }

            // List Header
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = "Active Accounts", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    Text(text = "Showing 24 entries", color = Color.Gray, fontSize = 12.sp)
                }
                Spacer(modifier = Modifier.height(16.dp))
                HorizontalDivider(color = Color(0xFFEEEEEE))
            }

            // Customer List
            items(customerList) { customer ->
                CustomerItem(
                    customer = customer,
                    onClick = { selectedCustomer = customer }
                )
                HorizontalDivider(color = Color(0xFFEEEEEE))
            }
        }
    }
}

@Composable
fun CustomerDetailDialog(customer: CustomerData, onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        confirmButton = {
            Button(
                onClick = onDismiss,
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E7D32))
            ) {
                Text("Close")
            }
        },
        title = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(
                    modifier = Modifier.size(40.dp),
                    shape = CircleShape,
                    color = customer.avatarBg
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(customer.initials, color = Color.White, fontWeight = FontWeight.Bold)
                    }
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(text = customer.name, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    Text(text = customer.phone, fontSize = 12.sp, color = Color.Gray)
                }
            }
        },
        text = {
            Column(modifier = Modifier.fillMaxWidth()) {
                HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))
                
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Paid Amount", color = Color.Gray)
                    Text(customer.paidAmount, fontWeight = FontWeight.Bold, color = Color(0xFF2E7D32))
                }
                
                Spacer(modifier = Modifier.height(8.dp))
                
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Remaining Balance", color = Color.Gray)
                    Text(customer.amount, fontWeight = FontWeight.Bold, color = if (customer.status == "Overdue") Color.Red else Color.Black)
                }

                if (customer.todayTransactions.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(16.dp))
                    Text("Today's Payments", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    Spacer(modifier = Modifier.height(8.dp))
                    customer.todayTransactions.forEach { transaction ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column {
                                Text(transaction.amount, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = Color(0xFF2E7D32))
                                Text("${transaction.date} • ${transaction.time}", fontSize = 11.sp, color = Color.Gray)
                            }
                            Icon(Icons.Default.CheckCircle, contentDescription = null, tint = Color(0xFF2E7D32), modifier = Modifier.size(16.dp))
                        }
                    }
                }
                
                Spacer(modifier = Modifier.height(24.dp))
                
                Button(
                    onClick = { /* Launch WhatsApp Logic */ },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF25D366)), // WhatsApp Green
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.AutoMirrored.Filled.Chat, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Send WhatsApp Message", fontWeight = FontWeight.Bold)
                    }
                }
            }
        },
        shape = RoundedCornerShape(16.dp),
        containerColor = Color.White
    )
}

@Composable
fun SummaryCard(title: String, value: String, containerColor: Color, contentColor: Color) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = containerColor),
        elevation = CardDefaults.cardElevation(defaultElevation = if (containerColor == Color.White) 2.dp else 0.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text(text = title, fontSize = 12.sp, color = contentColor.copy(alpha = 0.7f))
            Text(text = value, fontSize = 24.sp, fontWeight = FontWeight.Bold, color = contentColor)
        }
    }
}

@Composable
fun CustomerItem(customer: CustomerData, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Surface(
            modifier = Modifier.size(48.dp),
            shape = CircleShape,
            color = customer.avatarBg
        ) {
            Box(contentAlignment = Alignment.Center) {
                Text(
                    text = customer.initials,
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp
                )
            }
        }
        Spacer(modifier = Modifier.width(16.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(text = customer.name, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Text(text = customer.phone, fontSize = 12.sp, color = Color.Gray)
            Spacer(modifier = Modifier.height(8.dp))
            StatusBadge(status = customer.status)
        }
        Column(horizontalAlignment = Alignment.End) {
            if (customer.amount.isNotEmpty()) {
                Text(
                    text = customer.amount,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = if (customer.status == "Overdue") Color(0xFFC62828) else Color.Black
                )
            }
            Text(text = customer.lastPaid, fontSize = 12.sp, color = Color.Gray)
            if (customer.status == "Inactive") {
                Text(text = "Clear balance", fontSize = 12.sp, color = Color.Gray)
            }
        }
    }
}

@Composable
fun StatusBadge(status: String) {
    val (bgColor, contentColor, icon) = when (status) {
        "Overdue" -> Triple(Color(0xFFBF360C), Color.White, Icons.Default.Error)
        "Regular" -> Triple(Color(0xFFE8F5E9), Color(0xFF2E7D32), Icons.Default.CheckCircle)
        "Low Balance" -> Triple(Color(0xFFEF6C00), Color.White, Icons.Default.Warning)
        "Inactive" -> Triple(Color(0xFFF5F5F5), Color.Gray, Icons.Default.History)
        else -> Triple(Color.LightGray, Color.Black, Icons.Default.Info)
    }

    Surface(
        shape = RoundedCornerShape(12.dp),
        color = bgColor
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier.size(14.dp),
                tint = contentColor
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = status,
                color = contentColor,
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

data class CustomerData(
    val name: String,
    val phone: String,
    val initials: String,
    val avatarBg: Color,
    val status: String,
    val amount: String,
    val lastPaid: String,
    val paidAmount: String,
    val todayTransactions: List<TransactionData> = emptyList()
)

data class TransactionData(
    val amount: String,
    val date: String,
    val time: String
)

val customerList = listOf(
    CustomerData(
        "Anil Kumar", "+91 98765 43210", "AK", Color(0xFF64B5F6), "Overdue", "₹2,450.00", "Last paid 12 days ago", "₹15,000.00",
        listOf(TransactionData("₹500.00", "24 Oct", "09:30 AM"))
    ),
    CustomerData(
        "Sunita Patel", "+91 88234 11223", "SP", Color(0xFFE0E0E0), "Regular", "₹140.00", "Last paid today", "₹4,200.00",
        listOf(TransactionData("₹140.00", "24 Oct", "11:15 AM"))
    ),
    CustomerData(
        "Rajesh Khanna", "+91 77654 33211", "RK", Color(0xFF42A5F5), "Low Balance", "₹8,900.00", "Last paid 5 days ago", "₹12,500.00"
    ),
    CustomerData(
        "Meera Sharma", "+91 91234 56789", "MS", Color(0xFFE0E0E0), "Inactive", "₹0.00", "Clear balance", "₹0.00"
    )
)
