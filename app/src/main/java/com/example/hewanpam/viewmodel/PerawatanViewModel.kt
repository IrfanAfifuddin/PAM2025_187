package com.example.hewanpam.viewmodel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import com.example.hewanpam.data.model.Dokter
import com.example.hewanpam.data.model.Hewan
import com.example.hewanpam.data.model.Perawatan
import com.example.hewanpam.data.repository.DokterRepository
import com.example.hewanpam.data.repository.HewanRepository
import com.example.hewanpam.data.repository.LaporanRepository
import com.example.hewanpam.data.repository.PerawatanRepository
import com.example.hewanpam.data.model.Laporan
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.time.LocalDate

class PerawatanViewModel : ViewModel() {
    //hewan
    private val hewanRepository = HewanRepository()
    private val _hewanList = MutableStateFlow<List<Hewan>>(emptyList())
    val hewanList: StateFlow<List<Hewan>> = _hewanList
    var idHewan by mutableStateOf(0)

    //perawatan
    private val repository = PerawatanRepository()
    var selectedDokterId by mutableStateOf(0)
    var idPerawatan by mutableStateOf(0)

    var tanggal by mutableStateOf(LocalDate.now().toString())

    var keterangan by mutableStateOf("")
    var jenisPerawatan by mutableStateOf("")
    var selectedPerawatan: Perawatan? = null
    private val _perawatanList = MutableStateFlow<List<Perawatan>>(emptyList())
    val perawatanList: StateFlow<List<Perawatan>> = _perawatanList
    private val _detailPerawatan = MutableStateFlow<Perawatan?>(null)

    //dokter
    private val dokterRepository = DokterRepository()

    private val _dokterList = MutableStateFlow<List<Dokter>>(emptyList())
    val dokterList: StateFlow<List<Dokter>> = _dokterList

    //laporan
    private val laporanRepository = LaporanRepository()
    private val _laporanList = MutableStateFlow<List<Laporan>>(emptyList())
    val laporanList: StateFlow<List<Laporan>> = _laporanList

    private val _message = MutableStateFlow("")
    val message: StateFlow<String> = _message

    fun clearMessage() {
        _message.value = ""
    }

    fun reset() {
        idPerawatan = 0
        idHewan = 0
        selectedDokterId = 0

        tanggal = LocalDate.now().toString()
        keterangan = ""
        jenisPerawatan = ""

        selectedPerawatan = null
    }

    fun setEdit(p: Perawatan) {
        selectedPerawatan = p
        idPerawatan = p.perawatan_id
        idHewan = p.id_hewan
        selectedDokterId = p.dokter_id

        tanggal = p.tanggal_perawatan
        keterangan = p.keterangan
        jenisPerawatan = p.jenis_perawatan
    }

    fun add(onSuccess: () -> Unit) {
        viewModelScope.launch {
            try {
                val res = repository.addPerawatan(
                    idHewan,
                    selectedDokterId,
                    tanggal,
                    keterangan,
                    jenisPerawatan
                )

                if (res.status) {
                    onSuccess()
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun update(onSuccess: () -> Unit) {
        viewModelScope.launch {
            try {
                val res = repository.updatePerawatan(
                    idPerawatan = idPerawatan,
                    idHewan = idHewan,
                    idDokter = selectedDokterId,
                    tanggal = tanggal,
                    keterangan = keterangan,
                    jenisPerawatan = jenisPerawatan
                )

                if (res.status) {
                    loadPerawatan()
                    onSuccess()
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun delete(perawatanId: Int) {
        viewModelScope.launch {
            try {
                val res = repository.deletePerawatan(perawatanId)
                if (res.status) {
                    _message.value = "Data perawatan berhasil dihapus"
                    loadAllPerawatan()
                } else {
                    _message.value = "Gagal menghapus data perawatan"
                }
            } catch (e: Exception) {
                _message.value = "Terjadi kesalahan"
                e.printStackTrace()
            }
        }
    }

    fun loadHewan() {
        viewModelScope.launch {
            val response = hewanRepository.getHewan()
            if (response.status) {
                _hewanList.value = response.data ?: emptyList()
            }
        }
    }

    fun selectHewan(id: Int) {
        idHewan = id
        loadPerawatan()
    }

    fun loadPerawatan() {
        if (idHewan == 0) return

        viewModelScope.launch {
            val response = repository.getPerawatanByHewan(idHewan)
            if (response.status) {
                _perawatanList.value = response.data ?: emptyList()
            }
        }
    }

    fun loadDokter() {
        viewModelScope.launch {
            val response = dokterRepository.getDokter()
            if (response.status) {
                _dokterList.value = response.data ?: emptyList()
            }
        }
    }

    fun selectDokter(id: Int) {
        selectedDokterId = id
    }

    fun loadLaporan() {
        viewModelScope.launch {
            try {
                val res = laporanRepository.getLaporan()
                if (res.status) {
                    _laporanList.value = res.data ?: emptyList()
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun loadAllPerawatan() {
        viewModelScope.launch {
            try {
                val response = repository.getAllPerawatan()
                if (response.status) {
                    _perawatanList.value = response.data ?: emptyList()
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}

