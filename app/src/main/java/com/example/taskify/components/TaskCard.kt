package com.example.taskify.components

import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Circle
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.taskify.model.Task
import androidx.compose.animation.animateColorAsState

@Composable
fun TaskCard(
    task: Task,
    onCardClick: (Task) -> Unit,
    onToggleDone: (Task) -> Unit,
    modifier: Modifier = Modifier
) {
    val isDone = task.isDone
    val colorScheme = MaterialTheme.colorScheme

    val icon = if (isDone) Icons.Filled.CheckCircle else Icons.Filled.Circle

    // 1. Animasi Warna Card (Untuk Transisi yang Lebih Halus)
    val targetCardContainerColor = if (isDone) {
        colorScheme.surfaceVariant.copy(alpha = 0.7f) // Warna redup/abu-abu saat selesai
    } else {
        colorScheme.surface // PureWhite normal saat belum selesai
    }

    val cardContainerColor by animateColorAsState(
        targetValue = targetCardContainerColor,
        animationSpec = tween(300), // Animasi 300ms
        label = "cardContainerColor"
    )

    // Animasi Bayangan dihilangkan jika selesai (Sudah Bagus!)
    val elevation by animateDpAsState(
        targetValue = if (isDone) 0.dp else 6.dp,
        animationSpec = spring(dampingRatio = 0.7f),
        label = "elevation"
    )

    // 2. Animasi Warna Border
    val targetBorderColor = if (isDone) {
        colorScheme.outline.copy(alpha = 0.12f) // Border samar/netral saat selesai
    } else {
        colorScheme.primary.copy(alpha = 0.5f) // Border aksen Taskify saat belum selesai
    }

    val borderColor by animateColorAsState(
        targetValue = targetBorderColor,
        animationSpec = tween(300),
        label = "borderColor"
    )

    // Warna Ikon (Tidak perlu dianimasikan karena perubahannya tegas)
    val iconColor = if (isDone) {
        colorScheme.onSurface.copy(alpha = 0.5f)
    } else {
        colorScheme.primary // Menggunakan primary (PastelLemonYellow) sebagai warna Icon untuk daya tarik
    }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .animateContentSize()
            .clickable { onCardClick(task) },
        // 3. Tambahkan BorderStroke
        border = BorderStroke(1.dp, borderColor),
        elevation = CardDefaults.cardElevation(defaultElevation = elevation),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(
            containerColor = cardContainerColor
        )
    ) {
        val contentAlpha = if (isDone) 0.5f else 1.0f

        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Ikon status
            IconButton(onClick = { onToggleDone(task) }) {
                Icon(
                    imageVector = icon,
                    contentDescription = if (isDone) "Selesai" else "Belum Selesai",
                    tint = iconColor,
                    modifier = Modifier.size(28.dp) // Sedikit perbesar ikon
                )
            }

            Spacer(Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = task.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = colorScheme.onSurface.copy(alpha = contentAlpha)
                )
                if (task.description.isNotEmpty()) {
                    Text(
                        text = task.description,
                        style = MaterialTheme.typography.bodySmall,
                        color = colorScheme.onSurface.copy(alpha = contentAlpha * 0.7f)
                    )
                }
            }
        }
    }
}