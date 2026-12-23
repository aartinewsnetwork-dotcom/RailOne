package com.railone.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Navy = Color(0xFF0B3D91)
private val Blue = Color(0xFF1769D2)
private val Pale = Color(0xFFF2F6FC)
private val Ink = Color(0xFF17243A)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { RailOneApp() }
    }
}

@Composable
fun RailOneApp() {
    var tab by remember { mutableStateOf("Home") }
    var from by remember { mutableStateOf("Patna Jn (PNBE)") }
    var to by remember { mutableStateOf("New Delhi (NDLS)") }
    var date by remember { mutableStateOf("23 Dec 2026") }
    var pnr by remember { mutableStateOf("") }
    var trainNo by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }

    MaterialTheme(colorScheme = lightColorScheme(primary = Navy, secondary = Blue, background = Pale)) {
        Scaffold(
            containerColor = Pale,
            bottomBar = {
                NavigationBar(containerColor = Color.White) {
                    val items = listOf(
                        Triple("Home", Icons.Default.Home, "होम"),
                        Triple("Trips", Icons.Default.ConfirmationNumber, "मेरी यात्रा"),
                        Triple("Status", Icons.Default.Train, "स्टेटस"),
                        Triple("Profile", Icons.Default.Person, "प्रोफाइल")
                    )
                    items.forEach { (key, icon, label) ->
                        NavigationBarItem(
                            selected = tab == key,
                            onClick = { tab = key; message = "" },
                            icon = { Icon(icon, contentDescription = label) },
                            label = { Text(label, fontSize = 11.sp) }
                        )
                    }
                }
            }
        ) { pad ->
            Column(Modifier.fillMaxSize().padding(pad)) {
                Header()
                when (tab) {
                    "Home" -> HomeScreen(
                        from, { from = it }, to, { to = it }, date, { date = it },
                        onSearch = { message = "डेमो: $from से $to के लिए ट्रेन खोज तैयार है। वास्तविक ट्रेन डेटा के लिए अधिकृत API जोड़ें।" },
                        onFeature = { tab = it }
                    )
                    "Trips" -> TripsScreen()
                    "Status" -> StatusScreen(pnr, { pnr = it }, trainNo, { trainNo = it },
                        onCheck = { message = "डेमो अनुरोध तैयार: ${if (pnr.isNotBlank()) "PNR $pnr" else "ट्रेन $trainNo"}। लाइव परिणाम के लिए रेलवे API आवश्यक है।" },
                        message = message)
                    else -> ProfileScreen()
                }
            }
        }
    }
}

@Composable
fun Header() {
    Row(
        Modifier.fillMaxWidth().background(Navy).padding(horizontal = 18.dp, vertical = 15.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(Modifier.size(42.dp).background(Color.White, RoundedCornerShape(14.dp)), contentAlignment = Alignment.Center) {
            Icon(Icons.Default.Train, contentDescription = null, tint = Navy, modifier = Modifier.size(27.dp))
        }
        Spacer(Modifier.width(11.dp))
        Column(Modifier.weight(1f)) {
            Text("RAIL ONE", color = Color.White, fontSize = 21.sp, fontWeight = FontWeight.ExtraBold, letterSpacing = 1.sp)
            Text("आपकी रेल यात्रा, अब आसान", color = Color(0xFFDCE9FF), fontSize = 11.sp)
        }
        IconButton(onClick = {}) { Icon(Icons.Default.NotificationsNone, contentDescription = "Notifications", tint = Color.White) }
    }
}

@Composable
fun HomeScreen(
    from: String, setFrom: (String) -> Unit, to: String, setTo: (String) -> Unit,
    date: String, setDate: (String) -> Unit, onSearch: () -> Unit, onFeature: (String) -> Unit
) {
    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        item {
            Text("नमस्ते! 👋", fontSize = 23.sp, fontWeight = FontWeight.Bold, color = Ink)
            Text("आज आपकी यात्रा कहाँ तक है?", color = Color.Gray, fontSize = 13.sp)
        }
        item {
            Card(shape = RoundedCornerShape(22.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Train, contentDescription = null, tint = Navy)
                        Spacer(Modifier.width(8.dp))
                        Text("ट्रेन टिकट खोजें", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Ink)
                    }
                    OutlinedTextField(value = from, onValueChange = setFrom, label = { Text("कहाँ से?") }, leadingIcon = { Icon(Icons.Default.RadioButtonChecked, null, tint = Blue) }, modifier = Modifier.fillMaxWidth(), singleLine = true)
                    OutlinedTextField(value = to, onValueChange = setTo, label = { Text("कहाँ तक?") }, leadingIcon = { Icon(Icons.Default.LocationOn, null, tint = Color(0xFFE05252)) }, modifier = Modifier.fillMaxWidth(), singleLine = true)
                    OutlinedTextField(value = date, onValueChange = setDate, label = { Text("यात्रा की तारीख") }, leadingIcon = { Icon(Icons.Default.CalendarMonth, null) }, modifier = Modifier.fillMaxWidth(), singleLine = true)
                    Button(onClick = onSearch, modifier = Modifier.fillMaxWidth().height(50.dp), shape = RoundedCornerShape(14.dp)) {
                        Icon(Icons.Default.Search, null); Spacer(Modifier.width(8.dp)); Text("ट्रेन खोजें", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
        item { Text("रेलवे सेवाएँ", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Ink) }
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    FeatureTile("PNR स्टेटस", "टिकट की स्थिति", Icons.Default.ConfirmationNumber, Modifier.weight(1f)) { onFeature("Status") }
                    FeatureTile("लाइव ट्रेन", "ट्रेन कहाँ है?", Icons.Default.Train, Modifier.weight(1f)) { onFeature("Status") }
                }
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    FeatureTile("सीट उपलब्धता", "क्लास और कोटा", Icons.Default.EventSeat, Modifier.weight(1f)) { onFeature("Trips") }
                    FeatureTile("टिकट", "बुकिंग और यात्रा", Icons.Default.BookOnline, Modifier.weight(1f)) { onFeature("Trips") }
                }
            }
        }
        item {
            Card(colors = CardDefaults.cardColors(containerColor = Color(0xFFE5F0FF)), shape = RoundedCornerShape(18.dp)) {
                Row(Modifier.padding(15.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Info, null, tint = Navy)
                    Spacer(Modifier.width(10.dp))
                    Text("यह डेमो प्रोटोटाइप है। लाइव रेलवे जानकारी और टिकट बुकिंग के लिए अधिकृत कनेक्शन आवश्यक है।", color = Navy, fontSize = 12.sp)
                }
            }
        }
    }
}

