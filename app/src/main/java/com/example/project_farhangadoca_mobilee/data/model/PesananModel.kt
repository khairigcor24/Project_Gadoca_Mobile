package com.example.project_farhangadoca_mobilee.data.model

import com.google.gson.annotations.SerializedName

data class PesananModel(
    val id: Int? = null,
    val nama_pemesan: String,
    // Nama kolom di tabel Supabase adalah "nama_menu"
    @SerializedName("nama_menu")
    val menu_pesanan: String,
    val jumlah: Int,
    val total_harga: Int,
    val status: String,
    val created_at: String? = null
)
