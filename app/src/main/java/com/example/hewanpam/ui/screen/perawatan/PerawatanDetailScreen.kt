package com.example.hewanpam.ui.screen.perawatan

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.MedicalServices
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.hewanpam.ui.common.GlassBackground
import com.example.hewanpam.ui.screen.hewan.DetailRow
import com.example.hewanpam.viewmodel.PerawatanViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PerawatanDetailScreen(
    laporanId: Int,
    onBack: () -> Unit,
    viewModel: PerawatanViewModel = viewModel()
) {
    val laporanList by viewModel.laporanList.collectAsState()
    val detail = laporanList.firstOrNull { it.id_hewan == laporanId }

    LaunchedEffect(Unit) {
        viewModel.loadLaporan()
    }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        GlassBackground()

        Scaffold(
            containerColor = Color.Transparent,
        ) { padding ->
            Column(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier
                            .background(Color.White.copy(alpha = 0.30f), shape = RoundedCornerShape(12.dp))
                            .size(40.dp)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Kembali",
                            tint = Color.Black
                        )
                    }

                    Spacer(modifier = Modifier.width(16.dp))

                    Text(
                        text = "Detail Perawatan",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                when {
                    laporanList.isEmpty() -> {
                        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
                        }
                    }

                    detail == null -> {
                        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            Text("Data perawatan tidak ditemukan", color = Color.White)
                        }
                    }

                    else -> {
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .border(
                                    width = 1.dp,
                                    color = Color.White.copy(alpha = 0.45f),
                                    shape = RoundedCornerShape(24.dp)
                                ),
                            shape = RoundedCornerShape(24.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = Color.White.copy(alpha = 0.30f)
                            ),
                            elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
                        ) {
                            Column(
                                modifier = Modifier
                                    .padding(24.dp)
                                    .fillMaxWidth(),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(100.dp)
                                        .background(
                                            color = Color.White.copy(alpha = 0.5f),
                                            shape = CircleShape
                                        ),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.MedicalServices,
                                        contentDescription = null,
                                        tint = Color(0xFF4CAF50),
                                        modifier = Modifier.size(50.dp)
                                    )
                                }

                                Spacer(Modifier.height(16.dp))

                                Text(
                                    text = detail.nama_hewan,
                                    style = MaterialTheme.typography.headlineMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.Black
                                )

                                Spacer(Modifier.height(8.dp))

                                Box(
                                    modifier = Modifier
                                        .background(
                                            color = Color(0xFF4CAF50).copy(alpha = 0.8f),
                                            shape = RoundedCornerShape(16.dp)
                                        )
                                        .padding(horizontal = 12.dp, vertical = 6.dp)
                                ) {
                                    Text(
                                        text = detail.jenis_perawatan ?: "-",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = Color.White
                                    )
                                }

                                Spacer(Modifier.height(24.dp))

                                DetailRow(label = "Tanggal", value = detail.tanggal_perawatan ?: "-")
                                DetailRow(label = "Keterangan", value = detail.keterangan ?: "-")
                                DetailRow(label = "Dokter", value = detail.nama_dokter ?: "-")
                            }
                        }
                    }
                }
            }
        }
    }
}
