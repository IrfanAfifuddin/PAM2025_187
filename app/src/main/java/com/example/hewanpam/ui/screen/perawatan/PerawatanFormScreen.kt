package com.example.hewanpam.ui.screen.perawatan

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.hewanpam.ui.common.GlassBackground
import com.example.hewanpam.viewmodel.PerawatanViewModel
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PerawatanFormScreen(
    onBack: () -> Unit,
    onSuccess: () -> Unit,
    viewModel: PerawatanViewModel = viewModel()
) {
    val hewanList by viewModel.hewanList.collectAsState()
    val message by viewModel.message.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }
    val dokterList by viewModel.dokterList.collectAsState()

    var expanded by remember { mutableStateOf(false) }
    var showDatePicker by remember { mutableStateOf(false) }
    var dokterExpanded by remember { mutableStateOf(false) }
    var dokterError by remember { mutableStateOf(false) }
    var tanggalError by remember { mutableStateOf(false) }
    var keteranganError by remember { mutableStateOf(false) }
    var jenisPerawatanError by remember { mutableStateOf(false) }

    val todayMillis = remember {
        LocalDate.now()
            .atStartOfDay(ZoneId.systemDefault())
            .toInstant()
            .toEpochMilli()
    }

    val datePickerState = rememberDatePickerState(
        initialSelectedDateMillis = todayMillis,
        selectableDates = object : SelectableDates {
            override fun isSelectableDate(utcTimeMillis: Long): Boolean {
                return utcTimeMillis >= todayMillis
            }
        }
    )

    LaunchedEffect(Unit) {
        viewModel.loadHewan()
        viewModel.loadDokter()
    }

    LaunchedEffect(hewanList) {
        if (viewModel.idHewan == 0 && hewanList.isNotEmpty()) {
            viewModel.idHewan = hewanList.first().id_hewan
        }
    }

    LaunchedEffect(message) {
        if (message.isNotEmpty()) {
            snackbarHostState.showSnackbar(message)
        }
    }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        GlassBackground()

        Scaffold(
            containerColor = Color.Transparent,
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
                        text = if (viewModel.selectedPerawatan == null) "Tambah Perawatan" else "Edit Perawatan",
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
                        ExposedDropdownMenuBox(
                            expanded = expanded,
                            onExpandedChange = { expanded = !expanded }
                        ) {
                            OutlinedTextField(
                                value = hewanList.firstOrNull {
                                    it.id_hewan == viewModel.idHewan
                                }?.nama_hewan ?: "Pilih Hewan",
                                onValueChange = {},
                                readOnly = true,
                                label = { Text("Hewan") },
                                modifier = Modifier
                                    .menuAnchor()
                                    .fillMaxWidth(),
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedContainerColor = Color.White.copy(alpha = 0.30f),
                                    unfocusedContainerColor = Color.White.copy(alpha = 0.30f),
                                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                                    unfocusedBorderColor = Color.White.copy(alpha = 0.5f)
                                ),
                                shape = RoundedCornerShape(16.dp),
                                trailingIcon = {
                                    ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
                                }
                            )

                            ExposedDropdownMenu(
                                expanded = expanded,
                                onDismissRequest = { expanded = false },
                                modifier = Modifier
                                    .background(
                                        color = Color.White.copy(alpha = 0.9f),
                                        shape = RoundedCornerShape(16.dp)
                                    )
                                    .border(
                                        width = 1.dp,
                                        color = Color.White.copy(alpha = 0.5f),
                                        shape = RoundedCornerShape(16.dp)
                                    )
                            ) {
                                hewanList.forEach { hewan ->
                                    DropdownMenuItem(
                                        text = {
                                            Text(
                                                text = hewan.nama_hewan,
                                                style = MaterialTheme.typography.bodyLarge,
                                                fontWeight = if (hewan.id_hewan == viewModel.idHewan) FontWeight.Bold else FontWeight.Normal
                                            )
                                        },
                                        onClick = {
                                            viewModel.idHewan = hewan.id_hewan
                                            expanded = false
                                        },
                                        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp)
                                    )
                                    if (hewan != hewanList.last()) {
                                        Divider(
                                            color = Color.Gray.copy(alpha = 0.2f),
                                            thickness = 0.5.dp,
                                            modifier = Modifier.padding(horizontal = 16.dp)
                                        )
                                    }
                                }
                            }
                        }

                        Spacer(Modifier.height(16.dp))

                        ExposedDropdownMenuBox(
                            expanded = dokterExpanded,
                            onExpandedChange = { dokterExpanded = !dokterExpanded }
                        ) {
                            OutlinedTextField(
                                value = dokterList.firstOrNull {
                                    it.dokter_id == viewModel.selectedDokterId
                                }?.nama_dokter ?: "Pilih Dokter",
                                onValueChange = {},
                                readOnly = true,
                                label = { Text("Dokter") },
                                isError = dokterError,
                                supportingText = {
                                    if (dokterError) Text("Dokter wajib dipilih")
                                },
                                modifier = Modifier
                                    .menuAnchor()
                                    .fillMaxWidth(),
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedContainerColor = Color.White.copy(alpha = 0.30f),
                                    unfocusedContainerColor = Color.White.copy(alpha = 0.30f),
                                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                                    unfocusedBorderColor = Color.White.copy(alpha = 0.5f)
                                ),
                                shape = RoundedCornerShape(16.dp),
                                trailingIcon = {
                                    ExposedDropdownMenuDefaults.TrailingIcon(expanded = dokterExpanded)
                                }
                            )

                            ExposedDropdownMenu(
                                expanded = dokterExpanded,
                                onDismissRequest = { dokterExpanded = false },
                                modifier = Modifier
                                    .background(
                                        color = Color.White.copy(alpha = 0.9f),
                                        shape = RoundedCornerShape(16.dp)
                                    )
                                    .border(
                                        width = 1.dp,
                                        color = Color.White.copy(alpha = 0.5f),
                                        shape = RoundedCornerShape(16.dp)
                                    )
                            ) {
                                dokterList.forEach { dokter ->
                                    DropdownMenuItem(
                                        text = {
                                            Text(
                                                text = dokter.nama_dokter,
                                                style = MaterialTheme.typography.bodyLarge,
                                                fontWeight = if (dokter.dokter_id == viewModel.selectedDokterId) FontWeight.Bold else FontWeight.Normal
                                            )
                                        },
                                        onClick = {
                                            viewModel.selectDokter(dokter.dokter_id)
                                            dokterExpanded = false
                                            dokterError = false
                                        },
                                        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp)
                                    )
                                    if (dokter != dokterList.last()) {
                                        Divider(
                                            color = Color.Gray.copy(alpha = 0.2f),
                                            thickness = 0.5.dp,
                                            modifier = Modifier.padding(horizontal = 16.dp)
                                        )
                                    }
                                }
                            }
                        }

                        Spacer(Modifier.height(8.dp))

                        OutlinedTextField(
                            value = viewModel.tanggal,
                            onValueChange = {},
                            label = { Text("Tanggal Perawatan") },
                            readOnly = true,
                            isError = tanggalError,
                            supportingText = {
                                if (tanggalError) {
                                    Text("Tanggal wajib dipilih")
                                }
                            },
                            trailingIcon = {
                                IconButton(onClick = { showDatePicker = true }) {
                                    Icon(
                                        imageVector = Icons.Default.DateRange,
                                        contentDescription = "Pilih Tanggal"
                                    )
                                }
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

                        OutlinedTextField(
                            value = viewModel.keterangan,
                            onValueChange = {
                                viewModel.keterangan = it
                                keteranganError = false
                            },
                            label = { Text("Keterangan") },
                            isError = keteranganError,
                            supportingText = {
                                if (keteranganError) Text("Keterangan wajib diisi")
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

                        OutlinedTextField(
                            value = viewModel.jenisPerawatan,
                            onValueChange = {
                                viewModel.jenisPerawatan = it
                                jenisPerawatanError = false
                            },
                            label = { Text("Jenis Perawatan") },
                            isError = jenisPerawatanError,
                            supportingText = {
                                if (jenisPerawatanError) Text("Jenis perawatan wajib diisi")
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

                        Spacer(Modifier.height(32.dp))

                        Button(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp),
                            shape = RoundedCornerShape(16.dp),
                            onClick = {
                                dokterError = viewModel.selectedDokterId == 0
                                tanggalError = viewModel.tanggal.isBlank()
                                keteranganError = viewModel.keterangan.isBlank()
                                jenisPerawatanError = viewModel.jenisPerawatan.isBlank()

                                val isValid =
                                    !dokterError &&
                                            !tanggalError &&
                                            !keteranganError &&
                                            !jenisPerawatanError

                                if (!isValid) return@Button

                                if (viewModel.selectedPerawatan == null) {
                                    viewModel.add { onSuccess() }
                                } else {
                                    viewModel.update { onSuccess() }
                                }
                            }
                        ) {
                            Text(
                                text = if (viewModel.selectedPerawatan == null) "Simpan" else "Update",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            if (showDatePicker) {
                DatePickerDialog(
                    onDismissRequest = { showDatePicker = false },
                    confirmButton = {
                        TextButton(onClick = {
                            val millis = datePickerState.selectedDateMillis
                            if (millis != null) {
                                viewModel.tanggal = Instant
                                    .ofEpochMilli(millis)
                                    .atZone(ZoneId.systemDefault())
                                    .toLocalDate()
                                    .toString()

                                tanggalError = false
                            }
                            showDatePicker = false
                        }) {
                            Text("OK")
                        }
                    },
                    dismissButton = {
                        TextButton(onClick = { showDatePicker = false }) {
                            Text("Batal")
                        }
                    }
                ) {
                    DatePicker(state = datePickerState)
                }
            }
        }
    }
}