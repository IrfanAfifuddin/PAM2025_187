package com.example.hewanpam.ui.screen.hewan

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.hewanpam.ui.common.GlassBackground
import com.example.hewanpam.viewmodel.HewanViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HewanFormScreen(
    onSuccess: () -> Unit,
    viewModel: HewanViewModel = viewModel()
) {
    val message by viewModel.message.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }
    val isEdit = viewModel.idHewan != 0
    var namaErrorText by remember { mutableStateOf("") }
    var jenisErrorText by remember { mutableStateOf("") }
    var pemilikErrorText by remember { mutableStateOf("") }
    var umurErrorText by remember { mutableStateOf("") }
    val noNumberRegex = Regex("^[A-Za-z\\s]*$")

    LaunchedEffect(message) {
        if (message.isNotEmpty()) {
            snackbarHostState.showSnackbar(message)
        }
    }

    LaunchedEffect(isEdit) {
        if (!isEdit) {
            viewModel.statusHewan = "Aktif"
        }
    }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        GlassBackground()

        Scaffold(
            containerColor = Color.Transparent,
            topBar = {
            },
            snackbarHost = { SnackbarHost(snackbarHostState) }
        ) { padding ->

            Column(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                ) {
                    IconButton(
                        onClick = onSuccess,
                        modifier = Modifier
                            .background(Color.White.copy(alpha = 0.30f), shape = RoundedCornerShape(12.dp))
                            .size(40.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Kembali",
                            tint = Color.Black
                        )
                    }

                    Spacer(modifier = Modifier.width(16.dp))

                    Text(
                        text = if (isEdit) "Edit Hewan" else "Tambah Hewan",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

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
                            .fillMaxWidth()
                    ) {
                        OutlinedTextField(
                            value = viewModel.namaHewan,
                            onValueChange = {
                                if (it.matches(noNumberRegex)) {
                                    viewModel.namaHewan = it
                                    namaErrorText = ""
                                }
                            },
                            label = { Text("Nama Hewan") },
                            isError = namaErrorText.isNotEmpty(),
                            supportingText = {
                                if (namaErrorText.isNotEmpty()) Text(namaErrorText)
                            },
                            modifier = Modifier.fillMaxWidth(),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedContainerColor = Color.White.copy(alpha = 0.30f),
                                unfocusedContainerColor = Color.White.copy(alpha = 0.30f),
                                focusedBorderColor = MaterialTheme.colorScheme.primary,
                                unfocusedBorderColor = Color.White.copy(alpha = 0.5f)
                            ),
                            shape = RoundedCornerShape(16.dp)
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        OutlinedTextField(
                            value = viewModel.jenisHewan,
                            onValueChange = {
                                if (it.matches(noNumberRegex)) {
                                    viewModel.jenisHewan = it
                                    jenisErrorText = ""
                                }
                            },
                            label = { Text("Jenis Hewan") },
                            isError = jenisErrorText.isNotEmpty(),
                            supportingText = {
                                if (jenisErrorText.isNotEmpty()) Text(jenisErrorText)
                            },
                            modifier = Modifier.fillMaxWidth(),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedContainerColor = Color.White.copy(alpha = 0.30f),
                                unfocusedContainerColor = Color.White.copy(alpha = 0.30f),
                                focusedBorderColor = MaterialTheme.colorScheme.primary,
                                unfocusedBorderColor = Color.White.copy(alpha = 0.5f)
                            ),
                            shape = RoundedCornerShape(16.dp)
                        )

                        Spacer(Modifier.height(8.dp))

                        Text(
                            text = "Jenis Kelamin",
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color.Gray,
                            modifier = Modifier.padding(start = 4.dp)
                        )
                        
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            listOf("Jantan", "Betina").forEach { gender ->
                                val isSelected = viewModel.jenisKelamin == gender
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .background(
                                            color = if (isSelected) MaterialTheme.colorScheme.primary else Color.White.copy(alpha = 0.3f),
                                            shape = RoundedCornerShape(12.dp)
                                        )
                                        .border(
                                            width = 1.dp,
                                            color = if (isSelected) MaterialTheme.colorScheme.primary else Color.White.copy(alpha = 0.5f),
                                            shape = RoundedCornerShape(12.dp)
                                        )
                                        .clickable { viewModel.jenisKelamin = gender }
                                        .padding(vertical = 12.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = gender,
                                        color = if (isSelected) Color.White else Color.Black,
                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                                    )
                                }
                            }
                        }

                        Spacer(Modifier.height(16.dp))

                        OutlinedTextField(
                            value = if (viewModel.umur == 0) "" else viewModel.umur.toString(),
                            onValueChange = { input ->
                                if (input.length <= 3 && input.all { it.isDigit() }) {
                                    viewModel.umur = input.toIntOrNull() ?: 0
                                    umurErrorText = ""
                                } else {
                                    umurErrorText = "Umur maksimal 3 digit"
                                }
                            },
                            label = { Text("Umur") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            isError = umurErrorText.isNotEmpty(),
                            supportingText = {
                                if (umurErrorText.isNotEmpty()) Text(umurErrorText)
                            },
                            modifier = Modifier.fillMaxWidth(),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedContainerColor = Color.White.copy(alpha = 0.30f),
                                unfocusedContainerColor = Color.White.copy(alpha = 0.30f),
                                focusedBorderColor = MaterialTheme.colorScheme.primary,
                                unfocusedBorderColor = Color.White.copy(alpha = 0.5f)
                            ),
                            shape = RoundedCornerShape(16.dp)
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        OutlinedTextField(
                            value = viewModel.pemilik,
                            onValueChange = {
                                if (it.matches(noNumberRegex)) {
                                    viewModel.pemilik = it
                                    pemilikErrorText = ""
                                }
                            },
                            label = { Text("Pemilik") },
                            isError = pemilikErrorText.isNotEmpty(),
                            supportingText = {
                                if (pemilikErrorText.isNotEmpty()) Text(pemilikErrorText)
                            },
                            modifier = Modifier.fillMaxWidth(),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedContainerColor = Color.White.copy(alpha = 0.30f),
                                unfocusedContainerColor = Color.White.copy(alpha = 0.30f),
                                focusedBorderColor = MaterialTheme.colorScheme.primary,
                                unfocusedBorderColor = Color.White.copy(alpha = 0.5f)
                            ),
                            shape = RoundedCornerShape(16.dp)
                        )

                        if (isEdit) {
                            Spacer(Modifier.height(5.dp))

                            Text(
                                text = "Status Hewan",
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color.Gray,
                                modifier = Modifier.padding(start = 4.dp)
                            )
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                listOf("Aktif", "Selesai").forEach { status ->
                                    val isSelected = viewModel.statusHewan == status
                                    Box(
                                        modifier = Modifier
                                            .weight(1f)
                                            .background(
                                                color = if (isSelected) MaterialTheme.colorScheme.primary else Color.White.copy(alpha = 0.3f),
                                                shape = RoundedCornerShape(12.dp)
                                            )
                                            .border(
                                                width = 1.dp,
                                                color = if (isSelected) MaterialTheme.colorScheme.primary else Color.White.copy(alpha = 0.5f),
                                                shape = RoundedCornerShape(12.dp)
                                            )
                                            .clickable { viewModel.statusHewan = status }
                                            .padding(vertical = 12.dp),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = status,
                                            color = if (isSelected) Color.White else Color.Black,
                                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                                        )
                                    }
                                }
                            }
                        }

                        Spacer(Modifier.height(32.dp))

                        Button(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp),
                            shape = RoundedCornerShape(16.dp),
                            onClick = {
                                namaErrorText =
                                    if (viewModel.namaHewan.isBlank()) "Data harus diisi" else ""

                                jenisErrorText =
                                    if (viewModel.jenisHewan.isBlank()) "Data harus diisi" else ""

                                pemilikErrorText =
                                    if (viewModel.pemilik.isBlank()) "Data harus diisi" else ""

                                umurErrorText =
                                    if (viewModel.umur <= 0) "Data harus diisi" else ""

                                val isValid =
                                    namaErrorText.isEmpty() &&
                                            jenisErrorText.isEmpty() &&
                                            pemilikErrorText.isEmpty() &&
                                            umurErrorText.isEmpty()

                                if (!isValid) return@Button

                                if (isEdit) {
                                    viewModel.updateHewan { onSuccess() }
                                } else {
                                    viewModel.addHewan { onSuccess() }
                                }
                            }
                        ) {
                            Text(
                                if (isEdit) "Update" else "Simpan",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }
    }
}
