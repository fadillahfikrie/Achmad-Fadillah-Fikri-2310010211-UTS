package model;

import java.io.Serializable;

/**
 * Kelas Resep
 * -----------
 * Model untuk menyimpan data sebuah resep makanan.
 *
 * Atribut:
 *  - nama     : nama resep
 *  - kategori : jenis masakan (contoh: Dessert, Minuman, Tradisional)
 *  - bahan    : daftar bahan yang diperlukan
 *  - langkah  : langkah pembuatan
 *
 * Catatan:
 *  - Implements Serializable agar bisa disimpan ke file melalui DataManager.
 */
public class Resep implements Serializable {

    // Versi serial untuk menjaga kompatibilitas saat deserialisasi
    private static final long serialVersionUID = 1L;

    /** Nama resep */
    private String nama;

    /** Kategori masakan */
    private String kategori;

    /** Daftar bahan-bahan */
    private String bahan;

    /** Langkah-langkah pembuatan */
    private String langkah;

    /**
     * Konstruktor untuk membuat objek Resep baru.
     *
     * @param nama     nama resep
     * @param kategori kategori jenis resep
     * @param bahan    bahan-bahan yang digunakan
     * @param langkah  cara pembuatan
     */
    public Resep(String nama, String kategori, String bahan, String langkah) {
        this.nama = nama;
        this.kategori = kategori;
        this.bahan = bahan;
        this.langkah = langkah;
    }

    // =========================
    // Getter dan Setter
    // =========================

    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }

    public String getKategori() { return kategori; }
    public void setKategori(String kategori) { this.kategori = kategori; }

    public String getBahan() { return bahan; }
    public void setBahan(String bahan) { this.bahan = bahan; }

    public String getLangkah() { return langkah; }
    public void setLangkah(String langkah) { this.langkah = langkah; }

    /**
     * Override bawaan untuk menampilkan nama resep secara ringkas
     * ketika ditampilkan di JList atau combo box.
     */
    @Override
    public String toString() {
        return nama + " (" + kategori + ")";
    }
}
