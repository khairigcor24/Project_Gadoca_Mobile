package com.example.project_farhangadoca_mobilee

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.project_farhangadoca_mobilee.data.model.MenuModel
import com.example.project_farhangadoca_mobilee.databinding.ItemKatalogBinding
import java.text.NumberFormat
import java.util.Locale

/** Adapter RecyclerView untuk daftar menu dari API. */
class KatalogAdapter(
    private val onItemClick: (MenuModel) -> Unit
) : RecyclerView.Adapter<KatalogAdapter.KatalogViewHolder>() {

    private var menus: List<MenuModel> = emptyList()

    inner class KatalogViewHolder(val binding: ItemKatalogBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): KatalogViewHolder {
        val binding = ItemKatalogBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return KatalogViewHolder(binding)
    }

    override fun onBindViewHolder(holder: KatalogViewHolder, position: Int) {
        val menu = menus[position]
        holder.binding.tvKatalogName.text = menu.nama_menu
        holder.binding.tvKatalogCategory.text = menu.kategori
        holder.binding.tvKatalogDesc.text = menu.deskripsi.orEmpty()
        holder.binding.tvKatalogPrice.text =
            NumberFormat.getCurrencyInstance(Locale.forLanguageTag("id-ID")).format(menu.harga)
        holder.binding.root.setOnClickListener { onItemClick(menu) }
    }

    override fun getItemCount(): Int = menus.size

    fun submitList(newMenus: List<MenuModel>) {
        menus = newMenus
        notifyDataSetChanged()
    }
}
