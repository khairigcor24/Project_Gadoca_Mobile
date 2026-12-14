package com.example.project_farhangadoca_mobilee

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.project_farhangadoca_mobilee.data.api.SupabaseClient
import com.example.project_farhangadoca_mobilee.data.model.MenuModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlin.coroutines.cancellation.CancellationException

/** Tiga kemungkinan state layar Katalog. */
sealed interface KatalogUiState {
    data object Loading : KatalogUiState
    data class Success(val menus: List<MenuModel>) : KatalogUiState
    data class Error(val message: String) : KatalogUiState
}

/**
 * STATE MANAGEMENT: ViewModel + StateFlow.
 * - ViewModel menyimpan state di luar Activity, jadi data TIDAK hilang saat layar diputar.
 * - Activity hanya "mengamati" (collect) uiState lalu menggambar ulang UI sesuai state.
 * - Request API (Retrofit -> Supabase) berjalan di viewModelScope + Dispatchers.IO.
 */
class KatalogViewModel : ViewModel() {

    private val _uiState = MutableStateFlow<KatalogUiState>(KatalogUiState.Loading)
    val uiState: StateFlow<KatalogUiState> = _uiState.asStateFlow()

    init {
        loadMenus()
    }

    fun loadMenus() {
        _uiState.value = KatalogUiState.Loading
        viewModelScope.launch {
            _uiState.value = try {
                val menus = withContext(Dispatchers.IO) { SupabaseClient.apiService.getMenus() }
                KatalogUiState.Success(menus)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                KatalogUiState.Error(e.message ?: "Terjadi kesalahan jaringan.")
            }
        }
    }
}
