package com.sarecm.sports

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

private val Teal = Color(0xFF079B80)
private val Dark = Color(0xFF092235)
private val Pale = Color(0xFFF2F7F6)
private val Orange = Color(0xFFFF8A26)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { SarecmApp() }
    }
}

@Composable
fun SarecmApp() {
    var tab by remember { mutableStateOf("Home") }
    MaterialTheme(colorScheme = lightColorScheme(primary = Teal, secondary = Orange, background = Pale)) {
        Scaffold(
            bottomBar = {
                NavigationBar(containerColor = Color.White) {
                    listOf("Home", "Cricket", "Badminton", "Players").forEach { item ->
                        NavigationBarItem(
                            selected = tab == item,
                            onClick = { tab = item },
                            icon = {
                                Icon(when(item) {
                                    "Home" -> Icons.Default.Home
                                    "Cricket" -> Icons.Default.SportsCricket
                                    "Badminton" -> Icons.Default.SportsTennis
                                    else -> Icons.Default.People
                                }, contentDescription = item)
                            },
                            label = { Text(item) }
                        )
                    }
                }
            },
            containerColor = Pale
        ) { padding ->
            Column(Modifier.fillMaxSize().padding(padding)) {
                when(tab) {
                    "Home" -> HomeScreen(
                        onCricket = { tab = "Cricket" },
                        onBadminton = { tab = "Badminton" }
                    )
                    "Cricket" -> CricketScreen()
                    "Badminton" -> BadmintonScreen()
                    else -> PlayersScreen()
                }
            }
        }
    }
}

@Composable
fun Header(title: String, subtitle: String = "SAMRAT ASHOK RAJKIYA ENGINEERING COLLEGE • MIRZAPUR") {
    Column(Modifier.fillMaxWidth().background(Teal).padding(horizontal = 20.dp, vertical = 22.dp)) {
        Text("SARECM SPORTS", color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
        Spacer(Modifier.height(8.dp))
        Text(title, color = Color.White, fontSize = 27.sp, fontWeight = FontWeight.ExtraBold)
        Text(subtitle, color = Color.White.copy(alpha = .86f), fontSize = 10.sp)
    }
}

@Composable
fun HomeScreen(onCricket: () -> Unit, onBadminton: () -> Unit) {
    LazyColumn {
        item { Header("Campus sports hub") }
        item {
            Column(Modifier.padding(16.dp)) {
                Text("WELCOME TO SARECM", color = Teal, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
                Text("Play. Compete. Represent.", fontSize = 23.sp, fontWeight = FontWeight.ExtraBold, color = Dark)
                Spacer(Modifier.height(16.dp))
                Card(colors = CardDefaults.cardColors(containerColor = Dark), shape = RoundedCornerShape(20.dp)) {
                    Column(Modifier.padding(18.dp)) {
                        Text("FEATURED MATCH", color = Color(0xFF64DCC3), fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(8.dp))
                        Text("SARECM XI  vs  COLLEGE XI", color = Color.White, fontSize = 19.sp, fontWeight = FontWeight.Bold)
                        Text("Your campus. Your game. Your scoreboard.", color = Color.White.copy(.75f))
                        Spacer(Modifier.height(12.dp))
                        Text("DEMO MATCH • SAMPLE DATA", color = Orange, fontWeight = FontWeight.Bold, fontSize = 11.sp)
                    }
                }
                Spacer(Modifier.height(18.dp))
                Text("SPORTS", fontWeight = FontWeight.ExtraBold, fontSize = 18.sp, color = Dark)
                Spacer(Modifier.height(10.dp))
                SportTile("🏏", "CRICKET", "Live scoring • Overs • Scorecard", onCricket)
                SportTile("🏸", "BADMINTON", "Rally scoring • Sets • Match result", onBadminton)
                Spacer(Modifier.height(8.dp))
                Text("QUICK ACCESS", fontWeight = FontWeight.Bold, color = Dark)
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    SmallTile("Players", "Profiles & stats", Modifier.weight(1f))
                    SmallTile("Reports", "Match summaries", Modifier.weight(1f))
                }
            }
        }
    }
}

@Composable
fun SportTile(emoji: String, title: String, desc: String, click: () -> Unit) {
    Card(Modifier.fillMaxWidth().padding(vertical = 6.dp).clickable { click() },
        colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(16.dp)) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Text(emoji, fontSize = 30.sp)
            Spacer(Modifier.width(14.dp))
            Column(Modifier.weight(1f)) {
                Text(title, fontWeight = FontWeight.ExtraBold, color = Dark)
                Text(desc, fontSize = 12.sp, color = Color.Gray)
            }
            Icon(Icons.Default.ChevronRight, null, tint = Teal)
        }
    }
}
@Composable
fun SmallTile(title: String, sub: String, modifier: Modifier = Modifier) {
    Card(modifier, colors = CardDefaults.cardColors(containerColor = Color.White)) {
        Column(Modifier.padding(14.dp)) {
            Text(title, fontWeight = FontWeight.Bold, color = Dark)
            Text(sub, fontSize = 11.sp, color = Color.Gray)
        }
    }
}

