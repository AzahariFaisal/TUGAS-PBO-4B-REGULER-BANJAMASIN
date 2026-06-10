/*
 * Nama Project  : 2410010565_Agama
 * Mata Kuliah   : Pemrograman Berbasis Objek
 * Topik         : Sistem Informasi Penyuluhan Agama
 *
 * frameUtama adalah JFrame pertama yang muncul saat program dijalankan.
 * Berisi dua tombol navigasi:
 *   1. "Form Masjid"  -> membuka frameMasjid
 *   2. "Form Mushala" -> membuka frameMushala
 *
 * Mengikuti struktur frameUtama.java dari project KHS dosen.
 */
package Form;

/**
 * Jendela utama aplikasi Sistem Informasi Penyuluhan Agama.
 * Berfungsi sebagai halaman awal / menu navigasi utama.
 *
 * @author 2410010565
 */
public class frameUtama extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger =
            java.util.logging.Logger.getLogger(frameUtama.class.getName());

    /**
     * Konstruktor frameUtama.
     * Memanggil initComponents() untuk membangun komponen GUI,
     * lalu menempatkan jendela di tengah layar.
     */
    public frameUtama() {
        initComponents();
        // Menempatkan jendela di tengah layar
        this.setLocationRelativeTo(null);
        // Mengatur judul jendela
        this.setTitle("Sistem Informasi Penyuluhan Agama - Menu Utama");
    }

    /**
     * Method initComponents() membuat dan menyusun semua komponen GUI.
     * Dibuat manual (tidak pakai drag-drop NetBeans) agar bisa dibaca dosen.
     */
    @SuppressWarnings("unchecked")
    private void initComponents() {

        // ===== Deklarasi komponen =====
        jLabelJudul = new javax.swing.JLabel();
        jLabelNPM   = new javax.swing.JLabel();
        btnMasjid   = new javax.swing.JButton();
        btnMushala  = new javax.swing.JButton();

        // ===== Pengaturan JFrame =====
        // Menutup program saat jendela utama ditutup
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        // ===== Konfigurasi Label Judul =====
        jLabelJudul.setText("Sistem Informasi Penyuluhan Agama");
        jLabelJudul.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 16));
        jLabelJudul.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        // ===== Konfigurasi Label NPM =====
        jLabelNPM.setText("NPM: 2410010565");
        jLabelNPM.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 12));
        jLabelNPM.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        // ===== Konfigurasi Tombol Form Masjid =====
        btnMasjid.setText("Form Masjid");
        // Saat diklik, buka jendela frameMasjid
        btnMasjid.addActionListener(this::btnMasjidActionPerformed);

        // ===== Konfigurasi Tombol Form Mushala =====
        btnMushala.setText("Form Mushala");
        // Saat diklik, buka jendela frameMushala
        btnMushala.addActionListener(this::btnMushalaActionPerformed);

        // ===== Menyusun Layout menggunakan GroupLayout =====
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);

        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            // Label judul memenuhi lebar panel
            .addComponent(jLabelJudul, javax.swing.GroupLayout.DEFAULT_SIZE, 400, Short.MAX_VALUE)
            .addComponent(jLabelNPM,   javax.swing.GroupLayout.DEFAULT_SIZE, 400, Short.MAX_VALUE)
            // Dua tombol berjejer di tengah
            .addGroup(javax.swing.GroupLayout.Alignment.CENTER,
                layout.createSequentialGroup()
                    .addContainerGap(60, Short.MAX_VALUE)
                    .addComponent(btnMasjid,  150, 150, 150)
                    .addGap(40, 40, 40)
                    .addComponent(btnMushala, 150, 150, 150)
                    .addContainerGap(60, Short.MAX_VALUE))
        );

        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(jLabelJudul)
                .addGap(5, 5, 5)
                .addComponent(jLabelNPM)
                .addGap(50, 50, 50)
                // Dua tombol sejajar secara vertikal
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnMasjid,  40, 40, 40)
                    .addComponent(btnMushala, 40, 40, 40))
                .addContainerGap(60, Short.MAX_VALUE))
        );

        pack();
    }

    /**
     * Event handler tombol "Form Masjid".
     * Membuka jendela frameMasjid saat tombol diklik.
     *
     * @param evt event aksi dari tombol
     */
    private void btnMasjidActionPerformed(java.awt.event.ActionEvent evt) {
        // Membuka form input data Masjid
        new frameMasjid().setVisible(true);
    }

    /**
     * Event handler tombol "Form Mushala".
     * Membuka jendela frameMushala saat tombol diklik.
     *
     * @param evt event aksi dari tombol
     */
    private void btnMushalaActionPerformed(java.awt.event.ActionEvent evt) {
        // Membuka form input data Mushala
        new frameMushala().setVisible(true);
    }

    /**
     * Method main untuk menjalankan frameUtama secara mandiri (opsional).
     * Biasanya program dijalankan dari Agama.java (main class).
     *
     * @param args argumen command line
     */
    public static void main(String args[]) {
        // Mengatur Look and Feel ke Nimbus jika tersedia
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
        // Menampilkan jendela utama
        java.awt.EventQueue.invokeLater(() -> new frameUtama().setVisible(true));
    }

    // ===== Deklarasi variabel komponen =====
    private javax.swing.JLabel  jLabelJudul;
    private javax.swing.JLabel  jLabelNPM;
    private javax.swing.JButton btnMasjid;
    private javax.swing.JButton btnMushala;
}
