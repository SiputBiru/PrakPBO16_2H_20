-- Percobaan 1: schema dbperpus (Jobsheet 14 - GUI dan Database)
-- All primary keys are AUTO_INCREMENT per the jobsheet instruction.

CREATE TABLE IF NOT EXISTS kategori (
    idkategori INT(11) AUTO_INCREMENT PRIMARY KEY,
    nama VARCHAR(255),
    keterangan VARCHAR(255)
);

CREATE TABLE IF NOT EXISTS buku (
    idbuku INT(11) AUTO_INCREMENT PRIMARY KEY,
    idkategori INT(11),
    judul VARCHAR(255),
    penerbit VARCHAR(255),
    penulis VARCHAR(255),
    CONSTRAINT fk_buku_kategori FOREIGN KEY (idkategori) REFERENCES kategori (idkategori)
);

CREATE TABLE IF NOT EXISTS anggota (
    idanggota INT(11) AUTO_INCREMENT PRIMARY KEY,
    nama VARCHAR(255),
    alamat VARCHAR(255),
    telepon VARCHAR(255)
);

CREATE TABLE IF NOT EXISTS peminjaman (
    idpeminjaman INT(11) AUTO_INCREMENT PRIMARY KEY,
    idanggota INT(11),
    idbuku INT(11),
    tanggalpinjam DATE,
    tanggalkembali DATE,
    CONSTRAINT fk_peminjaman_anggota FOREIGN KEY (idanggota) REFERENCES anggota (idanggota),
    CONSTRAINT fk_peminjaman_buku FOREIGN KEY (idbuku) REFERENCES buku (idbuku)
);
