package backend;

import java.util.ArrayList;
import java.sql.*;

public class Peminjaman {
    private int idpeminjaman;
    private Buku buku = new Buku();
    private Anggota anggota = new Anggota();
    private String tanggalpinjam;
    private String tanggalkembali;

    public Peminjaman() {
    }

    public Peminjaman(Buku buku, Anggota anggota, String tanggalpinjam) {
        this.buku = buku;
        this.anggota = anggota;
        this.tanggalpinjam = tanggalpinjam;
    }

    public int getIdpeminjaman() {
        return idpeminjaman;
    }

    public void setIdpeminjaman(int idpeminjaman) {
        this.idpeminjaman = idpeminjaman;
    }

    public Buku getBuku() {
        return buku;
    }

    public void setBuku(Buku buku) {
        this.buku = buku;
    }

    public Anggota getAnggota() {
        return anggota;
    }

    public void setAnggota(Anggota anggota) {
        this.anggota = anggota;
    }

    public String getTanggalpinjam() {
        return tanggalpinjam;
    }

    public void setTanggalpinjam(String tanggalpinjam) {
        this.tanggalpinjam = tanggalpinjam;
    }

    public String getTanggalkembali() {
        return tanggalkembali;
    }

    public void setTanggalkembali(String tanggalkembali) {
        this.tanggalkembali = tanggalkembali;
    }

    public Peminjaman getById(int id) {
        Peminjaman p = new Peminjaman();
        ResultSet rs = DBHelper.selectQuery("SELECT "
                + "     p.idpeminjaman AS idpeminjaman, "
                + "     p.tanggalpinjam AS tanggalpinjam, "
                + "     p.tanggalkembali AS tanggalkembali, "
                + "     b.idbuku AS idbuku, "
                + "     b.judul AS judul, "
                + "     a.idanggota AS idanggota, "
                + "     a.nama AS nama "
                + "     FROM peminjaman p "
                + "     LEFT JOIN buku b ON p.idbuku = b.idbuku "
                + "     LEFT JOIN anggota a ON p.idanggota = a.idanggota "
                + "     WHERE p.idpeminjaman = '" + id + "'");

        try {
            while (rs.next()) {
                p = new Peminjaman();
                p.setIdpeminjaman(rs.getInt("idpeminjaman"));
                p.setTanggalpinjam(rs.getString("tanggalpinjam"));
                p.setTanggalkembali(rs.getString("tanggalkembali"));
                p.getBuku().setIdbuku(rs.getInt("idbuku"));
                p.getBuku().setJudul(rs.getString("judul"));
                p.getAnggota().setIdanggota(rs.getInt("idanggota"));
                p.getAnggota().setNama(rs.getString("nama"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return p;
    }

    public ArrayList<Peminjaman> getAll() {
        ArrayList<Peminjaman> ListPeminjaman = new ArrayList();

        ResultSet rs = DBHelper.selectQuery("SELECT "
                + "     p.idpeminjaman AS idpeminjaman, "
                + "     p.tanggalpinjam AS tanggalpinjam, "
                + "     p.tanggalkembali AS tanggalkembali, "
                + "     b.idbuku AS idbuku, "
                + "     b.judul AS judul, "
                + "     a.idanggota AS idanggota, "
                + "     a.nama AS nama "
                + "     FROM peminjaman p "
                + "     LEFT JOIN buku b ON p.idbuku = b.idbuku "
                + "     LEFT JOIN anggota a ON p.idanggota = a.idanggota ");

        try {
            while (rs.next()) {
                Peminjaman p = new Peminjaman();
                p.setIdpeminjaman(rs.getInt("idpeminjaman"));
                p.setTanggalpinjam(rs.getString("tanggalpinjam"));
                p.setTanggalkembali(rs.getString("tanggalkembali"));
                p.getBuku().setIdbuku(rs.getInt("idbuku"));
                p.getBuku().setJudul(rs.getString("judul"));
                p.getAnggota().setIdanggota(rs.getInt("idanggota"));
                p.getAnggota().setNama(rs.getString("nama"));

                ListPeminjaman.add(p);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return ListPeminjaman;
    }

    // pinjam: insert baris baru, tanggalkembali NULL (belum kembali)
    public void save() {
        if (getById(idpeminjaman).getIdpeminjaman() == 0) {
            String SQL = "INSERT INTO peminjaman (idbuku, idanggota, tanggalpinjam) VALUES("
                    + "     '" + this.getBuku().getIdbuku() + "', "
                    + "     '" + this.getAnggota().getIdanggota() + "', "
                    + "     CURDATE() "
                    + "     )";
            this.idpeminjaman = DBHelper.insertQueryGetId(SQL);
        }
    }

    // kembali: isi tanggalkembali dengan tanggal hari ini
    public void kembalikan() {
        String SQL = "UPDATE peminjaman SET "
                + "     tanggalkembali = CURDATE() "
                + "     WHERE idpeminjaman = '" + this.idpeminjaman + "'";
        DBHelper.executeQuery(SQL);
    }

    public void delete() {
        String SQL = "DELETE FROM peminjaman WHERE idpeminjaman = '" + this.idpeminjaman + "'";
        DBHelper.executeQuery(SQL);
    }
}
