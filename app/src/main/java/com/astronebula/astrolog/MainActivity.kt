package com.astronebula.astrolog

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.util.Random

private val Space = Color(0xFF090512)
private val Panel = Color(0xE61B102B)
private val Violet = Color(0xFFB36BFF)
private val Muted = Color(0xFFB8B0C9)
private val White = Color(0xFFF8F5FF)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { AstrologApp() }
    }
}

@Composable
fun AstrologApp() {
    val context = LocalContext.current
    val prefs = remember { context.getSharedPreferences("astrolog", 0) }
    var playerName by remember { mutableStateOf(prefs.getString("player_name", "ASTRO EXPLORER") ?: "ASTRO EXPLORER") }
    var accountType by remember { mutableStateOf(prefs.getString("account_type", "LOCAL") ?: "LOCAL") }
    var localName by remember { mutableStateOf(playerName) }
    var selectedVersion by remember { mutableStateOf("1.21.4") }
    var selectedTab by remember { mutableStateOf("Home") }
    var showAccountDialog by remember { mutableStateOf(false) }
    var showVersions by remember { mutableStateOf(false) }

    MaterialTheme(colorScheme = darkColorScheme(
        background = Space, surface = Panel, primary = Violet,
        onBackground = White, onSurface = White
    )) {
        Box(Modifier.fillMaxSize().background(Space)) {
            GalaxyBackground()
            Column(Modifier.fillMaxSize()) {
                Row(
                    Modifier.fillMaxWidth().padding(horizontal = 18.dp, vertical = 14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(Modifier.size(42.dp).clip(RoundedCornerShape(14.dp))
                        .background(Brush.linearGradient(listOf(Color(0xFF9C55FF), Color(0xFF49218A)))),
                        contentAlignment = Alignment.Center) {
                        Icon(Icons.Default.Public, null, tint = White, modifier = Modifier.size(25.dp))
                    }
                    Spacer(Modifier.width(10.dp))
                    Column(Modifier.weight(1f)) {
                        Text("ASTROLOG", color = White, fontSize = 19.sp, fontWeight = FontWeight.Black, letterSpacing = 1.2.sp)
                        Text("YOUR JAVA UNIVERSE", color = Muted, fontSize = 8.sp, letterSpacing = 2.sp)
                    }
                    Row(
                        Modifier.clip(RoundedCornerShape(30.dp)).background(Color(0xCC24163B))
                            .clickable { localName = playerName; showAccountDialog = true }
                            .padding(horizontal = 11.dp, vertical = 9.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.AccountCircle, null, tint = Violet, modifier = Modifier.size(21.dp))
                        Spacer(Modifier.width(6.dp))
                        Column {
                            Text(if (playerName.length > 9) playerName.take(9) + "…" else playerName, color = White, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                            Text(accountType, color = Violet, fontSize = 8.sp)
                        }
                    }
                }

                Row(Modifier.fillMaxWidth().padding(horizontal = 14.dp), horizontalArrangement = Arrangement.spacedBy(7.dp)) {
                    listOf("Home", "Mods", "Cherry", "Controls", "Settings").forEach { tab ->
                        val active = selectedTab == tab
                        Column(
                            Modifier.weight(1f).clip(RoundedCornerShape(13.dp))
                                .background(if (active) Color(0xFF713BC1) else Color(0xB51B102B))
                                .clickable { selectedTab = tab }.padding(vertical = 10.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Icon(
                                when (tab) {
                                    "Home" -> Icons.Default.Home
                                    "Mods" -> Icons.Default.Extension
                                    "Cherry" -> Icons.Default.Groups
                                    "Controls" -> Icons.Default.Gamepad
                                    else -> Icons.Default.Settings
                                }, null, tint = if (active) White else Muted, modifier = Modifier.size(17.dp)
                            )
                            Spacer(Modifier.height(3.dp))
                            Text(tab, color = if (active) White else Muted, fontSize = 9.sp, fontWeight = FontWeight.SemiBold)
                        }
                    }
                }

                when (selectedTab) {
                    "Home" -> Column(
                        Modifier.weight(1f).fillMaxWidth().verticalScroll(rememberScrollState()).padding(horizontal = 16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Spacer(Modifier.height(19.dp))
                        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                            Column(Modifier.weight(1f)) {
                                Text("WELCOME BACK,", color = Muted, fontSize = 9.sp, letterSpacing = 2.sp)
                                Text(playerName, color = White, fontSize = 21.sp, fontWeight = FontWeight.Black)
                            }
                            Surface(color = Color(0x442FBA83), shape = RoundedCornerShape(30.dp)) {
                                Row(Modifier.padding(horizontal = 10.dp, vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                                    Box(Modifier.size(6.dp).clip(CircleShape).background(Color(0xFF5BE0A0)))
                                    Spacer(Modifier.width(6.dp))
                                    Text("READY TO PLAY", color = Color(0xFF8FFFC1), fontSize = 8.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                        Spacer(Modifier.height(13.dp))
                        Card(
                            Modifier.fillMaxWidth().height(300.dp),
                            shape = RoundedCornerShape(26.dp),
                            colors = CardDefaults.cardColors(containerColor = Color(0xD51B1030))
                        ) {
                            Box(Modifier.fillMaxSize().background(
                                Brush.linearGradient(listOf(Color(0xFF482078), Color(0xFF21123C), Color(0xFF120B22)))
                            )) {
                                Canvas(Modifier.fillMaxSize()) {
                                    drawCircle(Color(0x554F2B91), size.width * 0.43f, Offset(size.width * 0.52f, size.height * 0.49f))
                                    drawCircle(Color(0x337E4BCC), size.width * 0.31f, Offset(size.width * 0.52f, size.height * 0.49f))
                                }
                                PixelPlayer(Modifier.fillMaxWidth().height(220.dp).align(Alignment.Center))
                                Column(Modifier.align(Alignment.TopCenter).padding(top = 17.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                                    Text("EXPLORE WITHOUT LIMITS", color = Color(0xFFD9B9FF), fontSize = 9.sp, letterSpacing = 2.sp, fontWeight = FontWeight.Bold)
                                    Text("MINECRAFT JAVA", color = White, fontSize = 18.sp, fontWeight = FontWeight.Black, letterSpacing = 1.sp)
                                }
                                Column(Modifier.align(Alignment.BottomCenter).padding(bottom = 15.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                                    Button(
                                        onClick = { Toast.makeText(context, "Game engine connection is still in progress. This design preview does not launch Minecraft yet.", Toast.LENGTH_LONG).show() },
                                        modifier = Modifier.width(220.dp).height(52.dp),
                                        shape = RoundedCornerShape(16.dp),
                                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFB56CFF), contentColor = White)
                                    ) {
                                        Icon(Icons.Default.PlayArrow, null, modifier = Modifier.size(24.dp))
                                        Spacer(Modifier.width(8.dp))
                                        Text("PLAY NOW", fontSize = 16.sp, fontWeight = FontWeight.Black, letterSpacing = 1.5.sp)
                                    }
                                }
                            }
                        }
                        Spacer(Modifier.height(13.dp))
                        Card(
                            Modifier.fillMaxWidth().clickable { showVersions = true },
                            shape = RoundedCornerShape(18.dp),
                            colors = CardDefaults.cardColors(containerColor = Color(0xE61D1430))
                        ) {
                            Row(Modifier.fillMaxWidth().padding(15.dp), verticalAlignment = Alignment.CenterVertically) {
                                Box(Modifier.size(40.dp).clip(RoundedCornerShape(12.dp)).background(Color(0xFF39205D)), contentAlignment = Alignment.Center) {
                                    Icon(Icons.Default.Layers, null, tint = Violet)
                                }
                                Spacer(Modifier.width(11.dp))
                                Column(Modifier.weight(1f)) {
                                    Text("GAME VERSION", color = Muted, fontSize = 8.sp, letterSpacing = 1.5.sp)
                                    Text("Minecraft Java $selectedVersion", color = White, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                                }
                                Icon(Icons.Default.ExpandMore, null, tint = Violet)
                            }
                        }
                        DropdownMenu(expanded = showVersions, onDismissRequest = { showVersions = false }) {
                            listOf("1.21.4", "1.21.1", "1.20.1", "1.19.4", "1.18.2", "1.16.5", "1.12.2", "1.8.9").forEach {
                                DropdownMenuItem(text = { Text("Java $it") }, onClick = { selectedVersion = it; showVersions = false })
                            }
                        }
                        Spacer(Modifier.height(13.dp))
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            QuickTile("MODS & SHADERS", "Modrinth library", Icons.Default.Extension, Modifier.weight(1f)) { selectedTab = "Mods" }
                            QuickTile("CONTROL EDITOR", "Touch layout", Icons.Default.Gamepad, Modifier.weight(1f)) { selectedTab = "Controls" }
                        }
                        Spacer(Modifier.height(12.dp))
                        Card(
                            Modifier.fillMaxWidth().clickable { selectedTab = "Cherry" },
                            shape = RoundedCornerShape(18.dp),
                            colors = CardDefaults.cardColors(containerColor = Color(0xE61D1430))
                        ) {
                            Row(Modifier.padding(15.dp), verticalAlignment = Alignment.CenterVertically) {
                                Box(Modifier.size(42.dp).clip(RoundedCornerShape(13.dp)).background(Color(0xFF4B214F)), contentAlignment = Alignment.Center) {
                                    Icon(Icons.Default.Groups, null, tint = Color(0xFFFFA6D9), modifier = Modifier.size(24.dp))
                                }
                                Spacer(Modifier.width(11.dp))
                                Column(Modifier.weight(1f)) {
                                    Text("CHERRY MC PARTNER SERVER", color = White, fontWeight = FontWeight.Bold, fontSize = 11.sp)
                                    Text("Lifestyle SMP  •  cherrymc.online", color = Muted, fontSize = 10.sp)
                                }
                                Icon(Icons.Default.ChevronRight, null, tint = Violet)
                            }
                        }
                        Spacer(Modifier.height(20.dp))
                        Text("ASTROLOG  •  BUILT FOR YOUR ADVENTURE", color = Muted, fontSize = 8.sp, letterSpacing = 1.2.sp)
                        Spacer(Modifier.height(18.dp))
                    }
                    "Mods" -> Column(Modifier.weight(1f).fillMaxWidth().verticalScroll(rememberScrollState()).padding(18.dp)) {
                        Text("MODRINTH", color = White, fontSize = 24.sp, fontWeight = FontWeight.Black)
                        Text("Your Minecraft customization hub", color = Muted, fontSize = 11.sp)
                        Spacer(Modifier.height(18.dp))
                        listOf(
                            Triple("MODS", "Gameplay, performance and utility mods", "https://modrinth.com/mods"),
                            Triple("SHADERS", "Lighting and visual enhancements", "https://modrinth.com/shaders"),
                            Triple("RESOURCE PACKS", "Textures, sounds and UI packs", "https://modrinth.com/resourcepacks"),
                            Triple("MODPACKS", "Curated Minecraft experiences", "https://modrinth.com/modpacks")
                        ).forEach { item ->
                            Card(Modifier.fillMaxWidth().padding(bottom = 10.dp).clickable { openLink(context, item.third) }, shape = RoundedCornerShape(18.dp), colors = CardDefaults.cardColors(containerColor = Panel)) {
                                Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.Extension, null, tint = Violet, modifier = Modifier.size(27.dp))
                                    Spacer(Modifier.width(12.dp))
                                    Column(Modifier.weight(1f)) {
                                        Text(item.first, color = White, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                                        Text(item.second, color = Muted, fontSize = 10.sp)
                                    }
                                    Icon(Icons.Default.ChevronRight, null, tint = Muted)
                                }
                            }
                        }
                        Text("Modrinth browsing is available; direct in-game installation and profile syncing still need engine integration.", color = Muted, fontSize = 10.sp)
                    }
                    "Cherry" -> CherryMcPage()
                    "Controls" -> ControlEditor()
                    else -> Column(Modifier.weight(1f).fillMaxWidth().padding(20.dp)) {
                        Text("SETTINGS", color = White, fontSize = 24.sp, fontWeight = FontWeight.Black)
                        Spacer(Modifier.height(12.dp))
                        Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(18.dp)) {
                            Column(Modifier.padding(16.dp)) {
                                Text("ACCOUNT", color = Violet, fontWeight = FontWeight.Bold)
                                Text("$playerName  •  $accountType", color = White, fontSize = 13.sp)
                                TextButton(onClick = { localName = playerName; showAccountDialog = true }) { Text("MANAGE ACCOUNT") }
                            }
                        }
                        Spacer(Modifier.height(10.dp))
                        Text("Purple galaxy theme • Android phone layout", color = Muted, fontSize = 11.sp)
                        Text("Microsoft authentication, Java runtime settings and game controls will be connected to the engine in the integration stage.", color = Muted, fontSize = 10.sp)
                    }
                }
            }
        }
    }

    if (showAccountDialog) {
        AlertDialog(
            onDismissRequest = { showAccountDialog = false },
            title = { Text("ASTROLOG ACCOUNT") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("Use a local profile for this design preview.", color = Muted, fontSize = 12.sp)
                    OutlinedTextField(value = localName, onValueChange = { localName = it }, label = { Text("Player name") }, singleLine = true)
                    Text("Microsoft sign-in will be connected through the official Minecraft authentication flow.", color = Muted, fontSize = 11.sp)
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    val clean = localName.trim().ifBlank { "ASTRO EXPLORER" }
                    playerName = clean
                    accountType = "LOCAL"
                    prefs.edit().putString("player_name", clean).putString("account_type", "LOCAL").apply()
                    showAccountDialog = false
                }) { Text("SAVE PROFILE") }
            },
            dismissButton = { TextButton(onClick = { showAccountDialog = false }) { Text("CLOSE") } }
        )
    }
}

@Composable
private fun QuickTile(title: String, subtitle: String, icon: androidx.compose.ui.graphics.vector.ImageVector, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Card(modifier.clickable(onClick = onClick), shape = RoundedCornerShape(17.dp), colors = CardDefaults.cardColors(containerColor = Color(0xE61D1430))) {
        Row(Modifier.fillMaxWidth().padding(13.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, null, tint = Violet, modifier = Modifier.size(25.dp))
            Spacer(Modifier.width(8.dp))
            Column {
                Text(title, color = White, fontWeight = FontWeight.Bold, fontSize = 9.sp)
                Text(subtitle, color = Muted, fontSize = 9.sp)
            }
        }
    }
}

private fun openLink(context: android.content.Context, url: String) {
    try { context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url))) }
    catch (_: Exception) { Toast.makeText(context, "Unable to open website", Toast.LENGTH_SHORT).show() }
}

@Composable
private fun GalaxyBackground() {
    Canvas(Modifier.fillMaxSize()) {
        drawRect(brush = Brush.verticalGradient(listOf(Color(0xFF32105A), Color(0xFF160B2C), Color(0xFF080510))))
        drawCircle(Color(0x664F238A), radius = size.width * 0.65f, center = Offset(size.width * 0.2f, size.height * 0.38f))
        drawCircle(Color(0x443E1A70), radius = size.width * 0.48f, center = Offset(size.width * 0.9f, size.height * 0.72f))
        val random = Random(2026)
        repeat(180) {
            val x = random.nextFloat() * size.width
            val y = random.nextFloat() * size.height
            val r = random.nextFloat() * 1.5f + 0.3f
            drawCircle(Color.White.copy(alpha = random.nextFloat() * 0.55f + 0.12f), r, Offset(x, y))
        }
    }
}

@Composable
private fun PixelPlayer(modifier: Modifier = Modifier) {
    Canvas(modifier) {
        val unit = size.minDimension / 18f
        val cx = size.width / 2f
        fun block(x: Float, y: Float, w: Float, h: Float, color: Color) {
            drawRect(color, Offset(cx + x * unit, size.height * 0.05f + y * unit), androidx.compose.ui.geometry.Size(w * unit, h * unit))
        }
        // Hair and head
        block(-3f, 1f, 6f, 1.2f, Color(0xFF382318))
        block(-3.3f, 2f, 6.6f, 4.2f, Color(0xFFB87954))
        block(-3.3f, 2f, 1f, 2f, Color(0xFF493023))
        block(2.3f, 2f, 1f, 2f, Color(0xFF493023))
        block(-2.1f, 3.5f, 1.1f, 0.55f, Color(0xFFE8E7E8))
        block(1f, 3.5f, 1.1f, 0.55f, Color(0xFFE8E7E8))
        block(-1.75f, 3.55f, 0.5f, 0.5f, Color(0xFF5146A5))
        block(1.35f, 3.55f, 0.5f, 0.5f, Color(0xFF5146A5))
        block(-0.7f, 5f, 1.5f, 0.7f, Color(0xFF70412F))
        // Torso and arms
        block(-3.7f, 6.3f, 7.4f, 5.4f, Color(0xFF08A5A5))
        block(-4.7f, 6.5f, 1.2f, 5.2f, Color(0xFFB87954))
        block(3.5f, 6.5f, 1.2f, 5.2f, Color(0xFFB87954))
        block(-3.7f, 11.7f, 3.6f, 5f, Color(0xFF45358E))
        block(0f, 11.7f, 3.7f, 5f, Color(0xFF45358E))
        block(-3.7f, 16.7f, 3.6f, 0.8f, Color(0xFF777783))
        block(0f, 16.7f, 3.7f, 0.8f, Color(0xFF777783))
    }
}

@Composable
private fun InstanceCard(title: String, subtitle: String, modifier: Modifier = Modifier) {
    Card(modifier, shape = RoundedCornerShape(17.dp), colors = CardDefaults.cardColors(containerColor = Panel)) {
        Row(Modifier.fillMaxWidth().padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.Inventory2, null, tint = Violet, modifier = Modifier.size(24.dp))
            Spacer(Modifier.width(8.dp))
            Column {
                Text(title, fontWeight = FontWeight.Bold, fontSize = 11.sp)
                Text(subtitle, color = Muted, fontSize = 9.sp)
            }
        }
    }
}


