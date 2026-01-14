package ui

import dao.BarangDao
import dao.TransaksiDao
import model.Transaksi
import java.time.LocalDate
import javax.swing.*

class TransaksiForm(private val refresh: () -> Unit) : JFrame("Transaksi Barang") {

    init {
        val tDao = TransaksiDao()
        val bDao = BarangDao()

        setSize(300,300)
        setLocationRelativeTo(null)
        layout = BoxLayout(contentPane, BoxLayout.Y_AXIS)

        val txtKode = JTextField()
        val txtJumlah = JTextField()
        val txtDok = JTextField()
        val cmbJenis = JComboBox(arrayOf("MASUK","KELUAR"))

        add(JLabel("Kode Barang")); add(txtKode)
        add(JLabel("Jenis")); add(cmbJenis)
        add(JLabel("Jumlah")); add(txtJumlah)
        add(JLabel("No Dokumen")); add(txtDok)

        val btn = JButton("Simpan")
        add(btn)

        btn.addActionListener {
            val tr = Transaksi(
                kodeBarang = txtKode.text,
                tanggal = LocalDate.now().toString(),
                jenis = cmbJenis.selectedItem.toString(),
                jumlah = txtJumlah.text.toInt(),
                noDokumen = txtDok.text
            )
            tDao.insert(tr)
            bDao.updateStok(tr.kodeBarang, tr.jumlah, tr.jenis)
            refresh()
            dispose()
        }

        isVisible = true
    }
}
