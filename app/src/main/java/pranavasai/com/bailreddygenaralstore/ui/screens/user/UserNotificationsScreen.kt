package pranavasai.com.bailreddygenaralstore.ui.screens.user

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocalOffer
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Payment
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun UserNotificationsScreen() {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp)
    ) {
        item {
            Text(
                text = "Notifications",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
            Text(
                text = "Personalized alerts, offers, and payment reminders.",
                fontSize = 14.sp,
                color = Color.Gray
            )
            Spacer(modifier = Modifier.height(24.dp))
        }

        items(userNotifications) { notification ->
            UserNotificationItem(notification)
            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
fun UserNotificationItem(notification: UserNotification) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, Color(0xFFEEEEEE))
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.Top
        ) {
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = notification.iconBg,
                modifier = Modifier.size(40.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = notification.icon,
                        contentDescription = null,
                        tint = notification.iconTint,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = notification.title, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                    Text(text = notification.time, fontSize = 11.sp, color = Color.Gray)
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(text = notification.description, fontSize = 13.sp, color = Color.Gray, lineHeight = 18.sp)
                
                if (notification.action != null) {
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = notification.action,
                        color = Color(0xFF1B5E20),
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp
                    )
                }
            }
        }
    }
}

data class UserNotification(
    val title: String,
    val description: String,
    val time: String,
    val icon: ImageVector,
    val iconBg: Color,
    val iconTint: Color,
    val action: String? = null
)

val userNotifications = listOf(
    UserNotification(
        "Special Offer for You!",
        "Get 10% OFF on your next purchase of fresh vegetables. Valid for 3 days.",
        "1h ago",
        Icons.Default.LocalOffer,
        Color(0xFFE8F5E9),
        Color(0xFF2E7D32),
        "Claim Offer"
    ),
    UserNotification(
        "Payment Received",
        "We have received your payment of ₹1,240.00 for bill #INV-9042.",
        "5h ago",
        Icons.Default.Payment,
        Color(0xFFE3F2FD),
        Color(0xFF1976D2),
        "View Receipt"
    ),
    UserNotification(
        "New Items in Stock",
        "Your favorite Organic Honey is back in stock. Hurry before it runs out!",
        "Yesterday",
        Icons.Default.Notifications,
        Color(0xFFFFF3E0),
        Color(0xFFE65100),
        "Buy Now"
    )
)