@Composable
private fun CherryMcPage() {
    val context = LocalContext.current
    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(top = 28.dp, bottom = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(Icons.Default.Groups, null, tint = Violet, modifier = Modifier.size(58.dp))
        Spacer(Modifier.height(12.dp))
        Text("CHERRY MC", color = White, fontSize = 25.sp, fontWeight = FontWeight.Black)
        Text("ASTROLOG × CHERRY MC", color = Violet, fontSize = 10.sp, letterSpacing = 2.sp)
        Spacer(Modifier.height(22.dp))
        Card(Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(22.dp)) {
            Column(Modifier.padding(20.dp)) {
                Text("LIFESTYLE SMP", color = White, fontWeight = FontWeight.Bold, fontSize = 17.sp)
                Spacer(Modifier.height(8.dp))
                Text("Join the CherryMC community and explore its lifestyle survival multiplayer world.", color = Muted, fontSize = 13.sp)
                Spacer(Modifier.height(18.dp))
                Text("JAVA SERVER ADDRESS", color = Violet, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(6.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("cherrymc.online", color = White, fontSize = 16.sp, modifier = Modifier.weight(1f))
                    Button(onClick = {
                        val clipboard = context.getSystemService(android.content.Context.CLIPBOARD_SERVICE) as android.content.ClipboardManager
                        clipboard.setPrimaryClip(android.content.ClipData.newPlainText("CherryMC IP", "cherrymc.online"))
                        Toast.makeText(context, "IP copied", Toast.LENGTH_SHORT).show()
                    }, colors = ButtonDefaults.buttonColors(containerColor = Violet)) { Text("COPY") }
                }
                Spacer(Modifier.height(10.dp))
                Text("Server details are shown here inside ASTROLOG. No external page is opened.", color = Muted, fontSize = 10.sp)
            }
        }
    }
}

@Composable
private fun ControlEditor() {
    var buttonScale by remember { mutableFloatStateOf(1f) }
    var opacity by remember { mutableFloatStateOf(0.85f) }
    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(top = 24.dp, bottom = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("CONTROL LAYOUT", color = White, fontSize = 22.sp, fontWeight = FontWeight.Black)
        Text("Preview and customize your touch-control style", color = Muted, fontSize = 11.sp)
        Spacer(Modifier.height(20.dp))
        Card(Modifier.fillMaxWidth().height(230.dp), colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(20.dp)) {
            Box(Modifier.fillMaxSize().padding(16.dp)) {
                Column(Modifier.align(Alignment.BottomStart), horizontalAlignment = Alignment.CenterHorizontally) {
                    Box(Modifier.size((76 * buttonScale).dp).clip(CircleShape).background(Violet.copy(alpha = opacity)), contentAlignment = Alignment.Center) {
                        Icon(Icons.Default.Gamepad, null, tint = White, modifier = Modifier.size(34.dp))
                    }
                    Text("MOVE", color = Muted, fontSize = 9.sp)
                }
                Column(Modifier.align(Alignment.BottomEnd), horizontalAlignment = Alignment.CenterHorizontally) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(Modifier.size((48 * buttonScale).dp).clip(CircleShape).background(Violet.copy(alpha = opacity)), contentAlignment = Alignment.Center) { Text("B", color = White) }
                        Spacer(Modifier.width(7.dp))
                        Box(Modifier.size((62 * buttonScale).dp).clip(CircleShape).background(Violet.copy(alpha = opacity)), contentAlignment = Alignment.Center) { Text("A", color = White) }
                    }
                    Text("JUMP  •  ACTION", color = Muted, fontSize = 9.sp)
                }
            }
        }
        Spacer(Modifier.height(22.dp))
        Text("BUTTON SIZE", color = White, fontWeight = FontWeight.Bold, modifier = Modifier.fillMaxWidth())
        Slider(value = buttonScale, onValueChange = { buttonScale = it }, valueRange = 0.7f..1.3f, colors = SliderDefaults.colors(thumbColor = Violet, activeTrackColor = Violet))
        Text("BUTTON OPACITY", color = White, fontWeight = FontWeight.Bold, modifier = Modifier.fillMaxWidth())
        Slider(value = opacity, onValueChange = { opacity = it }, valueRange = 0.25f..1f, colors = SliderDefaults.colors(thumbColor = Violet, activeTrackColor = Violet))
        Text("This is a visual layout preview. Live in-game control mapping will be connected with the Minecraft runtime.", color = Muted, fontSize = 10.sp)
    }
}
