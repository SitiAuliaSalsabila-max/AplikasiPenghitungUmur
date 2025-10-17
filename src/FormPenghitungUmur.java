/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

/**
 * Aplikasi Penghitung Umur
 * Fitur:
 * - Menghitung umur berdasarkan tanggal lahir yang dipilih dari JDateChooser
 * - Menampilkan umur dalam tahun, bulan, hari
 * - Menampilkan ulang tahun berikutnya dan peristiwa penting pada tanggal lahir
 * - Menggunakan tombol Hitung & Reset
 */

 import java.time.*;
 import java.time.temporal.ChronoUnit;
 import java.text.SimpleDateFormat;
 import java.util.Date;
 import javax.swing.JOptionPane;
 
 public class FormPenghitungUmur extends javax.swing.JFrame {
 
     public FormPenghitungUmur() {
         initComponents();
         setTitle("Aplikasi Penghitung Umur");
         setLocationRelativeTo(null);
 
         // Ubah label agar sesuai tampilan
         lblJudul.setText("Aplikasi Penghitung Umur");
         lblTanggalLahir.setText("Pilih Tanggal Lahir:");
         lblUmur.setText("Umur Anda:");
         lblNextBirthday.setText("Ulang Tahun Berikutnya:");
         lblEvent.setText("Peristiwa Penting pada Tanggal Lahir:");
         btnHitung.setLabel("Hitung");
         btnReset.setLabel("Reset");
 
         // Listener otomatis: hitung umur saat tanggal diubah
         dateChooser.addPropertyChangeListener(evt -> {
             if ("date".equals(evt.getPropertyName())) {
                 hitungUmur();
             }
         });
 
         // Listener tombol Hitung
         btnHitung.addActionListener(e -> hitungUmur());
 
         // Listener tombol Reset
         btnReset.addActionListener(e -> resetForm());
     }
 
     // Metode untuk menghitung umur dan variasi
     private void hitungUmur() {
         Date tanggalDipilih = dateChooser.getDate();
         if (tanggalDipilih == null) {
             JOptionPane.showMessageDialog(this, "Silakan pilih tanggal lahir terlebih dahulu!");
             return;
         }
 
         LocalDate tglLahir = Instant.ofEpochMilli(tanggalDipilih.getTime())
                 .atZone(ZoneId.systemDefault()).toLocalDate();
         LocalDate hariIni = LocalDate.now();
 
         if (tglLahir.isAfter(hariIni)) {
             JOptionPane.showMessageDialog(this, "Tanggal lahir tidak boleh di masa depan!");
             return;
         }
 
         // Hitung umur
         Period umur = Period.between(tglLahir, hariIni);
         txtUmur.setText(umur.getYears() + " tahun, " + umur.getMonths() + " bulan, " + umur.getDays() + " hari");
 
         // Hitung ulang tahun berikutnya
         LocalDate nextBirthday = tglLahir.withYear(hariIni.getYear());
         if (!nextBirthday.isAfter(hariIni)) {
             nextBirthday = nextBirthday.plusYears(1);
         }
         long hariMenuju = ChronoUnit.DAYS.between(hariIni, nextBirthday);
         txtNextBirthday.setText(nextBirthday.format(java.time.format.DateTimeFormatter.ofPattern("dd MMMM yyyy"))
                 + " (" + hariMenuju + " hari lagi)");
 
         // Tentukan peristiwa penting
         SimpleDateFormat sdf = new SimpleDateFormat("dd-MM");
         String key = sdf.format(tanggalDipilih);
         txtEvent.setText(peristiwaPenting(key));
     }
 
     // Reset form ke kondisi awal
     private void resetForm() {
         dateChooser.setDate(null);
         txtUmur.setText("");
         txtNextBirthday.setText("");
         txtEvent.setText("");
     }
 
     // Event nasional sederhana
     private String peristiwaPenting(String tanggal) {
         switch (tanggal) {
             case "17-08": return "Hari Kemerdekaan Indonesia 🇮🇩";
             case "25-12": return "Hari Natal 🎄";
             case "01-01": return "Tahun Baru 🎉";
             case "14-02": return "Valentine's Day ❤️";
             case "22-04": return "Hari Bumi 🌍";
             default: return "Tidak ada peristiwa nasional pada tanggal ini.";
         }
     }
 
     @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        lblJudul = new java.awt.Label();
        lblTanggalLahir = new java.awt.Label();
        lblUmur = new java.awt.Label();
        lblNextBirthday = new java.awt.Label();
        lblEvent = new java.awt.Label();
        dateChooser = new com.toedter.calendar.JDateChooser();
        txtUmur = new java.awt.TextField();
        txtNextBirthday = new java.awt.TextField();
        txtEvent = new java.awt.TextField();
        btnHitung = new java.awt.Button();
        btnReset = new java.awt.Button();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lblJudul.setText("label1");

        lblTanggalLahir.setText("label2");

        lblUmur.setText("label3");

        lblNextBirthday.setText("label4");

        lblEvent.setText("label5");

        txtUmur.setText("textField1");

        txtNextBirthday.setText("textField2");

        txtEvent.setText("textField3");

        btnHitung.setLabel("button1");

        btnReset.setLabel("button2");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(69, 69, 69)
                .addComponent(lblJudul, javax.swing.GroupLayout.PREFERRED_SIZE, 253, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(lblEvent, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 62, Short.MAX_VALUE)
                            .addComponent(lblNextBirthday, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lblUmur, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lblTanggalLahir, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(58, 58, 58)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtUmur, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtNextBirthday, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtEvent, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(dateChooser, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(btnHitung, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 212, Short.MAX_VALUE)
                        .addComponent(btnReset, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(97, 97, 97)))
                .addGap(20, 20, 20))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblJudul, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(lblTanggalLahir, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(dateChooser, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(22, 22, 22)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblUmur, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtUmur, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addComponent(lblNextBirthday, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtNextBirthday, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addComponent(lblEvent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addComponent(txtEvent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(28, 28, 28)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btnHitung, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnReset, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(77, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(27, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(11, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
 
 
     public static void main(String args[]) {
         java.awt.EventQueue.invokeLater(() -> new FormPenghitungUmur().setVisible(true));
     }
 
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private java.awt.Button btnHitung;
    private java.awt.Button btnReset;
    private com.toedter.calendar.JDateChooser dateChooser;
    private javax.swing.JPanel jPanel1;
    private java.awt.Label lblEvent;
    private java.awt.Label lblJudul;
    private java.awt.Label lblNextBirthday;
    private java.awt.Label lblTanggalLahir;
    private java.awt.Label lblUmur;
    private java.awt.TextField txtEvent;
    private java.awt.TextField txtNextBirthday;
    private java.awt.TextField txtUmur;
    // End of variables declaration//GEN-END:variables
 }
