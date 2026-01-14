package model

data class Transaksi(
    val id: Int = 0,
    val kodeBarang: String,
    val tanggal: String,
    val jenis: String,
    val jumlah: Int,
    val noDokumen: String
)
