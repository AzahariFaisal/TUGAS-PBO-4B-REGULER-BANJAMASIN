/*
 * Nama Project  : 2410010565_Agama
 * Mata Kuliah   : Pemrograman Berbasis Objek
 * Topik         : Sistem Informasi Penyuluhan Agama
 *
 * Kelas Masjid diambil dari tabel 'Masjid' pada Class Diagram jurnal:
 * "Sistem Informasi Kegiatan Penyuluhan Agama di KUA Kecamatan Coblong"
 *
 * Atribut yang digunakan sesuai kolom tabel dari Class Diagram:
 *   - id_masjid, nama_md, kategori_md, kelurahan, triwulan,
 *     fb_badal, lua_tanah, lua_bangunan, thn_bangun, pengurus, pengajar
 */
package agama;

import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 * Kelas Masjid merepresentasikan data lembaga masjid binaan KUA.
 * Kelas ini menyimpan daftar data masjid menggunakan ArrayList,
 * dan menyediakan method untuk input, pencarian, dan pengambilan data.
 *
 * @author 2410010565
 */
public class Masjid {

    // ===================== ATRIBUT SINGLE OBJECT =====================
    /** ID unik masjid */
    private String idMasjid;
    /** Nama masjid */
    private String namaMasjid;
    /** Kategori masjid (Masjid Agung, Jami, dll) */
    private String kategori;
    /** Nama kelurahan lokasi masjid */
    private String kelurahan;
    /** Nama pengurus masjid */
    private String pengurus;
    /** Jumlah tenaga pengajar di masjid */
    private String jumlahPengajar;

    // ===================== ATRIBUT LIST (ArrayList) =====================
    /** Daftar ID masjid */
    private ArrayList<String> listId;
    /** Daftar nama masjid */
    private ArrayList<String> listNama;
    /** Daftar kategori masjid */
    private ArrayList<String> listKategori;
    /** Daftar kelurahan masjid */
    private ArrayList<String> listKelurahan;
    /** Daftar pengurus masjid */
    private ArrayList<String> listPengurus;
    /** Daftar jumlah pengajar masjid */
    private ArrayList<String> listPengajar;

    // ===================== KONSTRUKTOR =====================

    /**
     * Konstruktor default: menginisialisasi semua ArrayList agar siap dipakai.
     */
    public Masjid() {
        this.listId        = new ArrayList<>();
        this.listNama      = new ArrayList<>();
        this.listKategori  = new ArrayList<>();
        this.listKelurahan = new ArrayList<>();
        this.listPengurus  = new ArrayList<>();
        this.listPengajar  = new ArrayList<>();
    }

    /**
     * Konstruktor dengan parameter: membuat objek Masjid dengan data lengkap
     * sekaligus menginisialisasi ArrayList.
     *
     * @param id        ID masjid
     * @param nama      Nama masjid
     * @param kategori  Kategori masjid
     * @param kelurahan Kelurahan lokasi masjid
     * @param pengurus  Nama pengurus
     * @param pengajar  Jumlah pengajar
     */
    public Masjid(String id, String nama, String kategori,
                  String kelurahan, String pengurus, String pengajar) {
        this.idMasjid      = id;
        this.namaMasjid    = nama;
        this.kategori      = kategori;
        this.kelurahan     = kelurahan;
        this.pengurus      = pengurus;
        this.jumlahPengajar = pengajar;
        // Tetap inisialisasi ArrayList walau menggunakan konstruktor berparameter
        this.listId        = new ArrayList<>();
        this.listNama      = new ArrayList<>();
        this.listKategori  = new ArrayList<>();
        this.listKelurahan = new ArrayList<>();
        this.listPengurus  = new ArrayList<>();
        this.listPengajar  = new ArrayList<>();
    }

    // ===================== METHOD INPUT (menambahkan data ke ArrayList) =====================

    /** Menambahkan ID masjid ke dalam daftar */
    public void inputId(String id) {
        this.listId.add(id);
    }

