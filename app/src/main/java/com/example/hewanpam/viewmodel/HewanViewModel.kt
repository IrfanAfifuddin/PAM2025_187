package com.example.hewanpam.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.hewanpam.data.model.Hewan
import com.example.hewanpam.data.repository.HewanRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import java.time.LocalDate

class HewanViewModel : ViewModel() {
    //hewan
    private val repository = HewanRepository()
    var idHewan by mutableStateOf(0)
        private set
    var namaHewan by mutableStateOf("")
    var jenisHewan by mutableStateOf("")
    var jenisKelamin by mutableStateOf("Jantan")
    var umur by mutableStateOf(0)
    var pemilik by mutableStateOf("")
    var statusHewan by mutableStateOf("Aktif")
    var tanggalMasuk by mutableStateOf("")
    var selectedHewan: Hewan? = null

    //list
    private val _hewanList = MutableStateFlow<List<Hewan>>(emptyList())
    val hewanList: StateFlow<List<Hewan>> = _hewanList

    private val _message = MutableStateFlow("")
    val message: StateFlow<String> = _message

    //detail
    private val _detailHewan = MutableStateFlow<Hewan?>(null)
    val detailHewan: StateFlow<Hewan?> = _detailHewan

    fun loadHewan() {
        viewModelScope.launch {
            try {
                val response = repository.getHewan()
                if (response.status) {
                    _hewanList.value = response.data ?: emptyList()
                } else {
                    _message.value = response.message
                }
            } catch (e: Exception) {
                _message.value = "Gagal memuat data"
            }
        }
    }

    fun resetForm() {
        idHewan = 0
        namaHewan = ""
        jenisHewan = ""
        jenisKelamin = "Jantan"
        umur = 0
        pemilik = ""
        statusHewan = "Aktif"
        tanggalMasuk = LocalDate.now().toString()
        selectedHewan = null
    }

    fun setEditHewan(hewan: Hewan) {
        selectedHewan = hewan
        idHewan = hewan.id_hewan
        namaHewan = hewan.nama_hewan
        jenisHewan = hewan.jenis_hewan
        jenisKelamin = hewan.jenis_kelamin
        umur = hewan.umur
        pemilik = hewan.pemilik
        statusHewan = hewan.status_hewan
        tanggalMasuk = hewan.tanggal_masuk
    }

    fun addHewan(onSuccess: () -> Unit) {
        viewModelScope.launch {
            try {
                val response = repository.addHewan(
                    namaHewan,
                    jenisHewan,
                    jenisKelamin,
                    umur,
                    pemilik,
                    statusHewan,
                    tanggalMasuk
                )
                _message.value = response.message

                if (response.status) {
                    loadHewan()
                    resetForm()
                    onSuccess()
                }
            } catch (e: Exception) {
                _message.value = "Gagal menyimpan data"
            }
        }
    }

    fun updateHewan(onSuccess: () -> Unit) {
        viewModelScope.launch {
            try {
                val response = repository.updateHewan(
                    idHewan,
                    namaHewan,
                    jenisHewan,
                    jenisKelamin,
                    umur,
                    pemilik,
                    statusHewan,
                    tanggalMasuk
                )
                _message.value = response.message

                if (response.status) {
                    loadHewan()
                    resetForm()
                    onSuccess()
                }
            } catch (e: Exception) {
                _message.value = "Gagal update data"
            }
        }
    }

    fun deleteHewan(id: Int) {
        viewModelScope.launch {
            try {
                val response = repository.deleteHewan(id)
                _message.value = response.message
                if (response.status) {
                    _message.value = "Data berhasil dihapus"
                    loadHewan()
                }
            } catch (e: Exception) {
                _message.value = "Gagal hapus data"
            }
        }
    }

    fun getDetailHewan(id: Int) {
        viewModelScope.launch {
            try {
                val response = repository.getDetailHewan(id)
                if (response.status) {
                    _detailHewan.value = response.data
                } else {
                    _message.value = response.message
                }
            } catch (e: Exception) {
                _message.value = "Gagal memuat detail hewan"
            }
        }
    }

    fun clearMessage() {
        _message.value = ""
    }
}
