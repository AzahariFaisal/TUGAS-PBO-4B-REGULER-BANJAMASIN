/*
 * Nama Project  : 2410010565_Agama
 * Mata Kuliah   : Pemrograman Berbasis Objek
 * Topik         : Sistem Informasi Penyuluhan Agama
 *
 * frameMushala adalah JFrame untuk mengelola data Mushala.
 * Berisi:
 *   - Form input: ID, Nama, Kategori, Kelurahan, Pengurus, Jml Pengajar, Status
 *   - Tombol TAMBAH untuk menyimpan data ke tabel
 *   - JTable untuk menampilkan daftar data mushala yang sudah diinput
 *
 * Kelas Mushala mewarisi Masjid, sehingga frameMushala menambahkan
 * satu field tambahan: "Status" kepemilikan mushala.
 *
 * Mengikuti struktur frameMataKuliah.java dari project KHS dosen.
 */
package Form;

import agama.Mushala;
import javax.swing.table.DefaultTableModel;

/**
 * Jendela form input dan tampilan data Mushala.
 * Menggunakan objek Mushala (yang mewarisi Masjid) untuk menyimpan data.
 *
 * @author 2410010565
 */
public class frameMushala extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger =
            java.util.logging.Logger.getLogger(frameMushala.class.getName());

    /** Objek Mushala sebagai model data (mewarisi kelas Masjid) */
    Mushala objMushala;

    /**
     * Konstruktor frameMushala.
     * Menginisialisasi GUI, objek Mushala, posisi jendela, dan tabel.
     */
    public frameMushala() {
        initComponents();
        // Membuat objek Mushala baru untuk menampung data yang akan diinput
        objMushala = new Mushala();
        // Menempatkan jendela di tengah layar
        this.setLocationRelativeTo(null);
        this.setTitle("Form Data Mushala");
        // Menampilkan tabel awal (kosong)
        tampilDataMushala();
    }

    /**
     * Method untuk memuat ulang data ke dalam JTable.
     * Kolom tabel Mushala sama dengan Masjid ditambah kolom "Status".
     */
    private void tampilDataMushala() {
        // Membuat model tabel dengan kolom sesuai atribut Mushala
        DefaultTableModel modelTabel = new DefaultTableModel();
        modelTabel.addColumn("ID Mushala");
        modelTabel.addColumn("Nama Mushala");
        modelTabel.addColumn("Kategori");
        modelTabel.addColumn("Kelurahan");
        modelTabel.addColumn("Pengurus");
        modelTabel.addColumn("Jml Pengajar");
        modelTabel.addColumn("Status");    // Kolom tambahan khusus Mushala

        // Mengisi baris tabel dari ArrayList objMushala (diwarisi dari Masjid)
        for (int i = 0; i < objMushala.getListId().size(); i++) {
            Object[] barisData = {
                objMushala.getListId().get(i),
                objMushala.getListNama().get(i),
                objMushala.getListKategori().get(i),
                objMushala.getListKelurahan().get(i),
                objMushala.getListPengurus().get(i),
                objMushala.getListPengajar().get(i),
                objMushala.getListStatus().get(i)   // Dari ArrayList Mushala
            };
            modelTabel.addRow(barisData);
        }
        // Menerapkan model ke komponen tabelMushala
        tabelMushala.setModel(modelTabel);
    }

    /**
     * Validasi input: memastikan semua field sudah diisi sebelum disimpan.
     *
     * @return true jika semua field terisi, false jika ada yang kosong
     */
    private boolean validasiInput() {
        if (txtId.getText().trim().isEmpty() ||
            txtNama.getText().trim().isEmpty() ||
            txtKategori.getText().trim().isEmpty() ||
            txtKelurahan.getText().trim().isEmpty() ||
            txtPengurus.getText().trim().isEmpty() ||
            txtPengajar.getText().trim().isEmpty() ||
            cmbStatus.getSelectedItem() == null) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Semua field harus diisi!", "Peringatan",
                    javax.swing.JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }

    /**
     * Mengosongkan semua field input setelah data berhasil ditambahkan.
     */
    private void bersihkanInput() {
        txtId.setText("");
        txtNama.setText("");
        txtKategori.setText("");
        txtKelurahan.setText("");
        txtPengurus.setText("");
        txtPengajar.setText("");
        cmbStatus.setSelectedIndex(0); // Reset dropdown ke pilihan pertama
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
        jLabelStatus    = new javax.swing.JLabel();

        // ===== Deklarasi field input =====
        txtId        = new javax.swing.JTextField();
        txtNama      = new javax.swing.JTextField();
        txtKategori  = new javax.swing.JTextField();
        txtKelurahan = new javax.swing.JTextField();
        txtPengurus  = new javax.swing.JTextField();
        txtPengajar  = new javax.swing.JTextField();

        // Dropdown (ComboBox) untuk status kepemilikan mushala
        cmbStatus = new javax.swing.JComboBox<>(new String[]{
            "Wakaf", "Milik Pribadi", "Pemerintah", "Yayasan"
        });

        // ===== Deklarasi tombol =====
        btnTambah = new javax.swing.JButton();
        btnBersih = new javax.swing.JButton();

        // ===== Deklarasi tabel =====
        jScrollPane1 = new javax.swing.JScrollPane();
        tabelMushala = new javax.swing.JTable();

        // ===== Pengaturan JFrame =====
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        // ===== Konfigurasi label =====
        jLabelId.setText("ID Mushala   :");
        jLabelNama.setText("Nama Mushala :");
        jLabelKategori.setText("Kategori      :");
        jLabelKelurahan.setText("Kelurahan     :");
        jLabelPengurus.setText("Pengurus      :");
        jLabelPengajar.setText("Jml Pengajar  :");
        jLabelStatus.setText("Status         :");

        // ===== Konfigurasi tombol =====
        btnTambah.setText("TAMBAH");
        btnTambah.setBackground(new java.awt.Color(0, 153, 76));
        btnTambah.setForeground(java.awt.Color.WHITE);
        btnTambah.addActionListener(this::btnTambahActionPerformed);

        btnBersih.setText("BERSIH");
        btnBersih.addActionListener(this::btnBersihActionPerformed);

        // ===== Konfigurasi JTable =====
        tabelMushala.setModel(new DefaultTableModel(
            new Object[][] {},
            new String[] {"ID Mushala", "Nama Mushala", "Kategori",
                          "Kelurahan", "Pengurus", "Jml Pengajar", "Status"}
        ));
        jScrollPane1.setViewportView(tabelMushala);

        // ===== Menyusun Layout =====
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);

        int labelW = 135;
        int fieldW = 200;

        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabelId,        labelW, labelW, labelW)
                        .addComponent(txtId,           fieldW, fieldW, fieldW))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabelNama,      labelW, labelW, labelW)
                        .addComponent(txtNama,         fieldW, fieldW, fieldW))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabelKategori,  labelW, labelW, labelW)
                        .addComponent(txtKategori,     fieldW, fieldW, fieldW))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabelKelurahan, labelW, labelW, labelW)
                        .addComponent(txtKelurahan,    fieldW, fieldW, fieldW))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabelPengurus,  labelW, labelW, labelW)
                        .addComponent(txtPengurus,     fieldW, fieldW, fieldW))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabelPengajar,  labelW, labelW, labelW)
                        .addComponent(txtPengajar,     fieldW, fieldW, fieldW))
                    // Field Status menggunakan ComboBox
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabelStatus,    labelW, labelW, labelW)
                        .addComponent(cmbStatus,       fieldW, fieldW, fieldW))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnTambah, 100, 100, 100)
                        .addGap(20)
                        .addComponent(btnBersih, 100, 100, 100))
                    .addComponent(jScrollPane1, 470, 470, Short.MAX_VALUE))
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
                .addGap(8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelStatus).addComponent(cmbStatus))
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
     * Memvalidasi, menyimpan data ke objek Mushala, refresh tabel, bersihkan field.
     *
     * @param evt event aksi dari tombol
     */
    private void btnTambahActionPerformed(java.awt.event.ActionEvent evt) {
        // Cek validasi: semua field harus terisi
        if (!validasiInput()) return;

        // Memasukkan data ke dalam ArrayList objMushala
        // Method input ID, Nama, Kategori, Kelurahan, Pengurus, Pengajar
        // diwarisi dari kelas Masjid (inheritance)
        objMushala.inputId(txtId.getText().trim());
        objMushala.inputNama(txtNama.getText().trim());
        objMushala.inputKategori(txtKategori.getText().trim());
        objMushala.inputKelurahan(txtKelurahan.getText().trim());
        objMushala.inputPengurus(txtPengurus.getText().trim());
        objMushala.inputPengajar(txtPengajar.getText().trim());
        // Method inputStatus() adalah milik kelas Mushala sendiri
        objMushala.inputStatus(cmbStatus.getSelectedItem().toString());

        // Refresh tabel dan bersihkan field
        tampilDataMushala();
        bersihkanInput();

        javax.swing.JOptionPane.showMessageDialog(this,
                "Data Mushala berhasil ditambahkan!", "Info",
                javax.swing.JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Event handler tombol BERSIH.
     * Mengosongkan semua field input.
     *
     * @param evt event aksi dari tombol
     */
    private void btnBersihActionPerformed(java.awt.event.ActionEvent evt) {
        bersihkanInput();
    }

    /**
     * Method main untuk menjalankan frameMushala secara mandiri (opsional).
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
        java.awt.EventQueue.invokeLater(() -> new frameMushala().setVisible(true));
    }

    // ===== Deklarasi variabel komponen =====
    private javax.swing.JLabel      jLabelId, jLabelNama, jLabelKategori;
    private javax.swing.JLabel      jLabelKelurahan, jLabelPengurus, jLabelPengajar, jLabelStatus;
    private javax.swing.JTextField  txtId, txtNama, txtKategori;
    private javax.swing.JTextField  txtKelurahan, txtPengurus, txtPengajar;
    private javax.swing.JComboBox<String> cmbStatus;
    private javax.swing.JButton     btnTambah, btnBersih;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable      tabelMushala;
}
