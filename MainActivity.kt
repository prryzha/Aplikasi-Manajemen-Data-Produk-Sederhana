package com.example.initugas

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var spinner: Spinner
    private lateinit var editText: EditText
    private lateinit var btnTambah: Button
    private lateinit var listView: ListView
    private lateinit var recyclerView: RecyclerView

    private lateinit var listAdapter: ArrayAdapter<String>
    private lateinit var recyclerAdapter: ProductAdapter

    private val dataListView = mutableListOf<String>()
    private val dataRecycler = mutableListOf<Product>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        spinner = findViewById(R.id.spinnerKategori)
        editText = findViewById(R.id.editNamaProduk)
        btnTambah = findViewById(R.id.btnTambah)
        listView = findViewById(R.id.listViewProduk)
        recyclerView = findViewById(R.id.recyclerViewProduk)

        // ===== Spinner =====
        val kategori = arrayOf("Elektronik", "Pakaian", "Makanan", "Minuman")
        val spinnerAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, kategori)
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = spinnerAdapter

        // ===== ListView =====
        listAdapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, dataListView)
        listView.adapter = listAdapter

        listView.setOnItemClickListener { _, _, position, _ ->
            val item = dataListView[position]
            Toast.makeText(this, "Kamu klik: $item", Toast.LENGTH_SHORT).show()
        }

        // ===== RecyclerView =====
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerAdapter = ProductAdapter(dataRecycler)
        recyclerView.adapter = recyclerAdapter

        // ===== Tombol Tambah =====
        btnTambah.setOnClickListener {
            val nama = editText.text.toString()
            val kategoriDipilih = spinner.selectedItem.toString()

            if (nama.isEmpty()) {
                Toast.makeText(this, "Nama produk tidak boleh kosong", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Tambahkan ke ListView
            dataListView.add("$nama ($kategoriDipilih)")
            listAdapter.notifyDataSetChanged()

            // Tambahkan ke RecyclerView
            val produkBaru = Product(nama, kategoriDipilih)
            recyclerAdapter.tambahProduk(produkBaru)

            // Kosongkan input dan tampilkan snackbar
            editText.text.clear()
            Toast.makeText(this, "Produk '$nama' berhasil ditambahkan!", Toast.LENGTH_SHORT).show()
        }
    }
}