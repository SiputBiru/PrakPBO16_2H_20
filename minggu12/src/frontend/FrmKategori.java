package frontend;

import backend.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class FrmKategori extends JFrame {
    private JTextField txtIdKategori = new JTextField();
    private JTextField txtNama = new JTextField();
    private JTextField txtKeterangan = new JTextField();
    private JTextField txtCari = new JTextField();
    private JButton btnSimpan = new JButton("Simpan");
    private JButton btnHapus = new JButton("Hapus");
    private JButton btnTambahBaru = new JButton("Tambah Baru");
    private JButton btnCari = new JButton("Cari");
    private JTable tblKategori = new JTable();

    public FrmKategori() {
        setTitle("Form Kategori");
        setSize(560, 480);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel lblId = new JLabel("ID Kategori");
        lblId.setBounds(20, 20, 100, 25);
        add(lblId);
        txtIdKategori.setBounds(130, 20, 120, 25);
        txtIdKategori.setEnabled(false);
        add(txtIdKategori);

        JLabel lblNama = new JLabel("Nama Kategori");
        lblNama.setBounds(20, 55, 100, 25);
        add(lblNama);
        txtNama.setBounds(130, 55, 300, 25);
        add(txtNama);

        JLabel lblKet = new JLabel("Keterangan");
        lblKet.setBounds(20, 90, 100, 25);
        add(lblKet);
        txtKeterangan.setBounds(130, 90, 300, 25);
        add(txtKeterangan);

        btnSimpan.setBounds(20, 130, 100, 30);
        add(btnSimpan);
        btnTambahBaru.setBounds(130, 170, 130, 30);
        add(btnTambahBaru);
        btnHapus.setBounds(270, 170, 100, 30);
        add(btnHapus);
        txtCari.setBounds(130, 170, 0, 0);
        txtCari.setBounds(20, 170, 0, 0);
        // search row
        txtCari.setBounds(20, 210, 300, 25);
        add(txtCari);
        btnCari.setBounds(330, 210, 100, 25);
        add(btnCari);
        // fix button row layout
        btnTambahBaru.setBounds(20, 170, 130, 30);
        btnHapus.setBounds(160, 170, 100, 30);

        JScrollPane scroll = new JScrollPane(tblKategori);
        scroll.setBounds(20, 250, 510, 170);
        add(scroll);

        btnSimpan.addActionListener(e -> {
            Kategori kat = new Kategori();
            if (!txtIdKategori.getText().isEmpty()) {
                kat.setIdkategori(Integer.parseInt(txtIdKategori.getText()));
            }
            kat.setNama(txtNama.getText());
            kat.setKeterangan(txtKeterangan.getText());
            kat.save();
            tampilkanData();
            kosongkanForm();
        });

        btnHapus.addActionListener(e -> {
            if (txtIdKategori.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Pilih data yang akan dihapus!");
                return;
            }
            Kategori kat = new Kategori();
            kat.setIdkategori(Integer.parseInt(txtIdKategori.getText()));
            kat.delete();
            tampilkanData();
            kosongkanForm();
        });

        btnTambahBaru.addActionListener(e -> kosongkanForm());

        btnCari.addActionListener(e -> cari());

        tblKategori.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int row = tblKategori.getSelectedRow();
                txtIdKategori.setText(tblKategori.getValueAt(row, 0).toString());
                txtNama.setText(tblKategori.getValueAt(row, 1).toString());
                txtKeterangan.setText(tblKategori.getValueAt(row, 2).toString());
            }
        });

        kosongkanForm();
        tampilkanData();
    }

    private void kosongkanForm() {
        txtIdKategori.setText("");
        txtNama.setText("");
        txtKeterangan.setText("");
    }

    private void tampilkanData() {
        tampilkan(new Kategori().getAll());
    }

    private void tampilkan(ArrayList<Kategori> list) {
        String[] kolom = {"ID", "Nama", "Keterangan"};
        DefaultTableModel model = new DefaultTableModel(kolom, 0);
        for (Kategori k : list) {
            model.addRow(new Object[]{k.getIdkategori(), k.getNama(), k.getKeterangan()});
        }
        tblKategori.setModel(model);
    }

    private void cari() {
        tampilkan(new Kategori().search(txtCari.getText()));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FrmKategori().setVisible(true));
    }
}
