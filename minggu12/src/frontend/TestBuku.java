package frontend;

import backend.*;

public class TestBuku {
    public static void main(String[] args) {
        Kategori novel = new Kategori("Novel Test", "Kategori untuk test buku");
        novel.save();
        Kategori referensi = new Kategori("Referensi Test", "Kategori untuk test buku");
        referensi.save();

        Buku buku1 = new Buku(novel, "Timun Mas", "Elex Media", "Bang Supit");
        Buku buku2 = new Buku(referensi, "Metode Linier", "Springer", "Alex Baldwin");

        // test insert
        buku1.save();
        buku2.save();

        // test update
        buku2.setJudul("Aljabar Linier");
        buku2.save();

        // test select all
        for (Buku b : new Buku().getAll()) {
            System.out.println("Kategori: " + b.getKategori().getNama() + ", Judul: " + b.getJudul());
        }

        // test search
        for (Buku b : new Buku().search("timun")) {
            System.out.println("Kategori: " + b.getKategori().getNama() + ", Judul: " + b.getJudul());
        }

        // test getById
        Buku cek = new Buku().getById(buku1.getIdbuku());
        System.out.println("ById: " + cek.getJudul() + " / " + cek.getKategori().getNama());

        // cleanup test data
        buku1.delete();
        buku2.delete();
        novel.delete();
        referensi.delete();
    }
}
