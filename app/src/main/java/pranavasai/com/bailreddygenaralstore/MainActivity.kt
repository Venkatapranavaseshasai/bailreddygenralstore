package pranavasai.com.bailreddygenaralstore

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.PreviewScreenSizes
import pranavasai.com.bailreddygenaralstore.ui.screens.admin.AdminMainContent
import pranavasai.com.bailreddygenaralstore.ui.screens.auth.LoginScreen
import pranavasai.com.bailreddygenaralstore.ui.screens.auth.RegistrationScreen
import pranavasai.com.bailreddygenaralstore.ui.screens.auth.SplashScreen
import pranavasai.com.bailreddygenaralstore.ui.screens.user.MainContent
import pranavasai.com.bailreddygenaralstore.ui.theme.BailreddygenaralstoreTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BailreddygenaralstoreTheme {
                BailreddygenaralstoreApp()
            }
        }
    }
}

@PreviewScreenSizes
@Composable
fun BailreddygenaralstoreApp() {
    var showSplash by rememberSaveable { mutableStateOf(true) }
    var isLoggedIn by rememberSaveable { mutableStateOf(false) }
    var isRegistering by rememberSaveable { mutableStateOf(false) }
    var isAdmin by rememberSaveable { mutableStateOf(false) } // State to toggle between User and Admin for demo

    if (showSplash) {
        SplashScreen(onTimeout = { showSplash = false })
    } else if (!isLoggedIn) {
        if (isRegistering) {
            RegistrationScreen(
                onBackToLogin = { isRegistering = false },
                onRegisterSuccess = { isLoggedIn = true }
            )
        } else {
            LoginScreen(
                onLoginSuccess = { isLoggedIn = true },
                onRegisterClick = { isRegistering = true },
                onAdminToggle = { isAdmin = !isAdmin } // Hidden toggle for testing
            )
        }
    } else {
        if (isAdmin) {
            AdminMainContent()
        } else {
            MainContent()
        }
    }
}
