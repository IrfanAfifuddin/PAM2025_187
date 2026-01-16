package com.example.hewanpam.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.hewanpam.data.repository.HewanRepository
import com.example.hewanpam.data.repository.LaporanRepository
import com.example.hewanpam.data.repository.PerawatanRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class DashboardViewModel : ViewModel() {
    //hewan
    private val hewanRepository = HewanRepository()
    private val _hewanCount = MutableStateFlow(0)
    val hewanCount: StateFlow<Int> = _hewanCount

    //perawatan
    private val perawatanRepository = PerawatanRepository()
    private val _perawatanCount = MutableStateFlow(0)
    val perawatanCount: StateFlow<Int> = _perawatanCount

    //laporan
    private val laporanRepository = LaporanRepository()
    private val _laporanCount = MutableStateFlow(0)
    val laporanCount: StateFlow<Int> = _laporanCount

    init {
        loadData()
    }

    fun loadData() {
        viewModelScope.launch {
            try {
                val hewanResponse = hewanRepository.getHewan()
                if (hewanResponse.status) {
                     _hewanCount.value = hewanResponse.data?.size ?: 0
                }

                val perawatanResponse = perawatanRepository.getAllPerawatan()
                if (perawatanResponse.status) {
                     _perawatanCount.value = perawatanResponse.data?.size ?: 0
                }

                val laporanResponse = laporanRepository.getLaporan()
                if (laporanResponse.status) {
                    _laporanCount.value = laporanResponse.data?.size ?: 0
                }

            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}
