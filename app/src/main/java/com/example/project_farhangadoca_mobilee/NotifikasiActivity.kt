package com.example.project_farhangadoca_mobilee

import android.content.Intent
import android.os.Bundle
import android.widget.SimpleAdapter
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.project_farhangadoca_mobilee.databinding.ActivityNotifikasiBinding
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * Halaman Notifikasi.
 * Komponen: ListView (SimpleAdapter), Text, Image.
 * Data diambil dari riwayat pesanan lokal (OrderRepository) + notifikasi info aplikasi.
 * Alur: ikon lonceng di Beranda/Menu -> Notifikasi -> klik -> halaman Pesanan / Promo.
 */
class NotifikasiActivity : AppCompatActivity() {

    private lateinit var binding: ActivityNotifikasiBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityNotifikasiBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.toolbarNotifikasi) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, 0)
            insets
        }

        setSupportActionBar(binding.toolbarNotifikasi)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.toolbarNotifikasi.setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }
    }

    override fun onResume() {
        super.onResume()
        loadNotifications() // muat ulang agar status pesanan terbaru ikut tampil
    }

    private fun loadNotifications() {
        val orders = OrderRepository(this).getOrders()
        val timeFormat = SimpleDateFormat("dd MMM yyyy, HH:mm", Locale.forLanguageTag("id-ID"))

        val rows = mutableListOf<Map<String, String>>()
        orders.forEach { order ->
            rows.add(
                mapOf(
                    "title" to "Pesanan ${order.productName}",
                    "desc" to "Status: ${order.status} · ${order.paymentMethod}",
                    "time" to timeFormat.format(Date(order.createdAt))
                )
            )
        }
        val orderCount = rows.size
        rows.add(
            mapOf(
                "title" to "Promo minggu ini sudah tersedia",
                "desc" to "Cek diskon dan voucher terbaru di halaman Promo & Poin.",
                "time" to "Info Gadoca"
            )
        )
        rows.add(
            mapOf(
                "title" to "Selamat datang di Gadoca!",
                "desc" to "Pesan kopi favoritmu dan kumpulkan poin di setiap kunjungan.",
                "time" to "Info Gadoca"
            )
        )

        binding.lvNotifikasi.adapter = SimpleAdapter(
            this,
            rows,
            R.layout.item_notifikasi,
            arrayOf("title", "desc", "time"),
            intArrayOf(R.id.tvNotifTitle, R.id.tvNotifDesc, R.id.tvNotifTime)
        )
        binding.lvNotifikasi.setOnItemClickListener { _, _, position, _ ->
            val target = if (position < orderCount) OrderActivity::class.java else PromoActivity::class.java
            startActivity(Intent(this, target))
        }
    }
}
