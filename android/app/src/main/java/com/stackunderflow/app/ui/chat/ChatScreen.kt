package com.stackunderflow.app.ui.chat

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.stackunderflow.app.data.ApiClient
import com.stackunderflow.app.data.CardContent
import com.stackunderflow.app.data.SettingsStore
import kotlinx.coroutines.launch

data class ChatMessage(val role: String, val text: String)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChatScreen(
    card: CardContent,
    settingsStore: SettingsStore,
    onBack: () -> Unit
) {
    BackHandler(onBack = onBack)
    val apiKey = remember { settingsStore.activeAuthToken }
    val scope = rememberCoroutineScope()
    val listState = rememberLazyListState()

    var messages by remember {
        mutableStateOf(
            listOf(
                ChatMessage("assistant", "Ask me anything about **${card.topic}** — I'll keep it short.")
            )
        )
    }
    var input by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }

    fun sendMessage(userText: String) {
        if (userText.isBlank()) return
        val userMsg = ChatMessage("user", userText)
        messages = messages + userMsg
        input = ""
        isLoading = true

        scope.launch {
            try {
                val context = "${card.title}\n\n${card.summary}\n\n${card.detail}"
                val response = ApiClient.service.chat(
                    com.stackunderflow.app.data.ChatInput(
                        apiKey = apiKey,
                        topic = card.topic,
                        context = context,
                        message = userText
                    )
                )
                val reply = response.reply.ifBlank { "No response." }
                messages = messages + ChatMessage("assistant", reply)
            } catch (e: Exception) {
                messages = messages + ChatMessage("assistant", "Error: ${e.message ?: "Connection failed"}")
            }
            isLoading = false
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF09090B))
    ) {
        // Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFF18181B))
                .padding(horizontal = 8.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextButton(onClick = onBack) {
                Text("\u2190", color = Color(0xFF6366F1), fontSize = 18.sp)
            }
            Spacer(Modifier.width(4.dp))
            Text(card.emoji, fontSize = 20.sp)
            Spacer(Modifier.width(8.dp))
            Column {
                Text(card.topic, color = Color.White, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
                Text(card.category.uppercase(), color = Color(0xFF6366F1), fontSize = 10.sp)
            }
        }

        // Messages
        LazyColumn(
            state = listState,
            modifier = Modifier.weight(1f).fillMaxWidth().padding(horizontal = 12.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(messages) { msg ->
                val isUser = msg.role == "user"
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = if (isUser) 48.dp else 0.dp, end = if (isUser) 0.dp else 48.dp),
                    horizontalAlignment = if (isUser) Alignment.End else Alignment.Start
                ) {
                    Box(
                        modifier = Modifier
                            .background(
                                if (isUser) Color(0xFF6366F1) else Color(0xFF18181B),
                                RoundedCornerShape(
                                    topStart = 16.dp, topEnd = 16.dp,
                                    bottomStart = if (isUser) 16.dp else 4.dp,
                                    bottomEnd = if (isUser) 4.dp else 16.dp
                                )
                            )
                            .padding(horizontal = 14.dp, vertical = 10.dp)
                    ) {
                        Text(
                            msg.text,
                            color = if (isUser) Color.White else Color(0xFFD4D4D8),
                            fontSize = 14.sp,
                            lineHeight = 20.sp
                        )
                    }
                }
            }

            if (isLoading) {
                item {
                    Box(
                        modifier = Modifier
                            .padding(end = 48.dp)
                            .background(Color(0xFF18181B), RoundedCornerShape(16.dp))
                            .padding(14.dp)
                    ) {
                        Text("...", color = Color(0xFF6366F1), fontSize = 18.sp)
                    }
                }
            }
        }

        // Input bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFF18181B))
                .padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = input,
                onValueChange = { input = it },
                modifier = Modifier.weight(1f),
                placeholder = { Text("Ask about ${card.topic}...", color = Color(0xFF52525B), fontSize = 14.sp) },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    focusedBorderColor = Color(0xFF27272A),
                    unfocusedBorderColor = Color(0xFF27272A),
                    cursorColor = Color(0xFF6366F1)
                ),
                shape = RoundedCornerShape(24.dp),
                singleLine = true,
                enabled = !isLoading
            )
            Spacer(Modifier.width(8.dp))
            IconButton(
                onClick = { sendMessage(input) },
                enabled = input.isNotBlank() && !isLoading
            ) {
                Icon(
                    Icons.AutoMirrored.Filled.Send,
                    contentDescription = "Send",
                    tint = if (input.isNotBlank()) Color(0xFF6366F1) else Color(0xFF52525B)
                )
            }
        }
    }
}
