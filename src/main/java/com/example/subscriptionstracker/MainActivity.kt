package com.example.subscriptionstracker


import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.credentials.CredentialManager
import androidx.credentials.GetCredentialRequest
import androidx.credentials.exceptions.GetCredentialException
import androidx.lifecycle.lifecycleScope
import com.example.subscriptionstracker.navigation.AppNavHost
import com.example.subscriptionstracker.ui.theme.SubscriptionsTrackerTheme
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)

        setContent {
            SubscriptionsTrackerTheme {
                AppNavHost()
            }
        }
    }

    // Call this function from your Login Screen inside AppNavHost
    fun launchGoogleSignIn() {
        val credentialManager = CredentialManager.create(this)

        // Replace with your actual Web Client ID from Google Cloud Console
        val googleIdOption = GetGoogleIdOption.Builder()
            .setFilterByAuthorizedAccounts(false)
            .setServerClientId("YOUR_WEB_CLIENT_ID_HERE.apps.\n" +
                    "subscriptions-tracker-ap-d9e21.com")
            .build()

        val request = GetCredentialRequest.Builder()
            .addCredentialOption(googleIdOption)
            .build()

        lifecycleScope.launch {
            try {
                val result = credentialManager.getCredential(
                    context = this@MainActivity,
                    request = request
                )
                // Successfully signed in!
                // You can now extract the ID Token: result.credential
                Log.d("Auth", "Success: ${result.credential}")

            } catch (e: GetCredentialException) {
                Log.e("Auth", "Error: ${e.message}")
            }
        }
    }
}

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
    SubscriptionsTrackerTheme {
        Greeting("Android")
    }
}