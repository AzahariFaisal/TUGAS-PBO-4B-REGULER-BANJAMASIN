/*
 * Nama Project  : 2410010565_Agama
 * Mata Kuliah   : Pemrograman Berbasis Objek
 * Topik         : Sistem Informasi Penyuluhan Agama
 *
 * frameMasjid adalah JFrame untuk mengelola data Masjid.
 * Berisi:
 *   - Form input: ID, Nama, Kategori, Kelurahan, Pengurus, Jml Pengajar
 *   - Tombol TAMBAH untuk menyimpan data ke tabel
 *   - JTable untuk menampilkan daftar data masjid yang sudah diinput
 *
 * Mengikuti struktur frameMataKuliah.java dari project KHS dosen.
 */
package Form;

import agama.Masjid;
import javax.swing.table.DefaultTableModel;

/**
 * Jendela form input dan tampilan data Masjid.
 * Menggunakan objek Masjid untuk menyimpan data secara sementara (in-memory).
 *
 * @author 2410010565
 */
public class frameMasjid extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger =
            java.util.logging.Logger.getLogger(frameMasjid.class.getName());

    /** Objek Masjid sebagai model data (menyimpan semua data yang diinput) */
    Masjid objMasjid;

    /**
     * Konstruktor frameMasjid.
     * Menginisialisasi komponen GUI, objek Masjid, posisi jendela,
     * dan menampilkan tabel awal (kosong).
     */
    public frameMasjid() {
        initComponents();
        // Membuat objek Masjid baru untuk menampung data yang akan diinput
        objMasjid = new Masjid();
        // Menempatkan jendela di tengah layar
        this.setLocationRelativeTo(null);
        this.setTitle("Form Data Masjid");
        // Menampilkan tabel (awal kosong)
        tampilDataMasjid();
    }

    /**
     * Method untuk memuat ulang data ke dalam JTable.
     * Dipanggil setiap kali data baru berhasil ditambahkan,
     * sehingga tabel selalu menampilkan data terbaru.
     */
    private void tampilDataMasjid() {
        // Membuat model tabel dengan kolom sesuai atribut Masjid
        DefaultTableModel modelTabel = new DefaultTableModel();
        modelTabel.addColumn("ID Masjid");
        modelTabel.addColumn("Nama Masjid");
        modelTabel.addColumn("Kategori");
        modelTabel.addColumn("Kelurahan");
        modelTabel.addColumn("Pengurus");
        modelTabel.addColumn("Jml Pengajar");

        // Mengisi baris tabel dari ArrayList objMasjid
        for (int i = 0; i < objMasjid.getListId().size(); i++) {
            Object[] barisData = {
                objMasjid.getListId().get(i),
                objMasjid.getListNama().get(i),
                objMasjid.getListKategori().get(i),
                objMasjid.getListKelurahan().get(i),
                objMasjid.getListPengurus().get(i),
                objMasjid.getListPengajar().get(i)
            };
            modelTabel.addRow(barisData);
        }
        // Menerapkan model ke komponen tabelMasjid
        tabelMasjid.setModel(modelTabel);
    }

    /**
     * Method untuk memvalidasi apakah semua field sudah diisi.
     * Mencegah input data kosong ke dalam tabel.
     *
     * @return true jika semua field terisi, false jika ada yang kosong
     */
    private boolean validasiInput() {
        if (txtId.getText().trim().isEmpty() ||
            txtNama.getText().trim().isEmpty() ||
            txtKategori.getText().trim().isEmpty() ||
            txtKelurahan.getText().trim().isEmpty() ||
            txtPengurus.getText().trim().isEmpty() ||
            txtPengajar.getText().trim().isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Semua field harus diisi!", "Peringatan",
                    javax.swing.JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }

    /**
     * Method untuk mengosongkan semua field input setelah data ditambahkan.
     */
    private void bersihkanInput() {
        txtId.setText("");
        txtNama.setText("");
        txtKategori.setText("");
        txtKelurahan.setText("");
        txtPengurus.setText("");
        txtPengajar.setText("");
        // Fokus kembali ke field ID agar input berikutnya mudah
        txtId.requestFocus();
    }

    /**
     * Membangun dan menyusun semua komponen GUI secara manual.
     */
    @SuppressWarnings("unchecked")
    private void initComponents() {

        // ===== Deklarasi label =====
        jLabelId        = new javax.swing.JLabel();
        jLabelNama      = new javax.swing.JLabel();
        jLabelKategori  = new javax.swing.JLabel();
        jLabelKelurahan = new javax.swing.JLabel();
        jLabelPengurus  = new javax.swing.JLabel();
        jLabelPengajar  = new javax.swing.JLabel();

        // ===== Deklarasi field input =====
        txtId        = new javax.swing.JTextField();
        txtNama      = new javax.swing.JTextField();
        txtKategori  = new javax.swing.JTextField();
        txtKelurahan = new javax.swing.JTextField();
        txtPengurus  = new javax.swing.JTextField();
        txtPengajar  = new javax.swing.JTextField();

        // ===== Deklarasi tombol =====
        btnTambah = new javax.swing.JButton();
        btnBersih = new javax.swing.JButton();

        // ===== Deklarasi tabel =====
        jScrollPane1 = new javax.swing.JScrollPane();
        tabelMasjid  = new javax.swing.JTable();

        // ===== Pengaturan JFrame =====
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        // ===== Konfigurasi label =====
        jLabelId.setText("ID Masjid   :");
        jLabelNama.setText("Nama Masjid :");
        jLabelKategori.setText("Kategori     :");
        jLabelKelurahan.setText("Kelurahan    :");
        jLabelPengurus.setText("Pengurus     :");
        jLabelPengajar.setText("Jml Pengajar :");

        // ===== Konfigurasi tombol TAMBAH =====
        btnTambah.setText("TAMBAH");
        btnTambah.setBackground(new java.awt.Color(0, 102, 204));
        btnTambah.setForeground(java.awt.Color.WHITE);
        btnTambah.addActionListener(this::btnTambahActionPerformed);

        // ===== Konfigurasi tombol BERSIH =====
        btnBersih.setText("BERSIH");
        btnBersih.addActionListener(this::btnBersihActionPerformed);

        // ===== Konfigurasi JTable =====
        // Tabel awal kosong, akan diisi oleh tampilDataMasjid()
        tabelMasjid.setModel(new DefaultTableModel(
            new Object[][] {},
            new String[] {"ID Masjid", "Nama Masjid", "Kategori",
                          "Kelurahan", "Pengurus", "Jml Pengajar"}
        ));
        jScrollPane1.setViewportView(tabelMasjid);

        // ===== Menyusun Layout =====
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);

        // Lebar label seragam
        int labelW = 130;
        int fieldW = 200;

        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    // Baris ID
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabelId,        labelW, labelW, labelW)
                        .addComponent(txtId,           fieldW, fieldW, fieldW))
                    // Baris Nama
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabelNama,      labelW, labelW, labelW)
                        .addComponent(txtNama,         fieldW, fieldW, fieldW))
                    // Baris Kategori
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabelKategori,  labelW, labelW, labelW)
                        .addComponent(txtKategori,     fieldW, fieldW, fieldW))
                    // Baris Kelurahan
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabelKelurahan, labelW, labelW, labelW)
                        .addComponent(txtKelurahan,    fieldW, fieldW, fieldW))
                    // Baris Pengurus
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabelPengurus,  labelW, labelW, labelW)
                        .addComponent(txtPengurus,     fieldW, fieldW, fieldW))
                    // Baris Jml Pengajar
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabelPengajar,  labelW, labelW, labelW)
                        .addComponent(txtPengajar,     fieldW, fieldW, fieldW))
                    // Baris tombol
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnTambah, 100, 100, 100)
                        .addGap(20)
                        .addComponent(btnBersih, 100, 100, 100))
                    // Tabel
                    .addComponent(jScrollPane1, 450, 450, Short.MAX_VALUE))
                .addGap(20))
        );

        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelId).addComponent(txtId))
                .addGap(8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelNama).addComponent(txtNama))
                .addGap(8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelKategori).addComponent(txtKategori))
                .addGap(8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelKelurahan).addComponent(txtKelurahan))
                .addGap(8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelPengurus).addComponent(txtPengurus))
                .addGap(8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelPengajar).addComponent(txtPengajar))
                .addGap(15)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnTambah, 30, 30, 30)
                    .addComponent(btnBersih, 30, 30, 30))
                .addGap(15)
                .addComponent(jScrollPane1, 150, 150, 150)
                .addGap(20))
        );

        pack();
    }

    /**
     * Event handler tombol TAMBAH.
     * Memvalidasi input, menyimpan data ke objek Masjid,
     * lalu memperbarui tampilan tabel dan membersihkan field.
     *
     * @param evt event aksi dari tombol
     */
    private void btnTambahActionPerformed(java.awt.event.ActionEvent evt) {
        // Cek validasi: semua field harus terisi
        if (!validasiInput()) return;

        // Memasukkan data dari field input ke dalam ArrayList objMasjid
        objMasjid.inputId(txtId.getText().trim());
        objMasjid.inputNama(txtNama.getText().trim());
        objMasjid.inputKategori(txtKategori.getText().trim());
        objMasjid.inputKelurahan(txtKelurahan.getText().trim());
        objMasjid.inputPengurus(txtPengurus.getText().trim());
        objMasjid.inputPengajar(txtPengajar.getText().trim());

        // Memuat ulang tabel agar menampilkan data terbaru
        tampilDataMasjid();
        // Membersihkan semua field setelah data berhasil ditambahkan
        bersihkanInput();

        javax.swing.JOptionPane.showMessageDialog(this,
                "Data Masjid berhasil ditambahkan!", "Info",
                javax.swing.JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Event handler tombol BERSIH.
     * Mengosongkan semua field input tanpa menyimpan data.
     *
     * @param evt event aksi dari tombol
     */
    private void btnBersihActionPerformed(java.awt.event.ActionEvent evt) {
        // Membersihkan semua field input
        bersihkanInput();
    }

    /**
     * Method main untuk menjalankan frameMasjid secara mandiri (opsional).
     *
     * @param args argumen command line
     */
    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info :
                    javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        java.awt.EventQueue.invokeLater(() -> new frameMasjid().setVisible(true));
    }

    // ===== Deklarasi variabel komponen =====
    private javax.swing.JLabel      jLabelId, jLabelNama, jLabelKategori;
    private javax.swing.JLabel      jLabelKelurahan, jLabelPengurus, jLabelPengajar;
    private javax.swing.JTextField  txtId, txtNama, txtKategori;
    private javax.swing.JTextField  txtKelurahan, txtPengurus, txtPengajar;
    private javax.swing.JButton     btnTambah, btnBersih;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable      tabelMasjid;
}
