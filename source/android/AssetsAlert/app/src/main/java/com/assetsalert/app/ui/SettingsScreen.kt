package com.assetsalert.app.ui

import android.app.NotificationManager
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.provider.Settings
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(viewModel: AssetsAlertViewModel, onBack: () -> Unit) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val customSoundUri by viewModel.settings.customSoundUri.collectAsState(initial = null)
    var apiKeyInput by remember { mutableStateOf("") }

    val soundPicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri != null) {
            context.contentResolver.takePersistableUriPermission(
                uri, android.content.Intent.FLAG_GRANT_READ_URI_PERMISSION
            )
            viewModel.setCustomSoundUri(uri.toString())
        }
    }

    Scaffold(topBar = {
        TopAppBar(title = { Text("Settings") }, navigationIcon = {
            Button(onClick = onBack) { Text("Back") }
        })
    }) { padding ->
        Column(Modifier.fillMaxSize().padding(padding).padding(16.dp)) {

            // Dark mode switch removed 2026-12-14 (Blind Art): the app is always dark.

            // Full-screen alarm permission (Android 14+). Without it the "Target hit!"
            // screen can't pop up over the lock screen, only a notification shows.
            if (Build.VERSION.SDK_INT >= 34) {
                val nm = context.getSystemService(NotificationManager::class.java)
                var canFullScreen by remember { mutableStateOf(nm.canUseFullScreenIntent()) }
                Text("Full-screen alarm", style = MaterialTheme.typography.titleMedium)
                Text(
                    if (canFullScreen) "On: the alarm screen opens even when the tablet is locked."
                    else "Off: turn this on so the alarm screen opens when a target is hit.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.secondary
                )
                if (!canFullScreen) {
                    Spacer(Modifier.height(8.dp))
                    Button(onClick = {
                        runCatching {
                            context.startActivity(
                                Intent(Settings.ACTION_MANAGE_APP_USE_FULL_SCREEN_INTENT)
                                    .setData(Uri.parse("package:" + context.packageName))
                            )
                        }
                    }) { Text("Turn on full-screen alarm") }
                    LaunchedEffect(Unit) {
                        while (true) {
                            kotlinx.coroutines.delay(2000)
                            canFullScreen = nm.canUseFullScreenIntent()
                        }
                    }
                }
                Spacer(Modifier.height(24.dp))
            }

            Text("Alert sound", style = MaterialTheme.typography.titleMedium)
            Text(
                if (customSoundUri != null) "Custom sound selected" else "Using default alarm sound",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.secondary
            )
            Spacer(Modifier.height(8.dp))
            Row {
                Button(onClick = { soundPicker.launch(arrayOf("audio/*")) }) {
                    Text("Choose audio file")
                }
                Spacer(Modifier.width(8.dp))
                if (customSoundUri != null) {
                    Button(onClick = { viewModel.setCustomSoundUri(null) }) { Text("Reset to default") }
                }
            }

            Spacer(Modifier.height(24.dp))

            Text("Stock prices (Twelve Data)", style = MaterialTheme.typography.titleMedium)
            Text(
                "Free API key from twelvedata.com — required for stock alerts, not needed for crypto.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.secondary
            )
            Spacer(Modifier.height(8.dp))
            OutlinedTextField(
                value = apiKeyInput,
                onValueChange = { apiKeyInput = it },
                label = { Text("API key") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(8.dp))
            Button(onClick = { scope.launch { viewModel.setTwelveDataApiKey(apiKeyInput) } }) {
                Text("Save key")
            }

            Spacer(Modifier.height(24.dp))

            Text(
                "Monitoring runs in a foreground service and checks prices roughly every 30 seconds while alerts are active.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.secondary
            )
        }
    }
}
