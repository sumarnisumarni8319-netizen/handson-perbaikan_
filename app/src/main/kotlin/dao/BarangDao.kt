package dao

import database.Database
import model.Barang

class BarangDao {

    fun insert(b: Barang) {
        val sql = "INSERT INTO barang(kode,nama,satuan,stok) VALUES (?,?,?,?)"
        Database.connect().prepareStatement(sql).use {
            it.setString(1, b.kode)
            it.setString(2, b.nama)
            it.setString(3, b.satuan)
            it.setInt(4, b.stok)
            it.executeUpdate()
        }
    }

    fun getAll(): List<Barang> {
        val list = mutableListOf<Barang>()
        val rs = Database.connect().createStatement().executeQuery("SELECT * FROM barang")
        while (rs.next()) {
            list.add(
                Barang(
                    rs.getInt("id"),
                    rs.getString("kode"),
                    rs.getString("nama"),
                    rs.getString("satuan"),
                    rs.getInt("stok")
                )
            )
        }
        return list
    }

    fun delete(id: Int) {
        val sql = "DELETE FROM barang WHERE id=?"
        Database.connect().prepareStatement(sql).use {
            it.setInt(1, id)
            it.executeUpdate()
        }
    }

    fun updateStok(kode: String, jumlah: Int, jenis: String) {
        val op = if (jenis == "MASUK") "+" else "-"
        val sql = "UPDATE barang SET stok = stok $op ? WHERE kode=?"
        Database.connect().prepareStatement(sql).use {
            it.setInt(1, jumlah)
            it.setString(2, kode)
            it.executeUpdate()
        }
    }
}
