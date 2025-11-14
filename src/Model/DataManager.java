package model;

import java.io.*;
import java.util.ArrayList;

/**
 * DataManager
 * ----------
 * Kelas ini bertugas menyimpan dan memuat daftar Resep ke/dari file
 * menggunakan teknik SERIALISASI OBJEK.
 *
 * Fungsi utama:
 *  - simpanObjek() : Menulis ArrayList<Resep> ke file
 *  - muatObjek()   : Membaca ArrayList<Resep> dari file
 *  - hapusFile()   : Menghapus file data (opsional)
 *
 * Catatan:
 *  - Pastikan kelas model.Resep sudah implements Serializable
 */
public class DataManager {

    /**
     * Menyimpan daftar resep ke dalam file menggunakan ObjectOutputStream.
     *
     * @param daftar daftar Resep yang akan disimpan
     * @param file file tujuan untuk menyimpan data
     * @throws IOException bila terjadi error saat menulis ke file
     */
    public static void simpanObjek(ArrayList<Resep> daftar, File file) throws IOException {

        // Jika daftar null, simpan sebagai daftar kosong
        if (daftar == null) {
            daftar = new ArrayList<>();
        }

        // Proses serialisasi
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))) {
            oos.writeObject(daftar); // menyimpan seluruh daftar
            oos.flush();             // memastikan data terkirim
        }
    }

    /**
     * Memuat daftar resep dari file menggunakan ObjectInputStream.
     *
     * @param file file sumber data
     * @return ArrayList<Resep> hasil deserialisasi (atau list kosong jika gagal)
     * @throws IOException bila file tidak bisa dibaca
     * @throws ClassNotFoundException bila class Resep tidak cocok saat load
     */
    @SuppressWarnings("unchecked")
    public static ArrayList<Resep> muatObjek(File file) throws IOException, ClassNotFoundException {

        // Jika file tidak ada, kembalikan list kosong
        if (file == null || !file.exists()) {
            return new ArrayList<>();
        }

        // Proses deserialisasi
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            Object obj = ois.readObject();

            // Pastikan yang dibaca adalah ArrayList
            if (obj instanceof ArrayList<?>) {
                return (ArrayList<Resep>) obj;   // aman karena kita yang menyimpan datanya
            } else {
                return new ArrayList<>();       // jika tipe tidak sesuai
            }
        }
    }

    /**
     * Menghapus file data (opsional).
     *
     * @param file file yang akan dihapus
     * @return true bila berhasil dihapus, false bila gagal
     */
    public static boolean hapusFile(File file) {
        if (file == null) return false;
        return file.delete();
    }
}
