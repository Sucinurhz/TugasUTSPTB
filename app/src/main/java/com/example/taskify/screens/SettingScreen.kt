package com.example.taskify.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun SettingScreen() {
    // State untuk pengaturan
    var isDarkMode by remember { mutableStateOf(false) }
    var isNotificationEnabled by remember { mutableStateOf(true) }

    val colorScheme = MaterialTheme.colorScheme

    Scaffold(
        containerColor = colorScheme.background
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            Text(
                text = "Pengaturan",
                style = MaterialTheme.typography.headlineSmall,
                // Judul menggunakan DarkSlateGrey (onBackground)
                color = colorScheme.onBackground
            )

            Divider(color = colorScheme.primary.copy(alpha = 0.5f))

            SettingItem(
                title = "Mode Gelap",
                description = "Aktifkan mode gelap agar tampilan lebih nyaman di malam hari",
                checked = isDarkMode,
                onCheckedChange = { isDarkMode = it }
            )

            SettingItem(
                title = "Notifikasi",
                description = "Terima pengingat tugas dan notifikasi penting",
                checked = isNotificationEnabled,
                onCheckedChange = { isNotificationEnabled = it }
            )

            Divider(color = colorScheme.primary.copy(alpha = 0.5f))

            Spacer(modifier = Modifier.weight(1f))

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "Versi Aplikasi: 1.0.0",
                    style = MaterialTheme.typography.bodySmall,
                    color = colorScheme.onBackground.copy(alpha = 0.7f)
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "ig: @suci_nrhlz",
                    style = MaterialTheme.typography.bodyMedium,
                    color = colorScheme.secondary
                )
            }
        }
    }
}

@Composable
fun SettingItem(
    title: String,
    description: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    val colorScheme = MaterialTheme.colorScheme

    Card(
        colors = CardDefaults.cardColors(
            containerColor = colorScheme.primaryContainer,
            contentColor = colorScheme.onPrimaryContainer
        ),
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.bodyLarge,
                    color = colorScheme.onPrimaryContainer // PureWhite
                )
                Text(
                    text = description,
                    style = MaterialTheme.typography.bodySmall,
                    color = colorScheme.onPrimaryContainer.copy(alpha = 0.8f)
                )
            }
            Switch(
                checked = checked,
                onCheckedChange = onCheckedChange,
                colors = SwitchDefaults.colors(
                    checkedThumbColor = colorScheme.secondary,
                    checkedTrackColor = colorScheme.primary
                )
            )
        }
    }
}