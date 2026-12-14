package com.example.project_farhangadoca_mobilee

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.project_farhangadoca_mobilee.databinding.ActivityDetailMenuBinding
import com.example.project_farhangadoca_mobilee.databinding.BottomSheetCustomizeBinding
import com.google.android.material.bottomsheet.BottomSheetDialog
import java.text.NumberFormat
import java.util.Locale

/**
 * Halaman Detail Menu.
 * Komponen: Image, Text, Card, Button, Bottom Sheet (BottomSheetDialog).
 * Alur: Menu/Beranda/Katalog -> DetailMenu -> (Bottom Sheet atur pesanan) -> OrderActivity (checkout)
 */
class DetailMenuActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailMenuBinding

    private var menuName = ""
    private var menuCategory = ""
    private var menuDescription = ""
    private var basePrice = 0
    private var imageResId = R.drawable.gambargadoca

    // State pilihan pengguna (diubah lewat Bottom Sheet)
    private var size = SIZE_REGULAR
    private var sugar = "Normal"
    private var quantity = 1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityDetailMenuBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.toolbarDetail) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, 0)
            insets
        }
        ViewCompat.setOnApplyWindowInsetsListener(binding.detailActionBar) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(v.paddingLeft, v.paddingTop, v.paddingRight, systemBars.bottom + dp(16))
            insets
        }

        setSupportActionBar(binding.toolbarDetail)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.toolbarDetail.setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }

        // Ambil data menu yang dikirim lewat Intent
        menuName = intent.getStringExtra(EXTRA_NAME).orEmpty().ifBlank { "Menu Gadoca" }
        menuCategory = intent.getStringExtra(EXTRA_CATEGORY).orEmpty().ifBlank { "Menu" }
        menuDescription = intent.getStringExtra(EXTRA_DESCRIPTION).orEmpty()
        basePrice = intent.getIntExtra(EXTRA_PRICE, 0)
        imageResId = intent.getIntExtra(EXTRA_IMAGE, R.drawable.gambargadoca)

        binding.tvDetailName.text = menuName
        binding.tvDetailCategory.text = menuCategory
        binding.tvDetailPrice.text = formatRupiah(basePrice)
        binding.tvDetailDesc.text = menuDescription.ifBlank {
            "Diracik barista Gadoca dari bahan pilihan. Atur ukuran, tingkat gula, dan jumlah sesuai seleramu."
        }
        binding.ivDetailImage.setImageResource(imageResId)

        binding.btnCustomize.setOnClickListener { showCustomizeSheet() }
        binding.cardCustomSummary.setOnClickListener { showCustomizeSheet() }
        binding.btnOrderNow.setOnClickListener { orderNow() }

        updateSummary()
    }

    private fun unitPrice(selectedSize: String = size): Int =
        basePrice + if (selectedSize == SIZE_LARGE) LARGE_EXTRA_PRICE else 0

    private fun updateSummary() {
        binding.tvCustomSummary.text = "$size · Gula ${sugar.lowercase()} · $quantity item"
        binding.btnOrderNow.text = "Pesan · ${formatRupiah(unitPrice() * quantity)}"
    }

    /** Menampilkan Bottom Sheet untuk memilih ukuran, gula, dan jumlah. */
    private fun showCustomizeSheet() {
        val dialog = BottomSheetDialog(this)
        val sheet = BottomSheetCustomizeBinding.inflate(layoutInflater)
        dialog.setContentView(sheet.root)

        // Salinan sementara, baru disimpan saat tombol "Simpan Pilihan" ditekan
        var tempSize = size
        var tempSugar = sugar
        var tempQty = quantity

        sheet.tvSheetTitle.text = "Atur $menuName"
        sheet.rgSize.check(if (size == SIZE_LARGE) R.id.rbSizeLarge else R.id.rbSizeRegular)
        sheet.rgSugar.check(
            when (sugar) {
                "Sedikit" -> R.id.rbSugarLess
                "Tanpa" -> R.id.rbSugarNone
                else -> R.id.rbSugarNormal
            }
        )

        fun refreshSheet() {
            sheet.tvSheetQty.text = tempQty.toString()
            sheet.tvSheetTotal.text = "Total: ${formatRupiah(unitPrice(tempSize) * tempQty)}"
            sheet.btnQtyMinus.isEnabled = tempQty > 1
        }

        sheet.rgSize.setOnCheckedChangeListener { _, checkedId ->
            tempSize = if (checkedId == R.id.rbSizeLarge) SIZE_LARGE else SIZE_REGULAR
            refreshSheet()
        }
        sheet.rgSugar.setOnCheckedChangeListener { _, checkedId ->
            tempSugar = when (checkedId) {
                R.id.rbSugarLess -> "Sedikit"
                R.id.rbSugarNone -> "Tanpa"
                else -> "Normal"
            }
        }
        sheet.btnQtyMinus.setOnClickListener {
            if (tempQty > 1) tempQty--
            refreshSheet()
        }
        sheet.btnQtyPlus.setOnClickListener {
            if (tempQty < MAX_QTY) tempQty++
            refreshSheet()
        }
        sheet.btnSheetApply.setOnClickListener {
            size = tempSize
            sugar = tempSugar
            quantity = tempQty
            updateSummary()
            dialog.dismiss()
        }

        refreshSheet()
        dialog.show()
    }

    /** Kirim pilihan ke halaman checkout (OrderActivity). */
    private fun orderNow() {
        val orderName = if (quantity > 1) "$menuName x$quantity" else menuName
        startActivity(
            Intent(this, OrderActivity::class.java).apply {
                putExtra(OrderActivity.EXTRA_PRODUCT_NAME, orderName)
                putExtra(
                    OrderActivity.EXTRA_PRODUCT_DESCRIPTION,
                    "$menuCategory · $size · Gula ${sugar.lowercase()}"
                )
                putExtra(OrderActivity.EXTRA_PRODUCT_PRICE, unitPrice() * quantity)
                putExtra(OrderActivity.EXTRA_PRODUCT_IMAGE, imageResId)
            }
        )
    }

    private fun formatRupiah(amount: Int): String =
        NumberFormat.getCurrencyInstance(Locale.forLanguageTag("id-ID")).format(amount)

    private fun dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()

    companion object {
        const val EXTRA_NAME = "extra_detail_name"
        const val EXTRA_CATEGORY = "extra_detail_category"
        const val EXTRA_DESCRIPTION = "extra_detail_description"
        const val EXTRA_PRICE = "extra_detail_price"
        const val EXTRA_IMAGE = "extra_detail_image"

        private const val SIZE_REGULAR = "Regular"
        private const val SIZE_LARGE = "Large"
        private const val LARGE_EXTRA_PRICE = 5000
        private const val MAX_QTY = 10

        /** Helper agar halaman lain cukup memanggil satu fungsi untuk membuka detail. */
        fun createIntent(
            context: Context,
            name: String,
            category: String,
            description: String,
            price: Int,
            imageResId: Int = R.drawable.gambargadoca
        ): Intent = Intent(context, DetailMenuActivity::class.java).apply {
            putExtra(EXTRA_NAME, name)
            putExtra(EXTRA_CATEGORY, category)
            putExtra(EXTRA_DESCRIPTION, description)
            putExtra(EXTRA_PRICE, price)
            putExtra(EXTRA_IMAGE, imageResId)
        }
    }
}
