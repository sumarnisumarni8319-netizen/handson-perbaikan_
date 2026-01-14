package model

data class Barang(
    val id: Int = 0,
    val kode: String,
    val nama: String,
    val satuan: String,
    val stok: Int
)