@Composable
fun FeatureTile(title: String, sub: String, icon: androidx.compose.ui.graphics.vector.ImageVector, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Card(modifier.clickable { onClick() }, shape = RoundedCornerShape(18.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
        Column(Modifier.fillMaxWidth().padding(14.dp), verticalArrangement = Arrangement.spacedBy(7.dp)) {
            Box(Modifier.size(39.dp).background(Color(0xFFEAF2FF), RoundedCornerShape(12.dp)), contentAlignment = Alignment.Center) {
                Icon(icon, null, tint = Navy)
            }
            Text(title, color = Ink, fontWeight = FontWeight.Bold, fontSize = 14.sp)
            Text(sub, color = Color.Gray, fontSize = 11.sp)
        }
    }
}

@Composable
fun TripsScreen() {
    Column(Modifier.fillMaxSize().padding(18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Text("मेरी यात्राएँ", fontSize = 23.sp, fontWeight = FontWeight.Bold, color = Ink)
        Card(colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(18.dp)) {
            Column(Modifier.padding(18.dp)) {
                Icon(Icons.Default.Luggage, null, tint = Navy, modifier = Modifier.size(34.dp))
                Spacer(Modifier.height(10.dp))
                Text("अभी कोई टिकट नहीं है", fontWeight = FontWeight.Bold, color = Ink)
                Text("आपकी बुक की गई यात्राएँ यहाँ दिखाई देंगी।", color = Color.Gray, fontSize = 13.sp)
            }
        }
        Text("डेमो विकल्प", fontWeight = FontWeight.Bold, color = Ink)
        listOf("बुकिंग हिस्ट्री", "कैंसिल टिकट", "रिफंड स्थिति", "सेव किए गए यात्री").forEach {
            Card(colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(13.dp)) {
                Row(Modifier.fillMaxWidth().padding(15.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.ChevronRight, null, tint = Blue)
                    Text(it, color = Ink)
                }
            }
        }
    }
}

@Composable
fun StatusScreen(pnr: String, setPnr: (String) -> Unit, trainNo: String, setTrainNo: (String) -> Unit, onCheck: () -> Unit, message: String) {
    Column(Modifier.fillMaxSize().padding(18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Text("स्टेटस और जानकारी", fontSize = 23.sp, fontWeight = FontWeight.Bold, color = Ink)
        Card(colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(20.dp)) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("PNR स्थिति जाँचें", fontWeight = FontWeight.Bold, fontSize = 17.sp, color = Ink)
                OutlinedTextField(pnr, setPnr, label = { Text("10 अंकों का PNR नंबर") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
                Button(onClick = onCheck, modifier = Modifier.fillMaxWidth(), enabled = pnr.isNotBlank()) { Text("PNR चेक करें") }
            }
        }
        Card(colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(20.dp)) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("लाइव ट्रेन स्टेटस", fontWeight = FontWeight.Bold, fontSize = 17.sp, color = Ink)
                OutlinedTextField(trainNo, setTrainNo, label = { Text("ट्रेन नंबर या नाम") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
                Button(onClick = onCheck, modifier = Modifier.fillMaxWidth(), enabled = trainNo.isNotBlank()) { Text("ट्रेन खोजें") }
            }
        }
        if (message.isNotBlank()) Text(message, color = Navy, fontSize = 13.sp)
    }
}

@Composable
fun ProfileScreen() {
    Column(Modifier.fillMaxSize().padding(18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Text("मेरा अकाउंट", fontSize = 23.sp, fontWeight = FontWeight.Bold, color = Ink)
        Card(colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(18.dp)) {
            Row(Modifier.fillMaxWidth().padding(18.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.AccountCircle, null, tint = Navy, modifier = Modifier.size(48.dp))
                Spacer(Modifier.width(12.dp))
                Column {
                    Text("Rail One यात्री", fontWeight = FontWeight.Bold, color = Ink)
                    Text("लॉगिन / रजिस्ट्रेशन डेमो", color = Color.Gray, fontSize = 12.sp)
                }
            }
        }
        listOf("यात्री विवरण", "भाषा: हिंदी", "सहायता और संपर्क", "नियम एवं शर्तें", "ऐप के बारे में").forEach {
            Card(colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(13.dp)) {
                Row(Modifier.fillMaxWidth().clickable {}.padding(15.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.ChevronRight, null, tint = Blue)
                    Text(it, color = Ink)
                }
            }
        }
    }
}
