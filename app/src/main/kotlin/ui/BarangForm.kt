package ui

import dao.BarangDao
import model.Barang
import javax.swing.*

class BarangForm(private val refresh: () -> Unit) : JFrame("Input Barang") {

    init {
        val dao = BarangDao()
        setSize(300,300)
        setLocationRelativeTo(null)
        layout = BoxLayout(contentPane, BoxLayout.Y_AXIS)

        val txtKode = JTextField()
        val txtNama = JTextField()
        val txtSatuan = JTextField()
        val txtStok = JTextField()

        add(JLabel("Kode")); add(txtKode)
        add(JLabel("Nama")); add(txtNama)
        add(JLabel("Satuan")); add(txtSatuan)
        add(JLabel("Stok Awal")); add(txtStok)

        val btn = JButton("Simpan")
        add(btn)

        btn.addActionListener {
            dao.insert(
                Barang(
                    kode = txtKode.text,
                    nama = txtNama.text,
                    satuan = txtSatuan.text,
                    stok = txtStok.text.toInt()
                )
            )
            refresh()
            dispose()
        }

        isVisible = true
    }
}
