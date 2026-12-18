package com.astra.ai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Bg = Color(0xFF090A10)
private val Panel = Color(0xFF151722)
private val Purple = Color(0xFF9A85FF)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { AstraApp() }
    }
}

@Composable
fun AstraApp() {
    var prompt by remember { mutableStateOf("") }
    var model by remember { mutableStateOf("Select an API model") }
    var showModels by remember { mutableStateOf(false) }
    var showSettings by remember { mutableStateOf(false) }
    val messages = remember { mutableStateListOf("Welcome to ASTRA AI. Connect an API service to start chatting.") }

    MaterialTheme(colorScheme = darkColorScheme(
        background = Bg, surface = Panel, primary = Purple,
        onBackground = Color.White, onSurface = Color.White
    )) {
        Column(Modifier.fillMaxSize().background(Bg).padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                Text("✦", color = Purple, fontSize = 28.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.width(10.dp))
                Column(Modifier.weight(1f)) {
                    Text("ASTRA AI", fontSize = 21.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    Text("Your AI workspace", fontSize = 12.sp, color = Color.LightGray)
                }
                TextButton(onClick = { showSettings = !showSettings }) { Text("Settings") }
            }
            Spacer(Modifier.height(18.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedButton(onClick = { showModels = !showModels }) { Text(model, maxLines = 1) }
                OutlinedButton(onClick = { messages.clear(); messages.add("New conversation started.") }) { Text("New chat") }
            }
            if (showModels) {
                Card(colors = CardDefaults.cardColors(containerColor = Panel), modifier = Modifier.fillMaxWidth().padding(top = 8.dp)) {
                    Column(Modifier.padding(12.dp)) {
                        Text("Models are loaded from your provider in a future connected build.", color = Color.LightGray)
                        Text("No model names are fabricated or presented as working models.", color = Color.LightGray, fontSize = 12.sp)
                    }
                }
            }
            if (showSettings) {
                Card(colors = CardDefaults.cardColors(containerColor = Panel), modifier = Modifier.fillMaxWidth().padding(top = 8.dp)) {
                    Column(Modifier.padding(12.dp)) {
                        Text("API settings", fontWeight = FontWeight.Bold)
                        Text("This starter build does not store or transmit API keys. Add a secure backend before enabling live requests.", color = Color.LightGray, fontSize = 13.sp)
                    }
                }
            }
            Spacer(Modifier.height(16.dp))
            LazyColumn(Modifier.weight(1f).fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                items(messages) { msg ->
                    Surface(color = Panel, shape = RoundedCornerShape(14.dp), modifier = Modifier.fillMaxWidth()) {
                        Text(msg, modifier = Modifier.padding(14.dp), color = Color.White)
                    }
                }
            }
            Row(Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(18.dp)).padding(10.dp), verticalAlignment = Alignment.CenterVertically) {
                BasicTextField(
                    value = prompt, onValueChange = { prompt = it },
                    modifier = Modifier.weight(1f).padding(8.dp),
                    textStyle = androidx.compose.ui.text.TextStyle(color = Color.White, fontSize = 15.sp),
                    decorationBox = { inner -> if (prompt.isEmpty()) Text("Message ASTRA AI…", color = Color.Gray); inner() }
                )
                Button(onClick = {
                    if (prompt.isNotBlank()) {
                        messages.add("You: $prompt")
                        messages.add("ASTRA: Live AI responses are not connected in this starter build yet.")
                        prompt = ""
                    }
                }) { Text("Send") }
            }
            Text("Starter interface • No live API connection yet", color = Color.Gray, fontSize = 10.sp, modifier = Modifier.padding(top = 8.dp))
        }
    }
}
