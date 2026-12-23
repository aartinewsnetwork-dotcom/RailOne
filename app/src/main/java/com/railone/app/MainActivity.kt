
package com.railone.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                RailOneApp()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RailOneApp() {
    var selectedTab by remember { mutableIntStateOf(0) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Rail One 🚆",
                        fontWeight = FontWeight.Bold
                    )
                }
            )
        },
        bottomBar = {
            NavigationBar {
                listOf("Home", "Search", "PNR", "Profile")
                    .forEachIndexed { index, item ->
                        NavigationBarItem(
                            selected = selectedTab == index,
                            onClick = { selectedTab = index },
                            icon = {
                                Text(
                                    when (index) {
                                        0 -> "🏠"
                                        1 -> "🔍"
                                        2 -> "🎫"
                                        else -> "👤"
                                    }
                                )
                            },
                            label = { Text(item) }
                        )
                    }
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            when (selectedTab) {
                0 -> HomeScreen(
                    onSearch = { selectedTab = 1 },
                    onPNR = { selectedTab = 2 }
                )
                1 -> SearchScreen()
                2 -> PNRScreen()
                3 -> ProfileScreen()
            }
        }
    }
}

@Composable
fun HomeScreen(
    onSearch: () -> Unit,
    onPNR: () -> Unit
) {
    Text(
        "नमस्ते यात्री! 👋",
        style = MaterialTheme.typography.headlineSmall,
        fontWeight = FontWeight.Bold
    )

    Spacer(Modifier.height(8.dp))
    Text("आपकी रेल यात्रा का साथी")
    Spacer(Modifier.height(20.dp))

    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(18.dp)) {
            Text(
                "अपनी ट्रेन खोजें 🚆",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(12.dp))
            Text("ट्रेन, स्टेशन और यात्रा की जानकारी")
            Spacer(Modifier.height(12.dp))
            Button(
                onClick = onSearch,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Train Search")
            }
        }
    }

    Spacer(Modifier.height(16.dp))

    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(18.dp)) {
            Text(
                "PNR Status 🎫",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(12.dp))
            Text("अपने टिकट का PNR स्टेटस देखें")
            Spacer(Modifier.height(12.dp))
            Button(
                onClick = onPNR,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Check PNR")
            }
        }
    }

    Spacer(Modifier.height(20.dp))

    Text(
        "Rail One की सुविधाएँ",
        style = MaterialTheme.typography.titleLarge,
        fontWeight = FontWeight.Bold
    )

    Spacer(Modifier.height(12.dp))

    listOf(
        "🚆 ट्रेन की जानकारी",
        "🎫 PNR स्टेटस",
        "📍 लाइव ट्रेन स्टेटस",
        "🧳 यात्रा की जानकारी",
        "👤 यात्री प्रोफाइल"
    ).forEach {
        Card(
            Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp)
        ) {
            Text(it, Modifier.padding(16.dp))
        }
    }
}

@Composable
fun SearchScreen() {
    var from by remember { mutableStateOf("") }
    var to by remember { mutableStateOf("") }

    Text(
        "Train Search",
        style = MaterialTheme.typography.headlineSmall,
        fontWeight = FontWeight.Bold
    )

    Spacer(Modifier.height(20.dp))

    OutlinedTextField(
        value = from,
        onValueChange = { from = it },
        label = { Text("From Station") },
        modifier = Modifier.fillMaxWidth()
    )

    Spacer(Modifier.height(12.dp))

    OutlinedTextField(
        value = to,
        onValueChange = { to = it },
        label = { Text("To Station") },
        modifier = Modifier.fillMaxWidth()
    )

    Spacer(Modifier.height(16.dp))

    Button(
        onClick = {},
        modifier = Modifier.fillMaxWidth()
    ) {
        Text("Search Train")
    }

    Text(
        "यह अभी Demo Search है।",
        Modifier.padding(top = 16.dp)
    )
}

@Composable
fun PNRScreen() {
    var pnr by remember { mutableStateOf("") }

    Text(
        "PNR Status",
        style = MaterialTheme.typography.headlineSmall,
        fontWeight = FontWeight.Bold
    )

    Spacer(Modifier.height(16.dp))

    OutlinedTextField(
        value = pnr,
        onValueChange = { pnr = it },
        label = { Text("Enter 10 Digit PNR") },
        modifier = Modifier.fillMaxWidth()
    )

    Spacer(Modifier.height(16.dp))

    Button(
        onClick = {},
        modifier = Modifier.fillMaxWidth()
    ) {
        Text("Check Status")
    }

    Text(
        "यह अभी Demo PNR सुविधा है।",
        Modifier.padding(top = 16.dp)
    )
}

@Composable
fun ProfileScreen() {
    Text(
        "My Profile 👤",
        style = MaterialTheme.typography.headlineSmall,
        fontWeight = FontWeight.Bold
    )

    Spacer(Modifier.height(20.dp))

    listOf(
        "My Trips",
        "Saved Passengers",
        "Settings",
        "Help & Support",
        "About Rail One"
    ).forEach {
        Card(
            Modifier
                .fillMaxWidth()
                .padding(vertical = 5.dp)
        ) {
            Text(it, Modifier.padding(18.dp))
        }
    }
}
