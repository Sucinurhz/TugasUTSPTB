package com.example.taskify.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.taskify.R

@Composable
fun ProfileScreen() {
    Surface(
        modifier = Modifier.fillMaxSize(),
        // Menggunakan background dari skema warna Taskify (PureWhite)
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top
        ) {
            // Foto profil
            Box(
                modifier = Modifier
                    .size(130.dp)
                    .clip(CircleShape)
                    .border(
                        width = 4.dp,
                        // Menggunakan warna Primary Taskify (PastelLemonYellow)
                        color = MaterialTheme.colorScheme.primary,
                        shape = CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                // Pastikan Anda memiliki ID drawable bernama 'profile' di Taskify
                Image(
                    painter = painterResource(id = R.drawable.profile),
                    contentDescription = "Photo Profile",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(124.dp)
                        .fillMaxSize()
                        .clip(CircleShape)
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Nama (Menggunakan titleLarge dari Typography yang Anda tambahkan)
            Text(
                text = "Suci Nurhaliza",
                style = MaterialTheme.typography.titleLarge.copy(
                    // Override warna untuk kontras yang lebih baik, gunakan DarkSlateGrey
                    color = MaterialTheme.colorScheme.onBackground,
                    fontWeight = MaterialTheme.typography.titleLarge.fontWeight ?: androidx.compose.ui.text.font.FontWeight.Bold
                )
            )

            // Jabatan/Deskripsi (Menggunakan labelSmall dari Typography yang Anda tambahkan)
            Text(
                text = "Data Analyst | System Analyst",
                style = MaterialTheme.typography.labelSmall.copy(
                    // Warna teks di atas background
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
                    fontWeight = MaterialTheme.typography.labelSmall.fontWeight ?: androidx.compose.ui.text.font.FontWeight.Normal
                )
            )

            Spacer(modifier = Modifier.height(25.dp))

            // Card biodata
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    // Container: SoftYellowOchre
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    // Teks di atas container: PureWhite
                    contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    BiodataRow(label = "Nama", value = "Suci Nurhaliza")
                    BiodataRow(label = "NIM", value = "2311521009")
                    BiodataRow(label = "TTL", value = "Padang, 25 Agustus 2005")
                    BiodataRow(label = "Hobi", value = "Membaca")
                    BiodataRow(label = "Peminatan", value = "System Analyst, Data Analyst")
                }
            }
        }
    }
}

@Composable
fun BiodataRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Start
    ) {
        // Menggunakan bodyLarge untuk konsistensi di dalam Card
        Text(
            text = "$label:",
            style = MaterialTheme.typography.bodyLarge.copy(
                fontWeight = androidx.compose.ui.text.font.FontWeight.Bold,
                color = MaterialTheme.colorScheme.onPrimaryContainer // PureWhite
            ),
            modifier = Modifier.width(100.dp)
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyLarge.copy(
                fontWeight = androidx.compose.ui.text.font.FontWeight.Normal,
                color = MaterialTheme.colorScheme.onPrimaryContainer // PureWhite
            ),
            modifier = Modifier.weight(1f)
        )
    }
}