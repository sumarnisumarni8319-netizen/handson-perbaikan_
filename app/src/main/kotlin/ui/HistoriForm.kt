package ui

import database.Database
import javax.swing.*
import javax.swing.table.DefaultTableModel

class HistoriForm(kode: String) : JFrame("Histori $kode") {

    init {
        val model = DefaultTableModel(
            arrayOf("Tanggal","Jenis","Jumlah","No Dokumen"),0
        )
        val table = JTable(model)

        val rs = Database.connect().createStatement()
            .executeQuery("SELECT * FROM transaksi WHERE kode_barang='$kode'")
        while (rs.next()) {
            model.addRow(arrayOf(
                rs.getString("tanggal"),
                rs.getString("jenis"),
                rs.getInt("jumlah"),
                rs.getString("no_dokumen")
            ))
        }

        add(JScrollPane(table))
        setSize(500,300)
        setLocationRelativeTo(null)
        isVisible = true
    }
}