    /** Menambahkan nama masjid ke dalam daftar */
    public void inputNama(String nama) {
        this.listNama.add(nama);
    }

    /** Menambahkan kategori masjid ke dalam daftar */
    public void inputKategori(String kategori) {
        this.listKategori.add(kategori);
    }

    /** Menambahkan nama kelurahan ke dalam daftar */
    public void inputKelurahan(String kelurahan) {
        this.listKelurahan.add(kelurahan);
    }

    /** Menambahkan nama pengurus ke dalam daftar */
    public void inputPengurus(String pengurus) {
        this.listPengurus.add(pengurus);
    }

    /** Menambahkan jumlah pengajar ke dalam daftar */
    public void inputPengajar(String pengajar) {
        this.listPengajar.add(pengajar);
    }

    // ===================== METHOD PENCARIAN =====================

    /**
     * Mencari posisi index data berdasarkan ID masjid.
     * Menampilkan pesan jika data tidak ditemukan.
     *
     * @param id ID masjid yang dicari
     * @return index posisi data, atau -1 jika tidak ditemukan
     */
    public int getIndexData(String id) {
        int index = this.listId.indexOf(id);
        if (index < 0) {
            JOptionPane.showMessageDialog(null, "Data Masjid dengan ID '" + id + "' tidak ditemukan!");
        }
        return index;
    }

    /**
     * Mencari dan menampilkan detail data masjid berdasarkan ID.
     * Informasi ditampilkan dalam kotak dialog.
     *
     * @param id ID masjid yang ingin ditampilkan
     */
    public void cariDataMasjid(String id) {
        int index = getIndexData(id);
        if (index >= 0) {
            // Menyusun pesan informasi data masjid
            String pesan = "=== DATA MASJID ===" + "\n"
                    + "ID Masjid   : " + listId.get(index)        + "\n"
                    + "Nama        : " + listNama.get(index)       + "\n"
                    + "Kategori    : " + listKategori.get(index)   + "\n"
                    + "Kelurahan   : " + listKelurahan.get(index)  + "\n"
                    + "Pengurus    : " + listPengurus.get(index)   + "\n"
                    + "Jml Pengajar: " + listPengajar.get(index);
            JOptionPane.showMessageDialog(null, pesan);
        }
    }

    // ===================== METHOD GETTER LIST =====================

    /** Mengembalikan daftar ID masjid */
    public ArrayList<String> getListId()        { return this.listId; }

    /** Mengembalikan daftar nama masjid */
    public ArrayList<String> getListNama()       { return this.listNama; }

    /** Mengembalikan daftar kategori masjid */
    public ArrayList<String> getListKategori()   { return this.listKategori; }

    /** Mengembalikan daftar kelurahan masjid */
    public ArrayList<String> getListKelurahan()  { return this.listKelurahan; }

    /** Mengembalikan daftar pengurus masjid */
    public ArrayList<String> getListPengurus()   { return this.listPengurus; }

    /** Mengembalikan daftar jumlah pengajar masjid */
    public ArrayList<String> getListPengajar()   { return this.listPengajar; }

    // ===================== SETTER & GETTER SINGLE OBJECT =====================

    public void setIdMasjid(String id)         { this.idMasjid = id; }
    public void setNamaMasjid(String nama)     { this.namaMasjid = nama; }
    public void setKategori(String kategori)   { this.kategori = kategori; }
    public void setKelurahan(String kelurahan) { this.kelurahan = kelurahan; }
    public void setPengurus(String pengurus)   { this.pengurus = pengurus; }
    public void setJumlahPengajar(String p)    { this.jumlahPengajar = p; }

    public String getIdMasjid()       { return this.idMasjid; }
    public String getNamaMasjid()     { return this.namaMasjid; }
    public String getKategori()       { return this.kategori; }
    public String getKelurahan()      { return this.kelurahan; }
    public String getPengurus()       { return this.pengurus; }
    public String getJumlahPengajar() { return this.jumlahPengajar; }
}
