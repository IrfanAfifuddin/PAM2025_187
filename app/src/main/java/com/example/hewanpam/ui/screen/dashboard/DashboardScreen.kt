package com.example.hewanpam.ui.screen.dashboard

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.Assessment
import androidx.compose.material.icons.filled.MedicalServices
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Pets
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.hewanpam.R
import com.example.hewanpam.viewmodel.AuthState
import com.example.hewanpam.viewmodel.AuthViewModel
import com.example.hewanpam.viewmodel.DashboardViewModel

@Composable
fun DashboardScreen(
    onHewan: () -> Unit,
    onPerawatan: () -> Unit,
    onLaporanScreen: () -> Unit,
    onLogout: () -> Unit,
    authViewModel: AuthViewModel = viewModel(),
    dashboardViewModel: DashboardViewModel = viewModel()
) {
    val authState by authViewModel.authState.collectAsState()
    val hewanCount by dashboardViewModel.hewanCount.collectAsState()
    val perawatanCount by dashboardViewModel.perawatanCount.collectAsState()
    val laporanCount by dashboardViewModel.laporanCount.collectAsState()
    var showLogoutDialog by remember { mutableStateOf(false) }

    val username = when (authState) {
        is AuthState.Success -> (authState as AuthState.Success).username
        else -> "Admin"
    }

    LaunchedEffect(Unit) {
        dashboardViewModel.loadData()
    }

    LaunchedEffect(authState) {
        if (authState is AuthState.Idle) {
            onLogout()
        }
    }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = R.drawable.background),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxSize()
                .blur(14.dp)
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color.White.copy(alpha = 0.10f),
                            Color.Transparent,
                            Color.White.copy(alpha = 0.10f)
                        )
                    )
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            DashboardHeader(
                username = username,
                onLogout = { showLogoutDialog = true }
            )

            Spacer(modifier = Modifier.height(20.dp))

            DashboardStatsRow(
                hewanCount = hewanCount,
                perawatanCount = perawatanCount,
                laporanCount = laporanCount
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Menu Utama",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )

            Spacer(modifier = Modifier.height(12.dp))

            DashboardMenuItem(
                title = "Data Hewan",
                subtitle = "Kelola data hewan",
                icon = Icons.Default.Pets,
                tint = MaterialTheme.colorScheme.primary,
                onClick = onHewan
            )

            DashboardMenuItem(
                title = "Perawatan",
                subtitle = "Catatan dan jadwal perawatan",
                icon = Icons.Default.MedicalServices,
                tint = Color(0xFF4CAF50),
                onClick = onPerawatan
            )

            DashboardMenuItem(
                title = "Laporan",
                subtitle = "Laporan kesehatan hewan",
                icon = Icons.Default.Assessment,
                tint = Color(0xFFFF9800),
                onClick = onLaporanScreen
            )
        }

        if (showLogoutDialog) {
            AlertDialog(
                onDismissRequest = { showLogoutDialog = false },
                title = { Text("Konfirmasi Logout") },
                text = { Text("Apakah Anda yakin ingin logout?") },
                confirmButton = {
                    TextButton(
                        onClick = {
                            showLogoutDialog = false
                            authViewModel.resetState()
                        }
                    ) { Text("Logout") }
                },
                dismissButton = {
                    TextButton(onClick = { showLogoutDialog = false }) {
                        Text("Batal")
                    }
                }
            )
        }
    }
}

@Composable
fun DashboardMenuItem(
    title: String,
    subtitle: String,
    icon: ImageVector,
    tint: Color,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
            .clickable { onClick() }
            .border(
                width = 1.dp,
                color = Color.White.copy(alpha = 0.45f),
                shape = RoundedCornerShape(16.dp)
            ),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White.copy(alpha = 0.30f)
        )
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                tint = tint,
                modifier = Modifier.size(32.dp)
            )

            Spacer(modifier = Modifier.width(16.dp))

            Column {
                Text(
                    text = title,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Medium,
                    color = Color.Black
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.DarkGray
                )
            }
        }
    }
}

@Composable
fun DashboardHeader(
    username: String,
    onLogout: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
    ) {
        IconButton(
            onClick = onLogout,
            modifier = Modifier
                .align(Alignment.TopStart)
                .background(Color.White.copy(alpha = 0.30f), shape = RoundedCornerShape(12.dp))
                .size(40.dp)
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.Logout,
                contentDescription = "Logout",
                tint = Color.Black,
                modifier = Modifier.size(20.dp)
            )
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 48.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .background(Color.White.copy(alpha = 0.5f), shape = CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = "User",
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(40.dp)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))
            
            Text(
                text = "Welcome, $username",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.ExtraBold,
                color = Color.DarkGray
            )
        }
    }
}

@Composable
fun DashboardStatItem(
    title: String,
    value: String,
    icon: ImageVector,
    tint: Color,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .background(
                color = Color.White.copy(alpha = 0.30f),
                shape = RoundedCornerShape(16.dp)
            )
            .border(
                width = 1.dp,
                color = Color.White.copy(alpha = 0.45f),
                shape = RoundedCornerShape(16.dp)
            )
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector = icon,
            contentDescription = title,
            tint = tint,
            modifier = Modifier.size(28.dp)
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = value,
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )

        Text(
            text = title,
            style = MaterialTheme.typography.bodySmall,
            color = Color.DarkGray
        )
    }
}

@Composable
fun DashboardStatsRow(
    hewanCount: Int,
    perawatanCount: Int,
    laporanCount: Int
) {
    Text(
        text = "Statistik Dashboard",
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
        color = Color.Black
    )

    Spacer(modifier = Modifier.height(12.dp))

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        DashboardStatItem(
            title = "Hewan",
            value = hewanCount.toString(),
            icon = Icons.Default.Pets,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.weight(1f)
        )

        DashboardStatItem(
            title = "Perawatan",
            value = perawatanCount.toString(),
            icon = Icons.Default.MedicalServices,
            tint = Color(0xFF4CAF50),
            modifier = Modifier.weight(1f)
        )

        DashboardStatItem(
            title = "Laporan",
            value = laporanCount.toString(),
            icon = Icons.Default.Assessment,
            tint = Color(0xFFFF9800),
            modifier = Modifier.weight(1f)
        )
    }
}
