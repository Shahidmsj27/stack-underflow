package com.stackunderflow.app.ui.settings

import android.accounts.Account
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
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
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.android.gms.auth.GoogleAuthUtil
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInClient
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.stackunderflow.app.data.SettingsStore
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

private const val GEMINI_SCOPE = "oauth2:https://www.googleapis.com/auth/generative-language.retrieve"

@Composable
fun SettingsScreen(settingsStore: SettingsStore, onBack: () -> Unit) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    BackHandler(onBack = onBack)

    var apiKey by remember { mutableStateOf(settingsStore.geminiApiKey) }
    var showKey by remember { mutableStateOf(false) }
    var saved by remember { mutableStateOf(false) }
    var oauthEmail by remember { mutableStateOf(settingsStore.oauthEmail) }
    var oauthError by remember { mutableStateOf(false) }

    val gso = remember {
        GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
            .requestEmail()
            .build()
    }
    val googleSignInClient: GoogleSignInClient = remember { GoogleSignIn.getClient(context, gso) }

    val signInLauncher = rememberLauncherForActivityResult<android.content.Intent, androidx.activity.result.ActivityResult>(
        contract = ActivityResultContracts.StartActivityForResult()
    ) { result ->
        val account = GoogleSignIn.getSignedInAccountFromIntent(result.data)
        if (account.isSuccessful) {
            val signedInAccount = account.result
            val email = signedInAccount.email ?: ""
            oauthEmail = email
            oauthError = false
            settingsStore.oauthEmail = email
            scope.launch {
                val token = withContext(Dispatchers.IO) {
                    try {
                        GoogleAuthUtil.getToken(context, Account(email, "com.google"), GEMINI_SCOPE)
                    } catch (_: Exception) { null }
                }
                if (token != null) {
                    settingsStore.oauthToken = token
                    settingsStore.geminiApiKey = ""
                    oauthError = false
                } else {
                    oauthError = true
                }
            }
        }
    }

    fun signOut() {
        googleSignInClient.signOut()
        settingsStore.clearAuth()
        oauthEmail = ""
        oauthError = false
        apiKey = ""
        saved = false
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF09090B))
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextButton(onClick = onBack) {
                Text("\u2190 Back", color = Color(0xFF6366F1), fontSize = 14.sp)
            }
            Spacer(Modifier.weight(1f))
        }

        Spacer(Modifier.height(24.dp))

        Text("AI Connection", color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(8.dp))
        Text(
            "Connect to Google or enter an API key to use the AI chat.",
            color = Color(0xFFA1A1AA), fontSize = 14.sp
        )
        Spacer(Modifier.height(24.dp))

        // ── Google Sign-In ──
        if (oauthEmail.isNotBlank()) {
            Card(
                colors = CardDefaults.cardColors(containerColor = Color(0xFF18181B)),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(CircleShape)
                                .background(Color(0xFF27272A)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("\uD83D\uDC64", fontSize = 20.sp)
                        }
                        Spacer(Modifier.width(12.dp))
                        Column {
                            Text("Google", color = Color(0xFFA1A1AA), fontSize = 12.sp)
                            Text(oauthEmail, color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                        }
                        Spacer(Modifier.weight(1f))
                        TextButton(onClick = { signOut() }) {
                            Text("Disconnect", color = Color(0xFFEF4444), fontSize = 12.sp)
                        }
                    }
                    if (oauthError) {
                        Spacer(Modifier.height(8.dp))
                        Text(
                            "\u26A0\uFE0F OAuth token failed. Make sure Gemini API is enabled in your Google Cloud project. Using API key as fallback.",
                            color = Color(0xFFF59E0B), fontSize = 12.sp, lineHeight = 18.sp
                        )
                    }
                }
            }
        } else {
            Button(
                onClick = { signInLauncher.launch(googleSignInClient.signInIntent) },
                modifier = Modifier.fillMaxWidth().height(52.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF18181B)),
                shape = RoundedCornerShape(14.dp)
            ) {
                Text("\uD83D\uDC64  Continue with Google", color = Color.White, fontSize = 16.sp)
            }
        }

        Spacer(Modifier.height(24.dp))

        // ── Divider ──
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(modifier = Modifier.weight(1f).height(1.dp).background(Color(0xFF27272A)))
            Text("  or use API key  ", color = Color(0xFF52525B), fontSize = 12.sp)
            Box(modifier = Modifier.weight(1f).height(1.dp).background(Color(0xFF27272A)))
        }

        Spacer(Modifier.height(20.dp))

        // ── API Key ──
        Text("Gemini API Key", color = Color(0xFFD4D4D8), fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.height(6.dp))
        OutlinedTextField(
            value = apiKey,
            onValueChange = { apiKey = it; saved = false },
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("Enter your API key", color = Color(0xFF52525B)) },
            visualTransformation = if (showKey) VisualTransformation.None else PasswordVisualTransformation(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                focusedBorderColor = Color(0xFF6366F1),
                unfocusedBorderColor = Color(0xFF27272A),
                cursorColor = Color(0xFF6366F1)
            ),
            singleLine = true
        )

        Row(
            modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = showKey,
                onCheckedChange = { showKey = it },
                colors = CheckboxDefaults.colors(
                    checkedColor = Color(0xFF6366F1), uncheckedColor = Color(0xFF52525B)
                )
            )
            Text("Show key", color = Color(0xFFA1A1AA), fontSize = 12.sp)
        }

        Spacer(Modifier.height(12.dp))

        Button(
            onClick = {
                settingsStore.oauthToken = ""
                settingsStore.geminiApiKey = apiKey
                saved = true
            },
            modifier = Modifier.fillMaxWidth().height(48.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = if (apiKey.isNotBlank()) Color(0xFF6366F1) else Color(0xFF27272A)
            ),
            shape = RoundedCornerShape(14.dp),
            enabled = apiKey.isNotBlank()
        ) {
            Text("Save API Key", color = Color.White, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
        }

        if (saved) {
            Spacer(Modifier.height(8.dp))
            Text("\u2713 Saved", color = Color(0xFF22C55E), fontSize = 13.sp, modifier = Modifier.align(Alignment.CenterHorizontally))
        }

        Spacer(Modifier.height(24.dp))

        Text("How to get an API key", color = Color(0xFFD4D4D8), fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.height(6.dp))
        Text(
            "1. Go to aistudio.google.com\n2. Click \"Get API Key\"\n3. Create or select a project\n4. Copy and paste above",
            color = Color(0xFF71717A), fontSize = 13.sp, lineHeight = 20.sp
        )
    }
}