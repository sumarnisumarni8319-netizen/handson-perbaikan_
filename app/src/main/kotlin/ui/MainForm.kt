package ui

import dao.BarangDao
import javax.swing.*
import javax.swing.table.DefaultTableModel
import java.awt.*

class MainForm : JFrame("Aplikasi Manajemen Gudang") {

    private val dao = BarangDao()
    private val model = DefaultTableModel(
        arrayOf("ID","Kode","Nama","Satuan","Stok"),0
    )
    private val table = JTable(model)
    private val txtCari = JTextField(15)

    init {
        setSize(800,500)
        setLocationRelativeTo(null)
        defaultCloseOperation = EXIT_ON_CLOSE
        layout = BorderLayout()

        // Header
        val header = JLabel("WAREHOUSE MANAGEMENT SYSTEM", JLabel.CENTER)
        header.font = Font("Arial", Font.BOLD, 20)
        header.border = BorderFactory.createEmptyBorder(10,10,10,10)
        add(header, BorderLayout.NORTH)

        // Table
        table.rowHeight = 25
        add(JScrollPane(table), BorderLayout.CENTER)

        // Panel bawah
        val panel = JPanel()
        panel.add(JLabel("Cari Barang:"))
        panel.add(txtCari)

        val btnTambah = JButton("Tambah Barang")
        val btnTransaksi = JButton("Transaksi")
        val btnHistori = JButton("Histori")
        val btnLaporan = JButton("Laporan")
        val btnHapus = JButton("Hapus")

        panel.add(btnTambah)
        panel.add(btnTransaksi)
        panel.add(btnHistori)
        panel.add(btnLaporan)
        panel.add(btnHapus)

        add(panel, BorderLayout.SOUTH)

        loadData()

        btnTambah.addActionListener {
            BarangForm { loadData() }
        }

        btnTransaksi.addActionListener {
            TransaksiForm { loadData() }
        }

        btnHistori.addActionListener {
            val row = table.selectedRow
            if (row >= 0) {
                HistoriForm(model.getValueAt(row,1).toString())
            }
        }

        btnLaporan.addActionListener {
            LaporanForm()
        }

        btnHapus.addActionListener {
            val row = table.selectedRow
            if (row >= 0) {
                dao.delete(model.getValueAt(row,0).toString().toInt())
                loadData()
            }
        }

        txtCari.addActionListener {
            model.setRowCount(0)
            dao.getAll().filter {
                it.nama.contains(txtCari.text,true)
            }.forEach {
                model.addRow(arrayOf(it.id,it.kode,it.nama,it.satuan,it.stok))
            }
        }

        isVisible = true
    }

    private fun loadData() {
        model.setRowCount(0)
        dao.getAll().forEach {
            model.addRow(arrayOf(it.id,it.kode,it.nama,it.satuan,it.stok))
        }
    }
}
