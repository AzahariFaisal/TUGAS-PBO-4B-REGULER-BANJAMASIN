/*
 * Nama Project  : 2410010565_Agama
 * Mata Kuliah   : Pemrograman Berbasis Objek
 * Topik         : Sistem Informasi Penyuluhan Agama
 * Sumber Jurnal : Sistem Informasi Kegiatan Penyuluhan Agama
 *                 di Kantor Urusan Agama Kecamatan Coblong Kota Bandung
 * Dua tabel yang diambil dari Class Diagram jurnal:
 *   1. Masjid  - berisi data lembaga masjid binaan KUA
 *   2. Mushala - berisi data lembaga mushala binaan KUA
 * * Struktur project mengikuti contoh project KHS dari dosen,
 * dengan package 'agama' sebagai package model/logika
 * dan package 'Form' sebagai package tampilan GUI (JFrame).
 */
package agama;

import Form.frameUtama;

/**
 * Kelas utama (main class) program Sistem Informasi Penyuluhan Agama.
 * Program ini dijalankan pertama kali dari sini,
 * kemudian akan menampilkan frameUtama sebagai jendela awal.
 *
 * @author 2410010565
 */
public class Agama {

    /**
     * Method main - titik awal eksekusi program.
     * Membuat dan menampilkan frame utama menggunakan Event Dispatch Thread (EDT)
     * agar tampilan GUI berjalan dengan aman secara thread-safe.
     *
     * @param args argumen command line (tidak digunakan)
     */
    public static void main(String[] args) {
        // Menampilkan frameUtama sebagai jendela pertama yang muncul saat program dijalankan
        java.awt.EventQueue.invokeLater(() -> new frameUtama().setVisible(true));
    }
}
