package pranavasai.com.bailreddygenaralstore.ui.components

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import pranavasai.com.bailreddygenaralstore.ui.theme.BailreddygenaralstoreTheme

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    BailreddygenaralstoreTheme {
        Greeting("Android")
    }
}
