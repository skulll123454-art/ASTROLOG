package com.astronebula.astrolog

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Space = Color(0xFF080B18)
private val Panel = Color(0xFF141A2D)
private val Violet = Color(0xFF9B7BFF)
private val Muted = Color(0xFFAAB2CC)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { AstrologApp() }
    }
}

@Composable
fun AstrologApp() {
    var selectedTab by remember { mutableStateOf("Home") }
    var selectedVersion by remember { mutableStateOf("1.21.4") }
    val tabs = listOf("Home", "Versions", "Library", "Profile")

    MaterialTheme(colorScheme = darkColorScheme(
        background = Space, surface = Panel, primary = Violet,
        onBackground = Color.White, onSurface = Color.White
    )) {
        Scaffold(
            containerColor = Space,
            bottomBar = {
                NavigationBar(containerColor = Panel) {
                    val icons = listOf(Icons.Default.Home, Icons.Default.Tune, Icons.Default.Extension, Icons.Default.Person)
                    tabs.forEachIndexed { index, tab ->
                        NavigationBarItem(
                            selected = selectedTab == tab,
                            onClick = { selectedTab = tab },
                            icon = { Icon(icons[index], contentDescription = tab) },
                            label = { Text(tab) },
                            colors = NavigationBarItemDefaults.colors(selectedIconColor = Violet, indicatorColor = Color(0xFF30264F))
                        )
                    }
                }
            }
        ) { padding ->
            LazyColumn(
                modifier = Modifier.fillMaxSize().background(
                    Brush.verticalGradient(listOf(Color(0xFF17152F), Space, Space))
                ).padding(padding).padding(horizontal = 20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item {
                    Spacer(Modifier.height(18.dp))
                    Text("ASTROLOG", fontSize = 30.sp, fontWeight = FontWeight.Black, color = Color.White)
                    Text("YOUR JAVA UNIVERSE", fontSize = 11.sp, letterSpacing = 3.sp, color = Violet)
                }
                when (selectedTab) {
                    "Home" -> {
                        item {
                            Card(shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = Panel)) {
                                Column(Modifier.fillMaxWidth().padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                                    Text("WELCOME, EXPLORER", color = Muted, fontSize = 12.sp, letterSpacing = 2.sp)
                                    Text("Ready to play?", fontSize = 25.sp, fontWeight = FontWeight.Bold)
                                    Text("Your Minecraft Java launcher is taking shape.", color = Muted)
                                    Button(onClick = {}, modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(containerColor = Violet)) {
                                        Icon(Icons.Default.PlayArrow, null)
                                        Spacer(Modifier.width(8.dp))
                                        Text("PLAY  •  COMING SOON")
                                    }
                                }
                            }
                        }
                        item { SectionTitle("QUICK ACCESS") }
                        item { FeatureCard(Icons.Default.Extension, "Modrinth Library", "Mods, shaders & resource packs", "Integration coming next") }
                        item { FeatureCard(Icons.Default.Build, "Mod loaders", "Fabric • Forge • NeoForge", "Installer integration coming next") }
                        item { FeatureCard(Icons.Default.Group, "Collaborations", "Community projects and partners", "More details soon") }
                    }
                    "Versions" -> {
                        item { SectionTitle("GAME VERSION") }
                        item {
                            Card(colors = CardDefaults.cardColors(containerColor = Panel)) {
                                Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                                    Text("Selected version", color = Muted)
                                    listOf("1.21.4", "1.21.1", "1.20.1", "Latest release").forEach { version ->
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            RadioButton(selected = selectedVersion == version, onClick = { selectedVersion = version })
                                            Text(version)
                                        }
                                    }
                                    Text("Version selection is a UI preview; game downloading is not connected yet.", color = Muted, fontSize = 12.sp)
                                }
                            }
                        }
                    }
                    "Library" -> {
                        item { SectionTitle("YOUR MOD LIBRARY") }
                        item { FeatureCard(Icons.Default.Search, "Modrinth", "Search mods, shaders and resource packs", "API integration coming next") }
                    }
                    else -> {
                        item { SectionTitle("MICROSOFT ACCOUNT") }
                        item { FeatureCard(Icons.Default.AccountCircle, "Sign in", "Connect your Microsoft account", "Secure authentication is not connected yet") }
                    }
                }
                item {
                    Spacer(Modifier.height(8.dp))
                    Text("ASTROLOG • EARLY DEVELOPMENT", color = Muted, fontSize = 10.sp, letterSpacing = 1.5.sp)
                    Spacer(Modifier.height(18.dp))
                }
            }
        }
    }
}

@Composable
private fun SectionTitle(title: String) {
    Text(title, color = Violet, fontWeight = FontWeight.Bold, fontSize = 13.sp, letterSpacing = 2.sp)
}

@Composable
private fun FeatureCard(icon: androidx.compose.ui.graphics.vector.ImageVector, title: String, subtitle: String, status: String) {
    Card(shape = RoundedCornerShape(18.dp), colors = CardDefaults.cardColors(containerColor = Panel)) {
        Row(Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, null, tint = Violet, modifier = Modifier.size(30.dp))
            Spacer(Modifier.width(14.dp))
            Column(Modifier.weight(1f)) {
                Text(title, fontWeight = FontWeight.Bold)
                Text(subtitle, color = Muted, fontSize = 12.sp)
                Text(status, color = Violet, fontSize = 11.sp)
            }
            Icon(Icons.Default.ChevronRight, null, tint = Muted)
        }
    }
}
