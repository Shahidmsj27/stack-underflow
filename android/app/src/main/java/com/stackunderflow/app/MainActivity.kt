package com.stackunderflow.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontWeight
import com.stackunderflow.app.data.CardContent
import com.stackunderflow.app.data.SettingsStore
import com.stackunderflow.app.ui.chat.ChatScreen
import com.stackunderflow.app.ui.explore.ExploreScreen
import com.stackunderflow.app.ui.news.NewsScreen
import com.stackunderflow.app.ui.quiz.QuizScreen
import com.stackunderflow.app.ui.saved.SavedScreen
import com.stackunderflow.app.ui.settings.SettingsScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            StackUnderflowApp(
                settingsStore = remember { SettingsStore(applicationContext) }
            )
        }
    }
}

sealed class NavIcon {
    data class Vector(val icon: ImageVector) : NavIcon()
    data class Emoji(val emoji: String) : NavIcon()
}

data class NavItem(val label: String, val icon: NavIcon)

private val navItems = listOf(
    NavItem("Explore", NavIcon.Vector(Icons.Default.Explore)),
    NavItem("Quiz", NavIcon.Vector(Icons.Default.Quiz)),
    NavItem("Saved", NavIcon.Vector(Icons.Default.Star)),
    NavItem("News", NavIcon.Emoji("\uD83D\uDCF0")),
)

sealed class Screen {
    data object Main : Screen()
    data object Settings : Screen()
    data class Chat(val card: CardContent) : Screen()
}

@Composable
fun StackUnderflowApp(settingsStore: SettingsStore) {
    var selectedTab by remember { mutableIntStateOf(0) }
    var currentScreen by remember { mutableStateOf<Screen>(Screen.Main) }

    MaterialTheme(
        colorScheme = darkColorScheme(
            background = Color(0xFF09090B),
            surface = Color(0xFF09090B),
            surfaceVariant = Color(0xFF18181B),
        )
    ) {
        when (currentScreen) {
            is Screen.Settings -> {
                SettingsScreen(
                    settingsStore = settingsStore,
                    onBack = { currentScreen = Screen.Main }
                )
            }
            is Screen.Chat -> {
                ChatScreen(
                    card = (currentScreen as Screen.Chat).card,
                    settingsStore = settingsStore,
                    onBack = { currentScreen = Screen.Main }
                )
            }
            is Screen.Main -> {
                BackHandler(enabled = selectedTab != 0) { selectedTab = 0 }
                Scaffold(
                    containerColor = Color(0xFF09090B),
                    bottomBar = {
                        NavigationBar(
                            containerColor = Color(0xFF09090B),
                            tonalElevation = 0.dp
                        ) {
                            navItems.forEachIndexed { index, item ->
                                NavigationBarItem(
                                    selected = selectedTab == index,
                                    onClick = { selectedTab = index },
                                    icon = {
                                        when (val icon = item.icon) {
                                            is NavIcon.Vector -> Icon(
                                                icon.icon,
                                                contentDescription = item.label,
                                                tint = if (selectedTab == index) Color(0xFF6366F1) else Color(0xFF52525B)
                                            )
                                            is NavIcon.Emoji -> Text(
                                                icon.emoji,
                                                fontSize = 18.sp,
                                                textAlign = TextAlign.Center
                                            )
                                        }
                                    },
                                    label = {
                                        Text(
                                            item.label,
                                            color = if (selectedTab == index) Color(0xFF6366F1) else Color(0xFF52525B),
                                            fontSize = 11.sp
                                        )
                                    },
                                    colors = NavigationBarItemDefaults.colors(
                                        indicatorColor = Color(0xFF18181B)
                                    )
                                )
                            }
                        }
                    }
                ) { padding ->
                    Box(modifier = Modifier.fillMaxSize().padding(padding)) {
                        when (selectedTab) {
                            0 -> ExploreScreen(
                                settingsStore = settingsStore,
                                onOpenSettings = { currentScreen = Screen.Settings },
                                onOpenChat = { card -> currentScreen = Screen.Chat(card) }
                            )
                             1 -> QuizScreen()
                             2 -> SavedScreen(
                                 settingsStore = settingsStore,
                                 onOpenChat = { card -> currentScreen = Screen.Chat(card) }
                             )
                             3 -> NewsScreen()
                        }
                    }
                }
            }
        }
    }
}