@Composable
fun CricketScreen() {
    var runs by remember { mutableIntStateOf(0) }
    var wickets by remember { mutableIntStateOf(0) }
    var balls by remember { mutableIntStateOf(0) }
    var history by remember { mutableStateOf(listOf<String>()) }
    val overs = "${balls / 6}.${balls % 6}"
    fun addRun(n: Int) {
        runs += n; balls += 1; history = (history + n.toString()).takeLast(12)
    }
    LazyColumn {
        item { Header("Cricket live scorer", "BALL-BY-BALL MATCH CENTRE") }
        item {
            Column(Modifier.padding(16.dp)) {
                Card(colors = CardDefaults.cardColors(containerColor = Dark), shape = RoundedCornerShape(20.dp)) {
                    Column(Modifier.fillMaxWidth().padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("SARECM XI", color = Color.White.copy(.75f), fontWeight = FontWeight.Bold)
                        Text("$runs/$wickets", color = Color.White, fontSize = 48.sp, fontWeight = FontWeight.ExtraBold)
                        Text("OVERS  $overs     RUN RATE  ${if (balls == 0) "0.00" else "%.2f".format(runs * 6f / balls)}",
                            color = Color(0xFF64DCC3), fontWeight = FontWeight.Bold)
                    }
                }
                Spacer(Modifier.height(16.dp))
                Text("ADD BALL", fontWeight = FontWeight.ExtraBold, color = Dark)
                val buttons = listOf("0", "1", "2", "3", "4", "6")
                buttons.chunked(3).forEach { line ->
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                        line.forEach { value ->
                            Button(onClick = { addRun(value.toInt()) }, modifier = Modifier.weight(1f),
                                colors = ButtonDefaults.buttonColors(containerColor = if(value == "4" || value == "6") Teal else Dark)) {
                                Text(value, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedButton(onClick = { balls++; wickets = (wickets + 1).coerceAtMost(10); history = (history + "W").takeLast(12) }, modifier = Modifier.weight(1f)) { Text("WICKET") }
                    OutlinedButton(onClick = { balls++; history = (history + "WD").takeLast(12) }, modifier = Modifier.weight(1f)) { Text("WIDE") }
                    OutlinedButton(onClick = { runs = 0; wickets = 0; balls = 0; history = emptyList() }, modifier = Modifier.weight(1f)) { Text("RESET") }
                }
                Spacer(Modifier.height(18.dp))
                Text("RECENT BALLS", fontWeight = FontWeight.Bold, color = Dark)
                Text(if (history.isEmpty()) "No balls recorded yet" else history.joinToString("  •  "), color = Teal, fontSize = 18.sp)
                Text("Prototype scorer: extras and strike rotation can be expanded in the next version.", fontSize = 12.sp, color = Color.Gray)
            }
        }
    }
}

@Composable
fun BadmintonScreen() {
    var a by remember { mutableIntStateOf(0) }
    var b by remember { mutableIntStateOf(0) }
    var setsA by remember { mutableIntStateOf(0) }
    var setsB by remember { mutableIntStateOf(0) }
    var log by remember { mutableStateOf(listOf<String>()) }
    fun point(first: Boolean) {
        if (first) a++ else b++
        log = (log + if(first) "SARECM point" else "Opponent point").takeLast(8)
    }
    LazyColumn {
        item { Header("Badminton scorer", "RALLY-BY-RALLY • BEST OF 3 GAMES") }
        item {
            Column(Modifier.padding(16.dp)) {
                Card(colors = CardDefaults.cardColors(containerColor = Dark), shape = RoundedCornerShape(20.dp)) {
                    Column(Modifier.fillMaxWidth().padding(18.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("SARECM", color = Color(0xFF64DCC3), fontWeight = FontWeight.Bold)
                        Text("$a  —  $b", color = Color.White, fontSize = 48.sp, fontWeight = FontWeight.ExtraBold)
                        Text("GAMES  $setsA - $setsB", color = Color.White)
                    }
                }
                Spacer(Modifier.height(16.dp))
                Text("AWARD RALLY POINT", fontWeight = FontWeight.ExtraBold, color = Dark)
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Button(onClick = { point(true) }, modifier = Modifier.weight(1f)) { Text("SARECM +1") }
                    Button(onClick = { point(false) }, modifier = Modifier.weight(1f), colors = ButtonDefaults.buttonColors(containerColor = Orange)) { Text("OPPONENT +1") }
                }
                Spacer(Modifier.height(10.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedButton(onClick = {
                        if ((a >= 21 || b >= 21) && kotlin.math.abs(a-b) >= 2) {
                            if (a > b) setsA++ else setsB++
                            a = 0; b = 0
                        }
                    }, modifier = Modifier.weight(1f)) { Text("COMPLETE GAME") }
                    OutlinedButton(onClick = { a=0; b=0; setsA=0; setsB=0; log= emptyList() }, modifier = Modifier.weight(1f)) { Text("RESET") }
                }
                Spacer(Modifier.height(14.dp))
                Text("RECENT RALLIES", fontWeight = FontWeight.Bold, color = Dark)
                log.forEach { Text("• $it", color = Color.Gray, fontSize = 13.sp) }
                Text("Standard 21-point game; win by 2, cap at 30. Match officials should verify the score before confirming results.",
                    fontSize = 12.sp, color = Color.Gray)
            }
        }
    }
}

@Composable
fun PlayersScreen() {
    LazyColumn {
        item { Header("Player profiles", "SARECM SPORTS DIRECTORY") }
        item {
            Column(Modifier.padding(16.dp)) {
                Text("PLAYER CARDS", fontWeight = FontWeight.ExtraBold, color = Dark)
                listOf("Player One" to "Cricket • All-rounder", "Player Two" to "Badminton • Singles", "Player Three" to "Cricket • Batter").forEachIndexed { i, p ->
                    Card(Modifier.fillMaxWidth().padding(vertical = 6.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
                        Row(Modifier.padding(15.dp), verticalAlignment = Alignment.CenterVertically) {
                            Surface(shape = RoundedCornerShape(50), color = Teal.copy(.12f), modifier = Modifier.size(46.dp)) {
                                Box(contentAlignment = Alignment.Center) { Text(p.first.take(1), color = Teal, fontWeight = FontWeight.ExtraBold, fontSize = 20.sp) }
                            }
                            Spacer(Modifier.width(12.dp))
                            Column(Modifier.weight(1f)) {
                                Text(p.first, color = Dark, fontWeight = FontWeight.Bold)
                                Text(p.second, color = Color.Gray, fontSize = 12.sp)
                            }
                            Text("VIEW", color = Teal, fontWeight = FontWeight.Bold, fontSize = 11.sp)
                        }
                    }
                }
                Text("Replace sample profiles with registered college players before publishing.", color = Color.Gray, fontSize = 12.sp)
            }
        }
    }
}
