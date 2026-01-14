package dao

import database.Database
import model.Transaksi

class TransaksiDao {

    fun insert(t: Transaksi) {
        val sql = """
            INSERT INTO transaksi(kode_barang,tanggal,jenis,jumlah,no_dokumen)
            VALUES (?,?,?,?,?)
        """
        Database.connect().prepareStatement(sql).use {
            it.setString(1, t.kodeBarang)
            it.setString(2, t.tanggal)
            it.setString(3, t.jenis)
            it.setInt(4, t.jumlah)
            it.setString(5, t.noDokumen)
            it.executeUpdate()
        }
    }
}
