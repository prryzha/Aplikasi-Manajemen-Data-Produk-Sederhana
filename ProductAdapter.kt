package com.example.initugas

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.snackbar.Snackbar

class ProductAdapter(private val data: MutableList<Product>) :
    RecyclerView.Adapter<ProductAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvNama: TextView = view.findViewById(R.id.tvNamaProduk)
        val tvKategori: TextView = view.findViewById(R.id.tvKategoriProduk)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_product, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val produk = data[position]
        holder.tvNama.text = produk.nama
        holder.tvKategori.text = produk.kategori

        holder.itemView.setOnClickListener {
            Snackbar.make(
                holder.itemView,
                "Kamu memilih ${produk.nama} (${produk.kategori})",
                Snackbar.LENGTH_SHORT
            ).show()
        }
    }

    override fun getItemCount(): Int = data.size

    fun tambahProduk(produk: Product) {
        data.add(produk)
        notifyItemInserted(data.size - 1)
    }
}