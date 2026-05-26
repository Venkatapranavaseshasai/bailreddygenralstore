package pranavasai.com.bailreddygenaralstore.ui.screens.common

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Logout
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
fun ProfileScreen(onSignOut: () -> Unit = {}) {
    var isDarkMode by remember { mutableStateOf(false) }
    var notificationsEnabled by remember { mutableStateOf(true) }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Header
        item {
            Spacer(modifier = Modifier.height(24.dp))
            Box {
                Surface(
                    modifier = Modifier.size(120.dp),
                    shape = CircleShape,
                    color = Color(0xFFF5F5F5),
                    border = BorderStroke(2.dp, Color(0xFF4CAF50))
                ) {
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = null,
                        modifier = Modifier.padding(24.dp),
                        tint = Color.LightGray
                    )
                }
                Surface(
                    modifier = Modifier
                        .size(32.dp)
                        .align(Alignment.BottomEnd),
                    shape = CircleShape,
                    color = Color(0xFF1B5E20),
                    border = BorderStroke(2.dp, Color.White)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(Icons.Default.Edit, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            Text(text = "Bali Reddy General Store", fontSize = 22.sp, fontWeight = FontWeight.Bold)
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.CheckCircle, contentDescription = null, tint = Color.Gray, modifier = Modifier.size(14.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text(text = "Verified Business Partner", fontSize = 14.sp, color = Color.Gray)
            }
            
            Spacer(modifier = Modifier.height(12.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Surface(shape = RoundedCornerShape(12.dp), color = Color(0xFF42A5F5)) {
                    Text(text = "Tier 1 Merchant", color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp))
                }
                Surface(shape = RoundedCornerShape(12.dp), color = Color(0xFFEEEEEE)) {
                    Text(text = "Since 2018", color = Color.Gray, fontSize = 11.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp))
                }
            }
            Spacer(modifier = Modifier.height(24.dp))
        }

        // Account Balance Card
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF388E3C))
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(text = "Account Balance", color = Color.White.copy(alpha = 0.8f), fontSize = 13.sp)
                    Text(text = "₹45,280.00", color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(16.dp))
                    Button(
                        onClick = { },
                        modifier = Modifier.fillMaxWidth().height(48.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFC8E6C9)),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(text = "Settle Dues", color = Color(0xFF1B5E20), fontWeight = FontWeight.Bold)
                    }
                }
            }
            Spacer(modifier = Modifier.height(24.dp))
        }

        // Contact Details Section
        item {
            SectionContainer(title = "Contact Details", icon = Icons.Default.ContactPage) {
                ProfileDetailItem("Phone Number", "+91 98765 43210", Icons.Default.Edit)
                HorizontalDivider(color = Color(0xFFF5F5F5))
                ProfileDetailItem("Email Address", "balireddy.store@example.com", Icons.Default.Edit)
                HorizontalDivider(color = Color(0xFFF5F5F5))
                ProfileDetailItem("Store Address", "Plot 45, Main Market, Guntur, AP", Icons.Default.Map)
            }
            Spacer(modifier = Modifier.height(24.dp))
        }

        // App Preferences Section
        item {
            SectionContainer(title = "App Preferences", icon = Icons.Default.SettingsInputComponent) {
                PreferenceItem("Language", "English (India)", Icons.Default.Language)
                HorizontalDivider(color = Color(0xFFF5F5F5))
                PreferenceToggleItem("Theme", if (isDarkMode) "Dark Mode" else "Light Mode", Icons.Default.DarkMode, isDarkMode) { isDarkMode = it }
                HorizontalDivider(color = Color(0xFFF5F5F5))
                PreferenceToggleItem("Notifications", if (notificationsEnabled) "Enabled" else "Disabled", Icons.Default.Notifications, notificationsEnabled) { notificationsEnabled = it }
            }
            Spacer(modifier = Modifier.height(24.dp))
        }

        // Additional Actions
        item {
            ActionButtonItem("Help Support", Icons.Default.HelpOutline, Color(0xFFEEEEEE))
            Spacer(modifier = Modifier.height(12.dp))
            ActionButtonItem("Privacy Policy", Icons.Default.PrivacyTip, Color(0xFFEEEEEE))
            Spacer(modifier = Modifier.height(12.dp))
            ActionButtonItem("Sign Out", Icons.AutoMirrored.Filled.Logout, Color(0xFFFFEBEE), Color(0xFFD32F2F), onSignOut)
            Spacer(modifier = Modifier.height(48.dp))
        }
    }
}

@Composable
fun SectionContainer(title: String, icon: ImageVector, content: @Composable ColumnScope.() -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, Color(0xFFEEEEEE))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(icon, contentDescription = null, tint = Color(0xFF1976D2), modifier = Modifier.size(20.dp))
                Spacer(modifier = Modifier.width(12.dp))
                Text(text = title, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            }
            Spacer(modifier = Modifier.height(16.dp))
            content()
        }
    }
}

@Composable
fun ProfileDetailItem(label: String, value: String, trailingIcon: ImageVector) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column {
            Text(text = label, fontSize = 11.sp, color = Color.Gray)
            Text(text = value, fontSize = 14.sp, fontWeight = FontWeight.Medium)
        }
        Icon(trailingIcon, contentDescription = null, tint = Color.LightGray, modifier = Modifier.size(18.dp))
    }
}

@Composable
fun PreferenceItem(label: String, value: String, icon: ImageVector) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, contentDescription = null, tint = Color.Gray, modifier = Modifier.size(20.dp))
        Spacer(modifier = Modifier.width(16.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(text = label, fontSize = 14.sp, fontWeight = FontWeight.Medium)
            Text(text = value, fontSize = 11.sp, color = Color.Gray)
        }
        Icon(Icons.Default.ChevronRight, contentDescription = null, tint = Color.LightGray)
    }
}

@Composable
fun PreferenceToggleItem(label: String, value: String, icon: ImageVector, checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, contentDescription = null, tint = Color.Gray, modifier = Modifier.size(20.dp))
        Spacer(modifier = Modifier.width(16.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(text = label, fontSize = 14.sp, fontWeight = FontWeight.Medium)
            Text(text = value, fontSize = 11.sp, color = Color.Gray)
        }
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(checkedThumbColor = Color.White, checkedTrackColor = Color(0xFF2E7D32))
        )
    }
}

@Composable
fun ActionButtonItem(label: String, icon: ImageVector, bgColor: Color, contentColor: Color = Color.Black, onClick: () -> Unit = {}) {
    Surface(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth().height(48.dp),
        shape = RoundedCornerShape(12.dp),
        color = bgColor
    ) {
        Row(
            modifier = Modifier.fillMaxSize(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Icon(icon, contentDescription = null, tint = contentColor, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.width(12.dp))
            Text(text = label, color = contentColor, fontWeight = FontWeight.Bold, fontSize = 14.sp)
        }
    }
}
