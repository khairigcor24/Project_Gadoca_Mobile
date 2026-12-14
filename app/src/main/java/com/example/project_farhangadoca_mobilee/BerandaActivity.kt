package com.example.project_farhangadoca_mobilee

import android.content.Intent
import android.os.Bundle
import android.widget.SimpleAdapter
import java.text.DateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.project_farhangadoca_mobilee.databinding.ActivityBerandaBinding

class BerandaActivity : AppCompatActivity() {

    private lateinit var binding: ActivityBerandaBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityBerandaBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val locale = Locale.forLanguageTag("id-ID")
        binding.tvHomeDate.text = DateFormat.getDateInstance(DateFormat.FULL, locale).format(Date())
        val greeting = when (Calendar.getInstance().get(Calendar.HOUR_OF_DAY)) {
            in 4..10 -> "pagi"
            in 11..14 -> "siang"
            in 15..17 -> "sore"
            else -> "malam"
        }
        binding.tvGreeting.text = "Selamat $greeting!"

        // Populate Grid using SimpleAdapter
        val favorites = listOf(
            FavoriteMenu("Es Kopi Gula Aren", "Kopi", 28000, R.drawable.busta),
            FavoriteMenu("Cappuccino", "Kopi", 30000, R.drawable.bica),
            FavoriteMenu("Butter Croissant", "Pastry", 24000, R.drawable.buter),
            FavoriteMenu("Matcha Latte", "Minuman", 32000, R.drawable.dark)
        )
        val menuData = favorites.map {
            mapOf("title" to it.name, "price" to "Rp%,d".format(it.price).replace(',', '.'))
        }
        val simpleAdapter = SimpleAdapter(
            this,
            menuData,
            R.layout.item_grid_menu,
            arrayOf("title", "price"),
            intArrayOf(R.id.tvGridTitle, R.id.tvGridSubtitle)
        )
        binding.gridFavorites.adapter = simpleAdapter
        // Klik item GridView -> halaman Detail Menu
        binding.gridFavorites.setOnItemClickListener { _, _, position, _ ->
            val item = favorites[position]
            startActivity(
                DetailMenuActivity.createIntent(
                    context = this,
                    name = item.name,
                    category = item.category,
                    description = "",
                    price = item.price,
                    imageResId = item.imageResId
                )
            )
        }

        // Kartu promo -> halaman Promo & Poin (TabLayout + ListView)
        binding.cardHomePromo.setOnClickListener {
            startActivity(Intent(this, PromoActivity::class.java))
        }
        binding.tvBrowseMenu.setOnClickListener { openMenu() }
        binding.tvSeeAllFavorites.setOnClickListener { openMenu() }
        binding.ivNotification.setOnClickListener {
            startActivity(Intent(this, NotifikasiActivity::class.java))
        }

        // Bottom Navigation: Click Menu Tab -> Navigate to MenuActivity
        binding.tabMenu.setOnClickListener {
            val intent = Intent(this, MenuActivity::class.java)
            startActivity(intent)
            finish()
        }

        // Bottom Navigation: Click Akun Tab -> Navigate to DeveloperProfileActivity
        binding.tabAkun.setOnClickListener {
            val intent = Intent(this, DeveloperProfileActivity::class.java)
            startActivity(intent)
        }

        binding.tabPesanan.setOnClickListener {
            startActivity(Intent(this, OrderActivity::class.java))
        }
    }

    private fun openMenu() {
        startActivity(Intent(this, MenuActivity::class.java))
        finish()
    }

    private data class FavoriteMenu(
        val name: String,
        val category: String,
        val price: Int,
        val imageResId: Int
    )
}
