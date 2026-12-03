# Minggu 12: Perpustakaan (Jobsheet 14: GUI dan Database, used as JS14)

Replaces XAMPP + NetBeans with Docker + plain javac/java.

## 0. Prasyarat

- Docker Desktop / OrbStack / Colima running
- JDK 17+
- MySQL Connector/J jar placed in `lib/` as `lib/mysql-connector-j.jar`
  (download: https://dev.mysql.com/downloads/connector/j/ -> Platform
  Independent -> ZIP, extract the jar and rename/copy it)

## 1. Database (menggantikan Percobaan 1 XAMPP + phpMyAdmin)

```sh
cd minggu12
docker-compose up -d
```

This starts MariaDB on localhost:3306 with user `root`, empty password,
database `dbperpus`, and creates the 4 tables from `init.sql`
(kategori, buku, anggota, peminjaman, all PKs AUTO_INCREMENT).

Check it:

```sh
docker-compose exec db mariadb -uroot dbperpus -e "SHOW TABLES;"
```

Stop / wipe:

```sh
docker-compose down        # stop, keep data
docker-compose down -v     # stop and delete all data
```

## 2. Compile & run (menggantikan NetBeans Run File)

```sh
cd minggu12
javac -cp lib/mysql-connector-j.jar -d out $(find src -name "*.java")
java -cp out:lib/mysql-connector-j.jar frontend.TestBackend
java -cp out:lib/mysql-connector-j.jar frontend.FrmKategori
```

Layout: `src/backend/*` (DBHelper, Kategori, Anggota, Buku, Peminjaman),
`src/frontend/*` (TestBackend, FrmKategori, FrmAnggota, FrmBuku, FrmPeminjaman).

DBHelper settings already match this compose setup
(jdbc:mysql://localhost:3306/dbperpus, root, empty password).
