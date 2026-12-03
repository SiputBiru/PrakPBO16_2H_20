package frontend;

import backend.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class FrmAnggota extends JFrame {
    private JTextField txtIdAnggota = new JTextField();
    private JTextField txtNama = new JTextField();
    private JTextField txtAlamat = new JTextField();
    private JTextField txtTelepon = new JTextField();
    private JTextField txtCari = new JTextField();
    private JButton btnSimpan = new JButton("Simpan");
    private JButton btnHapus = new JButton("Hapus");
    private JButton btnTambahBaru = new JButton("Tambah Baru");
    private JButton btnCari = new JButton("Cari");
    private JTable tblAnggota = new JTable();

    public FrmAnggota() {
        setTitle("Form Anggota");
        setSize(560, 520);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel lblId = new JLabel("ID Anggota");
        lblId.setBounds(20, 20, 100, 25);
        add(lblId);
        txtIdAnggota.setBounds(130, 20, 120, 25);
        txtIdAnggota.setEnabled(false);
        add(txtIdAnggota);

        JLabel lblNama = new JLabel("Nama");
        lblNama.setBounds(20, 55, 100, 25);
        add(lblNama);
        txtNama.setBounds(130, 55, 300, 25);
        add(txtNama);

        JLabel lblAlamat = new JLabel("Alamat");
        lblAlamat.setBounds(20, 90, 100, 25);
        add(lblAlamat);
        txtAlamat.setBounds(130, 90, 300, 25);
        add(txtAlamat);

        JLabel lblTelp = new JLabel("Telepon");
        lblTelp.setBounds(20, 125, 100, 25);
        add(lblTelp);
        txtTelepon.setBounds(130, 125, 300, 25);
        add(txtTelepon);

        btnSimpan.setBounds(20, 165, 100, 30);
        add(btnSimpan);
        btnTambahBaru.setBounds(20, 205, 130, 30);
        add(btnTambahBaru);
        btnHapus.setBounds(160, 205, 100, 30);
        add(btnHapus);

        txtCari.setBounds(20, 245, 300, 25);
        add(txtCari);
        btnCari.setBounds(330, 245, 100, 25);
        add(btnCari);

        JScrollPane scroll = new JScrollPane(tblAnggota);
        scroll.setBounds(20, 280, 510, 180);
        add(scroll);

        btnSimpan.addActionListener(e -> {
            Anggota agt = new Anggota();
            if (!txtIdAnggota.getText().isEmpty()) {
                agt.setIdanggota(Integer.parseInt(txtIdAnggota.getText()));
            }
            agt.setNama(txtNama.getText());
            agt.setAlamat(txtAlamat.getText());
            agt.setTelepon(txtTelepon.getText());
            agt.save();
            tampilkanData();
            kosongkanForm();
        });

        btnHapus.addActionListener(e -> {
            if (txtIdAnggota.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Pilih data yang akan dihapus!");
                return;
            }
            Anggota agt = new Anggota();
            agt.setIdanggota(Integer.parseInt(txtIdAnggota.getText()));
            agt.delete();
            tampilkanData();
            kosongkanForm();
        });

        btnTambahBaru.addActionListener(e -> kosongkanForm());

        btnCari.addActionListener(e -> cari());

        tblAnggota.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int row = tblAnggota.getSelectedRow();
                txtIdAnggota.setText(tblAnggota.getValueAt(row, 0).toString());
                txtNama.setText(tblAnggota.getValueAt(row, 1).toString());
                txtAlamat.setText(tblAnggota.getValueAt(row, 2).toString());
                txtTelepon.setText(tblAnggota.getValueAt(row, 3).toString());
            }
        });

        kosongkanForm();
        tampilkanData();
    }

    private void kosongkanForm() {
        txtIdAnggota.setText("");
        txtNama.setText("");
        txtAlamat.setText("");
        txtTelepon.setText("");
    }

    private void tampilkanData() {
        tampilkan(new Anggota().getAll());
    }

    private void tampilkan(ArrayList<Anggota> list) {
        String[] kolom = {"ID", "Nama", "Alamat", "Telepon"};
        DefaultTableModel model = new DefaultTableModel(kolom, 0);
        for (Anggota a : list) {
            model.addRow(new Object[]{a.getIdanggota(), a.getNama(), a.getAlamat(), a.getTelepon()});
        }
        tblAnggota.setModel(model);
    }

    private void cari() {
        tampilkan(new Anggota().search(txtCari.getText()));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FrmAnggota().setVisible(true));
    }
}
