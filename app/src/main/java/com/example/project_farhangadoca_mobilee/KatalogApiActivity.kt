package com.example.project_farhangadoca_mobilee

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.project_farhangadoca_mobilee.databinding.ActivityKatalogApiBinding
import kotlinx.coroutines.launch

/**
 * Halaman Katalog Online.
 * Komponen: API/Network (Retrofit), State Management (ViewModel + StateFlow),
 * RecyclerView, ProgressBar, Button.
 * Alur: Dashboard Admin / Profil -> Katalog -> klik item -> Detail Menu.
 */
class KatalogApiActivity : AppCompatActivity() {

    private lateinit var binding: ActivityKatalogApiBinding
    private val viewModel: KatalogViewModel by viewModels()
    private lateinit var adapter: KatalogAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityKatalogApiBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.toolbarKatalog) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, 0)
            insets
        }

        setSupportActionBar(binding.toolbarKatalog)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.toolbarKatalog.setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }

        adapter = KatalogAdapter { menu ->
            startActivity(
                DetailMenuActivity.createIntent(
                    context = this,
                    name = menu.nama_menu,
                    category = menu.kategori,
                    description = menu.deskripsi.orEmpty(),
                    price = menu.harga
                )
            )
        }
        binding.rvKatalog.layoutManager = LinearLayoutManager(this)
        binding.rvKatalog.adapter = adapter

        binding.btnKatalogRetry.setOnClickListener { viewModel.loadMenus() }

        // Amati state dari ViewModel selama Activity terlihat (STARTED)
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect { state -> render(state) }
            }
        }
    }

    private fun render(state: KatalogUiState) {
        binding.progressKatalog.visibility = View.GONE
        binding.rvKatalog.visibility = View.GONE
        binding.layoutKatalogError.visibility = View.GONE

        when (state) {
            is KatalogUiState.Loading -> {
                binding.progressKatalog.visibility = View.VISIBLE
                binding.tvKatalogStatus.text = "Memuat menu dari server..."
            }
            is KatalogUiState.Success -> {
                if (state.menus.isEmpty()) {
                    binding.layoutKatalogError.visibility = View.VISIBLE
                    binding.tvKatalogError.text =
                        "Belum ada menu di server.\nTambahkan lewat Dashboard Admin › Kelola Menu."
                } else {
                    binding.rvKatalog.visibility = View.VISIBLE
                    adapter.submitList(state.menus)
                }
                binding.tvKatalogStatus.text = "${state.menus.size} menu dari Supabase"
            }
            is KatalogUiState.Error -> {
                binding.layoutKatalogError.visibility = View.VISIBLE
                binding.tvKatalogError.text = "Gagal memuat menu.\n${state.message}"
                binding.tvKatalogStatus.text = "Periksa koneksi internet"
            }
        }
    }
}
