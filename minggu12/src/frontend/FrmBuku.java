package frontend;

import backend.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class FrmBuku extends JFrame {
    private JTextField txtIdBuku = new JTextField();
    private JComboBox<Kategori> cmbKategori = new JComboBox<>();
    private JTextField txtJudul = new JTextField();
    private JTextField txtPenerbit = new JTextField();
    private JTextField txtPenulis = new JTextField();
    private JTextField txtCari = new JTextField();
    private JButton btnSimpan = new JButton("Simpan");
    private JButton btnHapus = new JButton("Hapus");
    private JButton btnTambahBaru = new JButton("Tambah Baru");
    private JButton btnCari = new JButton("Cari");
    private JTable tblBuku = new JTable();

    public FrmBuku() {
        setTitle("Form Buku");
        setSize(580, 560);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel lblId = new JLabel("ID Buku");
        lblId.setBounds(20, 20, 100, 25);
        add(lblId);
        txtIdBuku.setBounds(130, 20, 120, 25);
        txtIdBuku.setEnabled(false);
        add(txtIdBuku);

        JLabel lblKat = new JLabel("Kategori");
        lblKat.setBounds(20, 55, 100, 25);
        add(lblKat);
        cmbKategori.setBounds(130, 55, 300, 25);
        add(cmbKategori);

        JLabel lblJudul = new JLabel("Judul");
        lblJudul.setBounds(20, 90, 100, 25);
        add(lblJudul);
        txtJudul.setBounds(130, 90, 300, 25);
        add(txtJudul);

        JLabel lblPenerbit = new JLabel("Penerbit");
        lblPenerbit.setBounds(20, 125, 100, 25);
        add(lblPenerbit);
        txtPenerbit.setBounds(130, 125, 300, 25);
        add(txtPenerbit);

        JLabel lblPenulis = new JLabel("Penulis");
        lblPenulis.setBounds(20, 160, 100, 25);
        add(lblPenulis);
        txtPenulis.setBounds(130, 160, 300, 25);
        add(txtPenulis);

        btnSimpan.setBounds(20, 200, 100, 30);
        add(btnSimpan);
        btnTambahBaru.setBounds(20, 240, 130, 30);
        add(btnTambahBaru);
        btnHapus.setBounds(160, 240, 100, 30);
        add(btnHapus);

        txtCari.setBounds(20, 280, 300, 25);
        add(txtCari);
        btnCari.setBounds(330, 280, 100, 25);
        add(btnCari);

        JScrollPane scroll = new JScrollPane(tblBuku);
        scroll.setBounds(20, 315, 530, 190);
        add(scroll);

        btnSimpan.addActionListener(e -> {
            Buku buku = new Buku();
            if (!txtIdBuku.getText().isEmpty()) {
                buku.setIdbuku(Integer.parseInt(txtIdBuku.getText()));
            }
            buku.setKategori((Kategori) cmbKategori.getSelectedItem());
            buku.setJudul(txtJudul.getText());
            buku.setPenerbit(txtPenerbit.getText());
            buku.setPenulis(txtPenulis.getText());
            buku.save();
            tampilkanData();
            kosongkanForm();
        });

        btnHapus.addActionListener(e -> {
            if (txtIdBuku.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Pilih data yang akan dihapus!");
                return;
            }
            Buku buku = new Buku();
            buku.setIdbuku(Integer.parseInt(txtIdBuku.getText()));
            buku.delete();
            tampilkanData();
            kosongkanForm();
        });

        btnTambahBaru.addActionListener(e -> kosongkanForm());

        btnCari.addActionListener(e -> cari());

        tblBuku.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int row = tblBuku.getSelectedRow();
                txtIdBuku.setText(tblBuku.getValueAt(row, 0).toString());
                txtJudul.setText(tblBuku.getValueAt(row, 1).toString());
                txtPenerbit.setText(tblBuku.getValueAt(row, 2).toString());
                txtPenulis.setText(tblBuku.getValueAt(row, 3).toString());
                String namaKat = tblBuku.getValueAt(row, 4).toString();
                for (int i = 0; i < cmbKategori.getItemCount(); i++) {
                    if (cmbKategori.getItemAt(i).getNama().equals(namaKat)) {
                        cmbKategori.setSelectedIndex(i);
                        break;
                    }
                }
            }
        });

        kosongkanForm();
        tampilkanCmbKategori();
        tampilkanData();
    }

    private void kosongkanForm() {
        txtIdBuku.setText("");
        txtJudul.setText("");
        txtPenerbit.setText("");
        txtPenulis.setText("");
        if (cmbKategori.getItemCount() > 0) {
            cmbKategori.setSelectedIndex(0);
        }
    }

    private void tampilkanCmbKategori() {
        DefaultComboBoxModel<Kategori> model = new DefaultComboBoxModel<>();
        for (Kategori k : new Kategori().getAll()) {
            model.addElement(k);
        }
        cmbKategori.setModel(model);
    }

    private void tampilkanData() {
        tampilkan(new Buku().getAll());
    }

    private void tampilkan(ArrayList<Buku> list) {
        String[] kolom = {"ID", "Judul", "Penerbit", "Penulis", "Kategori"};
        DefaultTableModel model = new DefaultTableModel(kolom, 0);
        for (Buku b : list) {
            model.addRow(new Object[]{b.getIdbuku(), b.getJudul(), b.getPenerbit(), b.getPenulis(), b.getKategori().getNama()});
        }
        tblBuku.setModel(model);
    }

    private void cari() {
        tampilkan(new Buku().search(txtCari.getText()));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FrmBuku().setVisible(true));
    }
}
