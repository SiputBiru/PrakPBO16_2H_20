package frontend;

import backend.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class FrmPeminjaman extends JFrame {
    private JTextField txtIdPeminjaman = new JTextField();
    private JTextField txtIdAnggota = new JTextField();
    private JLabel lblNamaAnggota = new JLabel("-");
    private JButton btnCariAnggota = new JButton("Cari");
    private JTextField txtIdBuku = new JTextField();
    private JLabel lblJudulBuku = new JLabel("-");
    private JButton btnCariBuku = new JButton("Cari");
    private JButton btnPinjam = new JButton("Pinjam");
    private JButton btnKembali = new JButton("Kembalikan");
    private JButton btnHapus = new JButton("Hapus");
    private JButton btnTambahBaru = new JButton("Tambah Baru");
    private JTable tblPeminjaman = new JTable();

    private Buku bukuDipilih = new Buku();
    private Anggota anggotaDipilih = new Anggota();

    public FrmPeminjaman() {
        setTitle("Form Peminjaman");
        setSize(620, 560);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel lblId = new JLabel("ID Pinjam");
        lblId.setBounds(20, 20, 100, 25);
        add(lblId);
        txtIdPeminjaman.setBounds(130, 20, 120, 25);
        txtIdPeminjaman.setEnabled(false);
        add(txtIdPeminjaman);

        JLabel lblAgt = new JLabel("ID Anggota");
        lblAgt.setBounds(20, 55, 100, 25);
        add(lblAgt);
        txtIdAnggota.setBounds(130, 55, 120, 25);
        add(txtIdAnggota);
        btnCariAnggota.setBounds(260, 55, 80, 25);
        add(btnCariAnggota);
        lblNamaAnggota.setBounds(350, 55, 240, 25);
        add(lblNamaAnggota);

        JLabel lblBuku = new JLabel("ID Buku");
        lblBuku.setBounds(20, 90, 100, 25);
        add(lblBuku);
        txtIdBuku.setBounds(130, 90, 120, 25);
        add(txtIdBuku);
        btnCariBuku.setBounds(260, 90, 80, 25);
        add(btnCariBuku);
        lblJudulBuku.setBounds(350, 90, 240, 25);
        add(lblJudulBuku);

        btnPinjam.setBounds(20, 130, 100, 30);
        add(btnPinjam);
        btnKembali.setBounds(130, 130, 120, 30);
        add(btnKembali);
        btnTambahBaru.setBounds(260, 130, 130, 30);
        add(btnTambahBaru);
        btnHapus.setBounds(400, 130, 100, 30);
        add(btnHapus);

        JScrollPane scroll = new JScrollPane(tblPeminjaman);
        scroll.setBounds(20, 175, 570, 325);
        add(scroll);

        btnCariAnggota.addActionListener(e -> {
            try {
                int id = Integer.parseInt(txtIdAnggota.getText().trim());
                anggotaDipilih = new Anggota().getById(id);
                lblNamaAnggota.setText(anggotaDipilih.getNama() != null ? anggotaDipilih.getNama() : "Tidak ketemu");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "ID Anggota harus angka!");
            }
        });

        btnCariBuku.addActionListener(e -> {
            try {
                int id = Integer.parseInt(txtIdBuku.getText().trim());
                bukuDipilih = new Buku().getById(id);
                lblJudulBuku.setText(bukuDipilih.getJudul() != null ? bukuDipilih.getJudul() : "Tidak ketemu");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "ID Buku harus angka!");
            }
        });

        btnPinjam.addActionListener(e -> {
            if (bukuDipilih.getIdbuku() == 0 || anggotaDipilih.getIdanggota() == 0) {
                JOptionPane.showMessageDialog(this, "Cari anggota dan buku dulu!");
                return;
            }
            Peminjaman p = new Peminjaman(bukuDipilih, anggotaDipilih, null);
            p.save();
            tampilkanData();
            kosongkanForm();
        });

        btnKembali.addActionListener(e -> {
            if (txtIdPeminjaman.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Pilih data peminjaman dulu!");
                return;
            }
            Peminjaman p = new Peminjaman();
            p.setIdpeminjaman(Integer.parseInt(txtIdPeminjaman.getText()));
            p.kembalikan();
            tampilkanData();
            kosongkanForm();
        });

        btnHapus.addActionListener(e -> {
            if (txtIdPeminjaman.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Pilih data yang akan dihapus!");
                return;
            }
            Peminjaman p = new Peminjaman();
            p.setIdpeminjaman(Integer.parseInt(txtIdPeminjaman.getText()));
            p.delete();
            tampilkanData();
            kosongkanForm();
        });

        btnTambahBaru.addActionListener(e -> kosongkanForm());

        tblPeminjaman.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int row = tblPeminjaman.getSelectedRow();
                txtIdPeminjaman.setText(tblPeminjaman.getValueAt(row, 0).toString());
                lblNamaAnggota.setText(tblPeminjaman.getValueAt(row, 1).toString());
                lblJudulBuku.setText(tblPeminjaman.getValueAt(row, 2).toString());
                Object kembali = tblPeminjaman.getValueAt(row, 4);
                txtIdAnggota.setText("");
                txtIdBuku.setText("");
                bukuDipilih = new Buku();
                anggotaDipilih = new Anggota();
            }
        });

        kosongkanForm();
        tampilkanData();
    }

    private void kosongkanForm() {
        txtIdPeminjaman.setText("");
        txtIdAnggota.setText("");
        txtIdBuku.setText("");
        lblNamaAnggota.setText("-");
        lblJudulBuku.setText("-");
        bukuDipilih = new Buku();
        anggotaDipilih = new Anggota();
    }

    private void tampilkanData() {
        String[] kolom = {"ID", "Anggota", "Buku", "Tgl Pinjam", "Tgl Kembali"};
        DefaultTableModel model = new DefaultTableModel(kolom, 0);
        for (Peminjaman p : new Peminjaman().getAll()) {
            model.addRow(new Object[]{
                p.getIdpeminjaman(),
                p.getAnggota().getNama(),
                p.getBuku().getJudul(),
                p.getTanggalpinjam(),
                p.getTanggalkembali()
            });
        }
        tblPeminjaman.setModel(model);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FrmPeminjaman().setVisible(true));
    }
}
