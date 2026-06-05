package com.stackunderflow.app.ui.saved

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.VerticalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.stackunderflow.app.data.ApiClient
import com.stackunderflow.app.data.CardContent
import com.stackunderflow.app.data.ContentRepository
import com.stackunderflow.app.data.SettingsStore
import kotlinx.coroutines.launch

@Composable
fun SavedScreen(
    settingsStore: SettingsStore,
    onOpenChat: (CardContent) -> Unit
) {
    var bookmarkedIds by remember { mutableStateOf<Set<String>>(emptySet()) }
    var allCards by remember { mutableStateOf<List<CardContent>>(emptyList()) }
    var isLoading by remember { mutableStateOf(true) }
    var showDetail by remember { mutableStateOf<CardContent?>(null) }
    val scope = rememberCoroutineScope()

    LaunchedEffect(Unit) {
        try {
            val fetched = ApiClient.service.getCards("all")
            allCards = fetched.map { it.toCardContent() }
            bookmarkedIds = ApiClient.service.getBookmarkedIds(settingsStore.deviceUuid).toSet()
        } catch (_: Exception) {
            allCards = ContentRepository.getAll()
        }
        isLoading = false
    }

    val savedCards = remember(bookmarkedIds, allCards) {
        allCards.filter { it.id in bookmarkedIds }
    }

    val pagerState = rememberPagerState(pageCount = { savedCards.size })

    Box(modifier = Modifier.fillMaxSize().background(Color(0xFF09090B))) {
        Column(modifier = Modifier.fillMaxSize()) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("\u2B50", fontSize = 20.sp)
                Spacer(Modifier.width(8.dp))
                Text("Saved", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.weight(1f))
                Text("${savedCards.size} cards", color = Color(0xFFA1A1AA), fontSize = 13.sp)
            }

            if (isLoading) {
                Box(modifier = Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(color = Color(0xFF6366F1))
                }
            } else if (savedCards.isEmpty()) {
                Box(modifier = Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("\uD83D\uDCBE", fontSize = 48.sp)
                        Spacer(Modifier.height(12.dp))
                        Text("No bookmarks yet", color = Color(0xFFA1A1AA), fontSize = 16.sp)
                        Spacer(Modifier.height(6.dp))
                        Text("Tap the star on cards to save them", color = Color(0xFF52525B), fontSize = 13.sp)
                    }
                }
            } else {
                Box(modifier = Modifier.weight(1f).fillMaxWidth()) {
                    VerticalPager(
                        state = pagerState,
                        modifier = Modifier.fillMaxSize(),
                        pageSpacing = 12.dp,
                        beyondViewportPageCount = 2,
                        userScrollEnabled = true
                    ) { page ->
                        SavedCard(
                            card = savedCards[page],
                            isBookmarked = true,
                            onClick = { showDetail = savedCards[page] },
                            onChat = { onOpenChat(savedCards[page]) },
                            onRemoveBookmark = {
                                scope.launch {
                                    try {
                                        ApiClient.service.toggleBookmark(savedCards[page].id, settingsStore.deviceUuid)
                                        bookmarkedIds = bookmarkedIds - savedCards[page].id
                                    } catch (_: Exception) {}
                                }
                            }
                        )
                    }

                    Column(
                        modifier = Modifier.align(Alignment.CenterEnd).padding(end = 8.dp),
                        verticalArrangement = Arrangement.Center
                    ) {
                        repeat(savedCards.size) { i ->
                            Box(
                                modifier = Modifier
                                    .size(if (i == pagerState.currentPage) 10.dp else 6.dp)
                                    .padding(vertical = 3.dp)
                                    .clip(CircleShape)
                                    .background(
                                        if (i == pagerState.currentPage) Color(0xFFF59E0B)
                                        else Color(0xFF27272A)
                                    )
                            )
                        }
                    }
                }
            }
        }
    }

    showDetail?.let { card ->
        AlertDialog(
            onDismissRequest = { showDetail = null },
            containerColor = Color(0xFF18181B),
            titleContentColor = Color.White,
            textContentColor = Color(0xFFD4D4D8),
            title = {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(card.emoji, fontSize = 24.sp)
                    Spacer(Modifier.width(8.dp))
                    Text(card.topic, fontWeight = FontWeight.Bold)
                }
            },
            text = { Text(card.detail) },
            confirmButton = {
                TextButton(onClick = { showDetail = null }) {
                    Text("Got it", color = Color(0xFF6366F1))
                }
            }
        )
    }
}

@Composable
private fun SavedCard(card: CardContent, isBookmarked: Boolean, onClick: () -> Unit, onChat: () -> Unit, onRemoveBookmark: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .clip(RoundedCornerShape(24.dp))
            .background(
                Brush.verticalGradient(
                    colors = listOf(Color(0xFF1E1B4B), Color(0xFF09090B))
                )
            )
            .clickable(onClick = onClick)
    ) {
        Column(
            modifier = Modifier.fillMaxSize().padding(24.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                Box(modifier = Modifier.fillMaxWidth()) {
                    Text(card.emoji, fontSize = 56.sp, modifier = Modifier.align(Alignment.Center))
                    Box(
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .clip(CircleShape)
                            .background(Color(0xFFF59E0B))
                            .clickable(onClick = onRemoveBookmark)
                            .size(40.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("\u2B50", fontSize = 18.sp, color = Color.White)
                    }
                }
                Spacer(Modifier.height(12.dp))
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(Color(0xFF27272A))
                        .padding(horizontal = 12.dp, vertical = 4.dp)
                ) {
                    Text(card.topic, color = Color(0xFFA1A1AA), fontSize = 13.sp)
                }
                Spacer(Modifier.height(12.dp))
                Text(
                    card.title,
                    color = Color.White,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
                Spacer(Modifier.height(12.dp))
                Text(
                    card.summary,
                    color = Color(0xFFD4D4D8),
                    fontSize = 16.sp,
                    textAlign = TextAlign.Center,
                    lineHeight = 24.sp
                )
            }

            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .background(Color(0xFF1E293B))
                        .padding(horizontal = 16.dp, vertical = 6.dp)
                ) {
                    Text(card.category.uppercase(), color = Color(0xFF6366F1), fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
                }
                Spacer(Modifier.height(12.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(20.dp))
                            .background(Color(0xFF27272A))
                            .clickable(onClick = onClick)
                            .padding(horizontal = 20.dp, vertical = 10.dp)
                    ) {
                        Text("Details", color = Color(0xFFA1A1AA), fontSize = 13.sp)
                    }
                    Box(
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(Color(0xFF6366F1))
                            .clickable(onClick = onChat)
                            .size(40.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("\uD83E\uDD16", fontSize = 18.sp)
                    }
                    Box(
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(Color(0xFFF59E0B))
                            .clickable(onClick = onRemoveBookmark)
                            .size(40.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("\u2B50", fontSize = 16.sp)
                    }
                }
            }
        }
    }
}