package ui

import dao.BarangDao
import javax.swing.*
import javax.swing.table.DefaultTableModel

class LaporanForm : JFrame("Laporan Stok Akhir") {

    init {
        val model = DefaultTableModel(
            arrayOf("Kode","Nama","Stok"),0
        )
        val table = JTable(model)

        BarangDao().getAll().forEach {
            model.addRow(arrayOf(it.kode,it.nama,it.stok))
        }

        add(JScrollPane(table))
        setSize(400,300)
        setLocationRelativeTo(null)
        isVisible = true
    }
}
