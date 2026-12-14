package com.example.project_farhangadoca_mobilee

import android.os.Bundle
import android.widget.SimpleAdapter
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.project_farhangadoca_mobilee.databinding.ActivityPromoBinding
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.tabs.TabLayout

/**
 * Halaman Promo & Poin.
 * Komponen: Tabbar (TabLayout), ListView (SimpleAdapter), Dialog.
 * Alur: Beranda (kartu promo) / Profil -> Promo -> pilih tab -> klik item -> Dialog detail.
 */
class PromoActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPromoBinding

    private data class PromoItem(val title: String, val description: String, val badge: String)

    // Data tiap tab (index tab -> daftar item)
    private val tabData = listOf(
        listOf(
            PromoItem("Diskon 20% Kopi Susu", "Berlaku setiap Senin–Kamis, 08.00–11.00", "20%"),
            PromoItem("Beli 2 Gratis 1 Pastry", "Khusus Butterscotch dan Croissant", "B2G1"),
            PromoItem("Happy Hour Gadoca", "Semua minuman dingin lebih hemat sore hari", "Sore"),
            PromoItem("Promo Mahasiswa", "Tunjukkan KTM untuk potongan Rp5.000", "KTM")
        ),
        listOf(
            PromoItem("GADOCAHEMAT", "Potongan Rp10.000 min. belanja Rp50.000", "Rp10rb"),
            PromoItem("NGOPIPAGI", "Potongan 15% sebelum pukul 10.00", "15%"),
            PromoItem("TEMANBARU", "Voucher pengguna baru, sekali pakai", "Baru")
        ),
        listOf(
            PromoItem("Es Kopi Gula Aren Gratis", "Tukar dengan 250 poin", "250 pt"),
            PromoItem("Upgrade ke Large", "Tukar dengan 80 poin", "80 pt"),
            PromoItem("Tumbler Gadoca", "Tukar dengan 1.200 poin", "1200 pt")
        )
    )

    private val tabInfo = listOf(
        "Promo yang sedang berlangsung",
        "Voucher yang bisa kamu pakai saat checkout",
        "Poinmu saat ini: 420 pt · tukar dengan hadiah"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityPromoBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.toolbarPromo) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, 0)
            insets
        }

        setSupportActionBar(binding.toolbarPromo)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.toolbarPromo.setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }

        // Ganti isi ListView setiap kali tab berganti
        binding.tabPromo.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab?) {
                showTab(tab?.position ?: 0)
            }

            override fun onTabUnselected(tab: TabLayout.Tab?) = Unit
            override fun onTabReselected(tab: TabLayout.Tab?) = Unit
        })

        showTab(0)
    }

    private fun showTab(position: Int) {
        val items = tabData.getOrElse(position) { emptyList() }
        binding.tvPromoInfo.text = tabInfo.getOrElse(position) { "" }

        val rows = items.map {
            mapOf("title" to it.title, "description" to it.description, "badge" to it.badge)
        }
        binding.lvPromo.adapter = SimpleAdapter(
            this,
            rows,
            R.layout.item_list_promo,
            arrayOf("title", "description", "badge"),
            intArrayOf(R.id.tvPromoTitle, R.id.tvPromoDesc, R.id.tvPromoBadge)
        )
        binding.lvPromo.setOnItemClickListener { _, _, index, _ ->
            showPromoDialog(items[index], isPointReward = position == 2)
        }
    }

    private fun showPromoDialog(item: PromoItem, isPointReward: Boolean) {
        MaterialAlertDialogBuilder(this)
            .setTitle(item.title)
            .setMessage("${item.description}\n\nKode/Nilai: ${item.badge}")
            .setNegativeButton("Tutup", null)
            .setPositiveButton(if (isPointReward) "Tukar" else "Gunakan") { _, _ ->
                Toast.makeText(
                    this,
                    if (isPointReward) "${item.title} berhasil ditukar!" else "${item.title} disimpan untuk checkout.",
                    Toast.LENGTH_SHORT
                ).show()
            }
            .show()
    }
}
