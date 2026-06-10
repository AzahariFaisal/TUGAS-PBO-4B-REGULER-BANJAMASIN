/*
 * Nama Project  : 2410010565_Agama
 * Mata Kuliah   : Pemrograman Berbasis Objek
 * Topik         : Sistem Informasi Penyuluhan Agama
 *
 * Kelas Mushala diambil dari tabel 'Mushala' pada Class Diagram jurnal:
 * "Sistem Informasi Kegiatan Penyuluhan Agama di KUA Kecamatan Coblong"
 *
 * Atribut yang digunakan sesuai kolom tabel dari Class Diagram:
 *   - id_mushala, nama_ms, kategori_ms, kelurahan, triwulan,
 *     fb_badal, lua_tanah, lua_bangunan, thn_bangun, pengurus, pengajar
 *
 * Kelas Mushala mewarisi (extends) kelas Masjid karena memiliki
 * atribut dan behavior yang sangat mirip (prinsip Inheritance / OOP).
 */
package agama;

import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 * Kelas Mushala merepresentasikan data lembaga mushala binaan KUA.
 * Kelas ini mewarisi kelas Masjid (inheritance) karena struktur data
 * mushala hampir identik dengan masjid.
 * Mushala menambahkan atribut tambahan yaitu 'status' kepemilikan mushala.
 *
 * @author 2410010565
 */
public class Mushala extends Masjid {

    // ===================== ATRIBUT TAMBAHAN MUSHALA =====================
    /** Status kepemilikan mushala (Wakaf / Milik Pribadi / Pemerintah) */
    private String status;

    // ===================== ATRIBUT LIST TAMBAHAN =====================
    /** Daftar status kepemilikan mushala */
    private ArrayList<String> listStatus;

    // ===================== KONSTRUKTOR =====================

    /**
     * Konstruktor default: memanggil konstruktor super (Masjid)
     * dan menginisialisasi ArrayList status.
     */
    public Mushala() {
        super(); // memanggil konstruktor Masjid()
        this.listStatus = new ArrayList<>();
    }

    /**
     * Konstruktor dengan parameter lengkap termasuk status kepemilikan.
     *
     * @param id        ID mushala
     * @param nama      Nama mushala
     * @param kategori  Kategori mushala
     * @param kelurahan Kelurahan lokasi mushala
     * @param pengurus  Nama pengurus mushala
     * @param pengajar  Jumlah pengajar mushala
     * @param status    Status kepemilikan mushala
     */
    public Mushala(String id, String nama, String kategori,
                   String kelurahan, String pengurus, String pengajar, String status) {
        // Memanggil konstruktor kelas induk (Masjid) dengan parameter yang sama
        super(id, nama, kategori, kelurahan, pengurus, pengajar);
        this.status     = status;
        this.listStatus = new ArrayList<>();
    }

    // ===================== METHOD INPUT TAMBAHAN =====================

    /**
     * Menambahkan status kepemilikan mushala ke dalam daftar.
     *
     * @param status Status kepemilikan mushala
     */
    public void inputStatus(String status) {
        this.listStatus.add(status);
    }

    // ===================== OVERRIDE: METHOD PENCARIAN =====================

    /**
     * Mencari dan menampilkan detail data mushala berdasarkan ID.
     * Meng-override method cariDataMasjid() dari kelas induk,
     * ditambah menampilkan informasi status kepemilikan mushala.
     *
     * @param id ID mushala yang ingin ditampilkan
     */
    @Override
    public void cariDataMasjid(String id) {
        int index = getIndexData(id);
        if (index >= 0) {
            // Menyusun pesan informasi data mushala (termasuk status tambahan)
            String pesan = "=== DATA MUSHALA ===" + "\n"
                    + "ID Mushala  : " + getListId().get(index)        + "\n"
                    + "Nama        : " + getListNama().get(index)       + "\n"
                    + "Kategori    : " + getListKategori().get(index)   + "\n"
                    + "Kelurahan   : " + getListKelurahan().get(index)  + "\n"
                    + "Pengurus    : " + getListPengurus().get(index)   + "\n"
                    + "Jml Pengajar: " + getListPengajar().get(index)   + "\n"
                    + "Status      : " + listStatus.get(index);
            JOptionPane.showMessageDialog(null, pesan);
        }
    }

    // ===================== GETTER LIST STATUS =====================

    /**
     * Mengembalikan daftar status kepemilikan mushala.
     *
     * @return ArrayList berisi status kepemilikan
     */
    public ArrayList<String> getListStatus() {
        return this.listStatus;
    }

    // ===================== SETTER & GETTER SINGLE =====================

    public void setStatus(String status)   { this.status = status; }
    public String getStatus()              { return this.status; }
}
