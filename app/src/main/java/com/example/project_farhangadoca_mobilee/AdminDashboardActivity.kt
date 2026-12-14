package com.example.project_farhangadoca_mobilee

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.project_farhangadoca_mobilee.databinding.ActivityAdminDashboardBinding

/**
 * Halaman Dashboard Admin.
 * Komponen: Card, Text, Image, Navigation (Intent ke halaman CRUD).
 * Alur: Profil -> Dashboard Admin -> Kelola Menu / Kelola Pesanan / Katalog Online.
 */
class AdminDashboardActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAdminDashboardBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityAdminDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.toolbarAdmin) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, 0)
            insets
        }

        setSupportActionBar(binding.toolbarAdmin)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.toolbarAdmin.setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }

        binding.cardKelolaMenu.setOnClickListener {
            startActivity(Intent(this, MenuCrudActivity::class.java))
        }
        binding.cardKelolaPesanan.setOnClickListener {
            startActivity(Intent(this, PesananCrudActivity::class.java))
        }
        binding.cardKatalogApi.setOnClickListener {
            startActivity(Intent(this, KatalogApiActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()
        // Ringkasan dari data pesanan lokal
        val orders = OrderRepository(this).getOrders()
        val confirmed = orders.count { it.status == OrderRepository.STATUS_CONFIRMED }
        binding.tvAdminOrderCount.text = "${orders.size} pesanan"
        binding.tvAdminOrderDetail.text =
            "${orders.size - confirmed} menunggu · $confirmed dikonfirmasi"
    }
}
