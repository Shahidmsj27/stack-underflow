package com.stackunderflow.app.ui.news

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.stackunderflow.app.data.ApiClient
import kotlinx.coroutines.launch

data class NewsItem(
    val title: String,
    val link: String,
    val summary: String,
    val source: String,
    val publishedDate: String
)

@Composable
fun NewsScreen() {
    var news by remember { mutableStateOf<List<NewsItem>>(emptyList()) }
    var isLoading by remember { mutableStateOf(true) }
    var error by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        try {
            news = ApiClient.service.getNews()
            error = false
        } catch (_: Exception) {
            error = true
        }
        isLoading = false
    }

    Column(modifier = Modifier.fillMaxSize().background(Color(0xFF09090B))) {
        // Header
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("\uD83D\uDCF0", fontSize = 20.sp)
            Spacer(Modifier.width(8.dp))
            Text("Tech News", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.weight(1f))
            if (!isLoading && !error) {
                Text("${news.size} stories", color = Color(0xFFA1A1AA), fontSize = 13.sp)
            }
        }

        if (isLoading) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = Color(0xFF6366F1))
            }
        } else if (error) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("\u26A0\uFE0F", fontSize = 48.sp)
                    Spacer(Modifier.height(12.dp))
                    Text("Could not load news", color = Color(0xFFA1A1AA), fontSize = 16.sp)
                    Spacer(Modifier.height(6.dp))
                    Text("Pull to refresh or check connection", color = Color(0xFF52525B), fontSize = 13.sp)
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(bottom = 16.dp)
            ) {
                items(news) { item ->
                    NewsCard(item = item, onClick = {
                        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(item.link))
                        context.startActivity(intent)
                    })
                }
            }
        }
    }
}

@Composable
private fun NewsCard(item: NewsItem, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable(onClick = onClick),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF18181B)),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(6.dp))
                        .background(Color(0xFF27272A))
                        .padding(horizontal = 8.dp, vertical = 3.dp)
                ) {
                    Text(item.source, color = Color(0xFF6366F1), fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
                }
                Spacer(Modifier.width(8.dp))
                Text(item.publishedDate, color = Color(0xFF52525B), fontSize = 11.sp)
            }
            Spacer(Modifier.height(10.dp))
            Text(
                item.title,
                color = Color.White,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            if (item.summary.isNotBlank()) {
                Spacer(Modifier.height(8.dp))
                Text(
                    item.summary,
                    color = Color(0xFFA1A1AA),
                    fontSize = 13.sp,
                    lineHeight = 19.sp,
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Spacer(Modifier.height(12.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                Box(
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(Color(0xFF27272A))
                        .padding(horizontal = 10.dp, vertical = 5.dp)
                ) {
                    Text("Read \u2192", color = Color(0xFF6366F1), fontSize = 12.sp)
                }
            }
        }
    }
}