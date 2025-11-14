package controller;

import java.util.ArrayList;
import model.Resep;

/**
 * Controller untuk mengelola data resep (CRUD)
 * CRUD = Create, Read, Update, Delete
 */
public class ResepController {

    // Menampung semua objek Resep dalam aplikasi
    private ArrayList<Resep> daftarResep;

    /**
     * Konstruktor: inisialisasi ArrayList agar siap digunakan
     */
    public ResepController() {
        daftarResep = new ArrayList<>();
    }

    /**
     * Menambahkan resep baru ke dalam daftar
     * @param r objek Resep yang akan ditambahkan
     */
    public void tambah(Resep r) {
        daftarResep.add(r);
    }

    /**
     * Mengubah data resep berdasarkan index
     * @param index posisi resep dalam list
     * @param r objek Resep baru yang menggantikan yang lama
     */
    public void ubah(int index, Resep r) {
        daftarResep.set(index, r);
    }

    /**
     * Menghapus resep dari daftar berdasarkan index
     * @param index posisi resep yang akan dihapus
     */
    public void hapus(int index) {
        daftarResep.remove(index);
    }

    /**
     * Mengambil seluruh daftar resep
     * @return ArrayList berisi semua Resep
     */
    public ArrayList<Resep> semua() {
        return daftarResep;
    }

    /**
     * Mengganti seluruh daftar resep dengan list baru
     * Biasanya dipakai saat memuat data dari file/database
     * @param list list resep baru
     */
    public void setSemua(ArrayList<Resep> list) {
        daftarResep = list;
    }
}
