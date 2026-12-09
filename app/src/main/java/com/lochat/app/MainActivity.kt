package com.lochat.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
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

private val Bg = Color(0xFF090B12)
private val Panel = Color(0xFF141827)
private val Purple = Color(0xFF8B5CF6)
private val Muted = Color(0xFF9AA3B8)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { LoChatApp() }
    }
}

data class ChatPreview(val name: String, val message: String, val time: String, val avatar: String, val unread: Int = 0, val online: Boolean = false)

@Composable
fun LoChatApp() {
    var tab by remember { mutableStateOf("Chats") }
    var selectedChat by remember { mutableStateOf<ChatPreview?>(null) }
    val chats = listOf(
        ChatPreview("Aarav", "Kal milte hain! 👋", "10:42", "A", 2, true),
        ChatPreview("Priya", "Photo bhej di 😊", "09:18", "P", 0, true),
        ChatPreview("Rohan", "Theek hai bhai", "Yesterday", "R", 0),
        ChatPreview("Ananya", "Voice message", "Yesterday", "A", 0)
    )
    MaterialTheme(colorScheme = darkColorScheme(
        primary = Purple, background = Bg, surface = Panel,
        onBackground = Color.White, onSurface = Color.White
    )) {
        Surface(Modifier.fillMaxSize(), color = Bg) {
            if (selectedChat != null) {
                ChatScreen(chat = selectedChat!!, onBack = { selectedChat = null })
            } else {
                Column(Modifier.fillMaxSize()) {
                    Row(
                        Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 18.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            Text("lo ❤️", color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.ExtraBold)
                            Text("Stay close, always.", color = Muted, fontSize = 12.sp)
                        }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            IconButton(onClick = {}) { Icon(Icons.Default.Search, "Search", tint = Color.White) }
                            IconButton(onClick = {}) { Icon(Icons.Default.Edit, "New chat", tint = Color.White) }
                        }
                    }
                    when (tab) {
                        "Chats" -> {
                            Text("  MESSAGES", color = Muted, fontSize = 11.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(start = 20.dp, top = 8.dp, bottom = 10.dp))
                            LazyColumn(Modifier.weight(1f)) {
                                items(chats) { chat -> ChatRow(chat) { selectedChat = chat } }
                            }
                        }
                        "Friends" -> SimplePage("Friends", "Your friends will appear here.")
                        "Calls" -> SimplePage("Calls", "Your voice and video call history will appear here.")
                        else -> SimplePage("Profile", "Your profile and account settings.")
                    }
                    NavigationBar(containerColor = Panel) {
                        listOf("Chats", "Friends", "Calls", "Profile").forEach { item ->
                            val icon = when (item) {
                                "Chats" -> Icons.Default.ChatBubble
                                "Friends" -> Icons.Default.People
                                "Calls" -> Icons.Default.Call
                                else -> Icons.Default.Person
                            }
                            NavigationBarItem(
                                selected = tab == item,
                                onClick = { tab = item },
                                icon = { Icon(icon, contentDescription = item) },
                                label = { Text(item) },
                                colors = NavigationBarItemDefaults.colors(selectedIconColor = Purple, indicatorColor = Purple.copy(alpha = .18f), selectedTextColor = Color.White, unselectedTextColor = Muted)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ChatRow(chat: ChatPreview, onClick: () -> Unit) {
    Row(
        Modifier.fillMaxWidth().clickable(onClick = onClick).padding(horizontal = 18.dp, vertical = 13.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box {
            Box(Modifier.size(54.dp).background(Purple.copy(alpha = .22f), CircleShape), contentAlignment = Alignment.Center) {
                Text(chat.avatar, color = Color.White, fontSize = 21.sp, fontWeight = FontWeight.Bold)
            }
            if (chat.online) Box(Modifier.size(12.dp).align(Alignment.BottomEnd).background(Color(0xFF31D69A), CircleShape))
        }
        Spacer(Modifier.width(13.dp))
        Column(Modifier.weight(1f)) {
            Text(chat.name, color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
            Spacer(Modifier.height(4.dp))
            Text(chat.message, color = Muted, fontSize = 13.sp, maxLines = 1)
        }
        Column(horizontalAlignment = Alignment.End) {
            Text(chat.time, color = Muted, fontSize = 11.sp)
            if (chat.unread > 0) {
                Spacer(Modifier.height(6.dp))
                Box(Modifier.size(20.dp).background(Purple, CircleShape), contentAlignment = Alignment.Center) {
                    Text(chat.unread.toString(), color = Color.White, fontSize = 11.sp)
                }
            }
        }
    }
}

@Composable
fun SimplePage(title: String, subtitle: String) {
    Column(Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
        Text(title, color = Color.White, fontSize = 25.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(8.dp))
        Text(subtitle, color = Muted)
    }
}

@Composable
fun ChatScreen(chat: ChatPreview, onBack: () -> Unit) {
    var message by remember { mutableStateOf("") }
    val demoMessages = remember { mutableStateListOf("Hey! Kya haal hai? 😊", "Sab badhiya! Tum batao.", "Kal milte hain! 👋") }
    Column(Modifier.fillMaxSize()) {
        Row(Modifier.fillMaxWidth().background(Panel).padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, "Back", tint = Color.White) }
            Column(Modifier.weight(1f)) {
                Text(chat.name, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 17.sp)
                Text(if (chat.online) "Online" else "Last seen recently", color = if (chat.online) Color(0xFF31D69A) else Muted, fontSize = 11.sp)
            }
            IconButton(onClick = {}) { Icon(Icons.Default.Call, "Voice call", tint = Color.White) }
            IconButton(onClick = {}) { Icon(Icons.Default.Videocam, "Video call", tint = Color.White) }
        }
        LazyColumn(Modifier.weight(1f).fillMaxWidth().padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            items(demoMessages) { msg ->
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                    Text(msg, color = Color.White, modifier = Modifier.background(Purple, RoundedCornerShape(18.dp)).padding(horizontal = 14.dp, vertical = 10.dp))
                }
            }
        }
        Row(Modifier.fillMaxWidth().padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            OutlinedTextField(
                value = message, onValueChange = { message = it }, modifier = Modifier.weight(1f),
                placeholder = { Text("Message...") }, shape = RoundedCornerShape(26.dp), singleLine = true
            )
            Spacer(Modifier.width(8.dp))
            IconButton(onClick = { if (message.isNotBlank()) { demoMessages.add(message.trim()); message = "" } }) {
                Icon(Icons.Default.Send, "Send", tint = Purple)
            }
        }
    }
}
