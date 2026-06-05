package com.stackunderflow.app.ui.explore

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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExploreScreen(
    settingsStore: SettingsStore,
    onOpenSettings: () -> Unit,
    onOpenChat: (CardContent) -> Unit
) {
    var cards by remember { mutableStateOf<List<CardContent>>(emptyList()) }
    var isLoading by remember { mutableStateOf(true) }
    var isGenerating by remember { mutableStateOf(false) }
    var isOffline by remember { mutableStateOf(false) }
    var selectedCategory by remember { mutableStateOf("all") }
    var showDetail by remember { mutableStateOf<CardContent?>(null) }
    var bookmarkedIds by remember { mutableStateOf<Set<String>>(emptySet()) }

    val scope = rememberCoroutineScope()

    fun loadCards() {
        scope.launch {
            isLoading = true
            try {
                val fetched = ApiClient.service.getCards("all")
                cards = fetched.map { it.toCardContent() }.shuffled()
                bookmarkedIds = ApiClient.service.getBookmarkedIds(settingsStore.deviceUuid).toSet()
                isOffline = false
            } catch (_: Exception) {
                cards = ContentRepository.getAll().shuffled()
                isOffline = true
            }
            isLoading = false
        }
    }

    LaunchedEffect(Unit) { loadCards() }

    fun reshuffle() {
        cards = cards.shuffled()
    }

    fun generateNewCard() {
        val authToken = settingsStore.activeAuthToken
        if (authToken.isBlank()) {
            onOpenSettings()
            return
        }
        val cat = if (selectedCategory == "all") {
            val cats = ContentRepository.getCategories()
            cats.random()
        } else selectedCategory
        scope.launch {
            isGenerating = true
            try {
                val dto = ApiClient.service.generateCard(cat, authToken)
                val newCard = dto.toCardContent()
                cards = listOf(newCard) + cards
            } catch (_: Exception) {
                cards = listOf(
                    CardContent("gen_err", "Error", "Generation failed",
                        "Check your API key or try again later.",
                        "Make sure you have entered a valid Gemini API key in Settings.", cat, "\u26A0\uFE0F")
                ) + cards
            }
            isGenerating = false
        }
    }

    val filteredCards = remember(cards, selectedCategory) {
        if (selectedCategory == "all") cards
        else cards.filter { it.category == selectedCategory }
    }

    val pagerState = rememberPagerState(pageCount = { filteredCards.size })

    Box(modifier = Modifier.fillMaxSize().background(Color(0xFF09090B))) {
        Column(modifier = Modifier.fillMaxSize()) {
            // Top bar
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Explore", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    if (isOffline) {
                        Box(
                            modifier = Modifier
                                .size(8.dp)
                                .clip(CircleShape)
                                .background(Color(0xFFF59E0B))
                        )
                        Spacer(Modifier.width(4.dp))
                    }
                    // Generate button
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                            .background(if (isGenerating) Color(0xFF27272A) else Color(0xFF6366F1))
                            .clickable(enabled = !isGenerating, onClick = { generateNewCard() })
                            .padding(8.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        if (isGenerating) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(16.dp),
                                strokeWidth = 2.dp,
                                color = Color(0xFFA1A1AA)
                            )
                        } else {
                            Text("\u2728", fontSize = 16.sp)
                        }
                    }
                    Spacer(Modifier.width(6.dp))
                    // Shuffle button
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                            .background(Color(0xFF18181B))
                            .clickable(onClick = { reshuffle() })
                            .padding(8.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("\uD83D\uDD00", fontSize = 16.sp)
                    }
                    Spacer(Modifier.width(6.dp))
                    // Settings gear
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                            .background(Color(0xFF18181B))
                            .clickable(onClick = onOpenSettings)
                            .padding(8.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("\u2699\uFE0F", fontSize = 18.sp)
                    }
                }
            }

            if (isLoading) {
                Box(modifier = Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(color = Color(0xFF6366F1))
                }
            } else if (filteredCards.isEmpty()) {
                Box(modifier = Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("\uD83D\uDCDA", fontSize = 48.sp)
                        Spacer(Modifier.height(12.dp))
                        Text("No cards yet", color = Color(0xFFA1A1AA), fontSize = 16.sp)
                    }
                }
            } else {
                Box(modifier = Modifier.weight(1f).fillMaxWidth()) {
                    // Vertical pager (reels-like)
                    VerticalPager(
                        state = pagerState,
                        modifier = Modifier.fillMaxSize(),
                        pageSpacing = 12.dp,
                        beyondViewportPageCount = 2,
                        userScrollEnabled = true
                    ) { page ->
                        ReelCard(
                            card = filteredCards[page],
                            isBookmarked = filteredCards[page].id in bookmarkedIds,
                            onClick = { showDetail = filteredCards[page] },
                            onChat = { onOpenChat(filteredCards[page]) },
                            onToggleBookmark = {
                                scope.launch {
                                    try {
                                        val result = ApiClient.service.toggleBookmark(filteredCards[page].id, settingsStore.deviceUuid)
                                        val newState = result["bookmarked"] == true
                                        if (newState) bookmarkedIds = bookmarkedIds + filteredCards[page].id
                                        else bookmarkedIds = bookmarkedIds - filteredCards[page].id
                                    } catch (_: Exception) {}
                                }
                            }
                        )
                    }

                    // Progress dots overlay
                    Column(
                        modifier = Modifier.align(Alignment.CenterEnd).padding(end = 8.dp),
                        verticalArrangement = Arrangement.Center
                    ) {
                        repeat(filteredCards.size) { i ->
                            Box(
                                modifier = Modifier
                                    .size(if (i == pagerState.currentPage) 10.dp else 6.dp)
                                    .padding(vertical = 3.dp)
                                    .clip(CircleShape)
                                    .background(
                                        if (i == pagerState.currentPage) Color(0xFF6366F1)
                                        else Color(0xFF27272A)
                                    )
                            )
                        }
                    }
                }
            }
        }

        // Category switcher (fixed at bottom)
        if (!isLoading && filteredCards.isNotEmpty()) {
            CategorySwitcher(
                selected = selectedCategory,
                onSelect = { selectedCategory = it },
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 16.dp)
                    .padding(horizontal = 16.dp)
            )
        }
    }

    // Detail dialog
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
private fun ReelCard(card: CardContent, isBookmarked: Boolean, onClick: () -> Unit, onChat: () -> Unit, onToggleBookmark: () -> Unit) {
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
            // Top section
            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                // Bookmark icon (top-right via Box overlay)
                Box(modifier = Modifier.fillMaxWidth()) {
                    Text(card.emoji, fontSize = 56.sp, modifier = Modifier.align(Alignment.Center))
                    Box(
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .clip(CircleShape)
                            .background(if (isBookmarked) Color(0xFF6366F1) else Color(0xFF18181B))
                            .clickable(onClick = onToggleBookmark)
                            .size(40.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(if (isBookmarked) "\u2B50" else "\u2606", fontSize = 18.sp, color = if (isBookmarked) Color.White else Color(0xFFA1A1AA))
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

            // Bottom section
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
                }
            }
        }
    }
}

@Composable
private fun CategorySwitcher(selected: String, onSelect: (String) -> Unit, modifier: Modifier = Modifier) {
    val categories = remember { listOf("all") + ContentRepository.getCategories() }
    Row(
        modifier = modifier.padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        categories.forEach { cat ->
            val isSelected = cat == selected
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(20.dp))
                    .background(if (isSelected) Color(0xFF6366F1) else Color(0xFF18181B))
                    .clickable { onSelect(cat) }
                    .padding(horizontal = 14.dp, vertical = 6.dp)
            ) {
                Text(
                    if (cat == "all") "All" else cat.replaceFirstChar { it.uppercase() },
                    color = if (isSelected) Color.White else Color(0xFFA1A1AA),
                    fontSize = 12.sp,
                    fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal
                )
            }
        }
    }
}
