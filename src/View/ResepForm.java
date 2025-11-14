package view;


import controller.ResepController;
import model.DataManager;
import model.Resep;


import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.util.ArrayList;
/**
 * ResepForm
 * ---------
 * Form utama aplikasi Resep Masakan Sederhana.
 *
 * Fitur:
 *  - Tambah / Ubah / Hapus resep
 *  - Menampilkan daftar resep dalam JList
 *  - Simpan & Muat data ke file (.dat) melalui serialisasi objek
 *
 * Arsitektur:
 *  - MVC sederhana:
 *      Model      : Resep
 *      Controller : ResepController
 *      View       : ResepForm (file ini)
 */
public class ResepForm extends javax.swing.JFrame {

    // Controller untuk CRUD
    private ResepController controller;

    // Model untuk JList
    private DefaultListModel<String> listModel;

    /**
     * Constructor utama
     * Memanggil initComponents() (NetBeans auto-generated) + initLogic()
     */
    public ResepForm() {
        initComponents();   // desain GUI
        initLogic();        // event & logic backend
    }

    /**
     * Inisialisasi event handler, controller, list model, dan isi combobox
     */
    private void initLogic() {

        controller = new ResepController();
        listModel = new DefaultListModel<>();
        listResep.setModel(listModel);

        // Kosongkan default text
        txtNama.setText("");
        TxtBahan.setText("");
        txtLangkah.setText("");

        // Isi kategori
        cmbKategori.removeAllItems();
        cmbKategori.addItem("Makanan");
        cmbKategori.addItem("Minuman");
        cmbKategori.addItem("Dessert");
        cmbKategori.addItem("Lainnya");

        // Label tombol
        btnTambah.setText("Tambah");
        btnUbah.setText("Ubah");
        btnHapus.setText("Hapus");
        btnSimpan.setText("Simpan (.dat)");
        btnMuat.setText("Muat (.dat)");

        // Event button
        btnTambah.addActionListener(e -> aksiTambah());
        btnUbah.addActionListener(e -> aksiUbah());
        btnHapus.addActionListener(e -> aksiHapus());
        btnSimpan.addActionListener(e -> aksiSimpan());
        btnMuat.addActionListener(e -> aksiMuat());

        // Event double click list untuk menampilkan detail
        listResep.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    int idx = listResep.getSelectedIndex();
                    if (idx >= 0) tampilkanDetail(idx);
                }
            }
        });
    }

    /**************************************************
     * ================  FUNGSI TOMBOL  ===============
     **************************************************/

    /**
     * Tambah resep baru dari form
     */
    private void aksiTambah() {
        String nama = txtNama.getText().trim();
        if (nama.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama resep tidak boleh kosong.");
            return;
        }

        String kategori = (String) cmbKategori.getSelectedItem();
        String bahan = TxtBahan.getText();
        String langkah = txtLangkah.getText();

        Resep r = new Resep(nama, kategori, bahan, langkah);
        controller.tambah(r);

        refreshList();
        clearForm();
    }

    /**
     * Ubah resep yang dipilih
     */
    private void aksiUbah() {
        int idx = listResep.getSelectedIndex();
        if (idx < 0) {
            JOptionPane.showMessageDialog(this, "Pilih item yang ingin diubah.");
            return;
        }

        String nama = txtNama.getText().trim();
        if (nama.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama resep tidak boleh kosong.");
            return;
        }

        String kategori = (String) cmbKategori.getSelectedItem();
        String bahan = TxtBahan.getText();
        String langkah = txtLangkah.getText();

        Resep r = new Resep(nama, kategori, bahan, langkah);
        controller.ubah(idx, r);

        refreshList();
        clearForm();
    }

    /**
     * Hapus resep
     */
    private void aksiHapus() {
        int idx = listResep.getSelectedIndex();

        if (idx < 0) {
            JOptionPane.showMessageDialog(this, "Pilih item yang ingin dihapus.");
            return;
        }

        int konf = JOptionPane.showConfirmDialog(
                this, "Yakin ingin menghapus?", "Konfirmasi", JOptionPane.YES_NO_OPTION
        );

        if (konf == JOptionPane.YES_OPTION) {
            controller.hapus(idx);
            refreshList();
            clearForm();
        }
    }

    /**
     * Simpan data resep ke file menggunakan serialisasi
     */
    private void aksiSimpan() {
        JFileChooser fc = new JFileChooser();
        fc.setDialogTitle("Simpan data (.dat)");

        if (fc.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            File f = fc.getSelectedFile();

            try {
                DataManager.simpanObjek(controller.semua(), f);
                JOptionPane.showMessageDialog(this, "Data berhasil disimpan!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Gagal menyimpan: " + ex.getMessage());
            }
        }
    }

    /**
     * Muat data resep dari file .dat
     */
    private void aksiMuat() {
        JFileChooser fc = new JFileChooser();
        fc.setDialogTitle("Muat data (.dat)");

        if (fc.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            File f = fc.getSelectedFile();

            try {
                ArrayList<Resep> list = DataManager.muatObjek(f);
                controller.setSemua(list);
                refreshList();

                JOptionPane.showMessageDialog(this, "Data berhasil dimuat!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Gagal memuat: " + ex.getMessage());
            }
        }
    }

    /**************************************************
     * ===============  FUNGSI PENDUKUNG  ==============
     **************************************************/

    /**
     * Menampilkan ulang isi JList
     */
    private void refreshList() {
        listModel.clear();
        for (Resep r : controller.semua()) {
            listModel.addElement(r.toString());
        }
    }

    /**
     * Kosongkan semua input
     */
    private void clearForm() {
        txtNama.setText("");
        TxtBahan.setText("");
        txtLangkah.setText("");
        cmbKategori.setSelectedIndex(0);
        listResep.clearSelection();
    }

    /**
     * Tampilkan detail resep berdasarkan index
     */
    private void tampilkanDetail(int idx) {
        Resep r = controller.semua().get(idx);
        txtNama.setText(r.getNama());
        cmbKategori.setSelectedItem(r.getKategori());
        TxtBahan.setText(r.getBahan());
        txtLangkah.setText(r.getLangkah());
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlAtas = new javax.swing.JPanel();
        txtNama = new javax.swing.JTextField();
        cmbKategori = new javax.swing.JComboBox<>();
        lblJudul = new javax.swing.JLabel();
        lblNamaResep = new javax.swing.JLabel();
        lblKategori = new javax.swing.JLabel();
        txtBahan = new javax.swing.JScrollPane();
        TxtBahan = new javax.swing.JTextArea();
        lblBahan = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtLangkah = new javax.swing.JTextArea();
        lblLangkah = new javax.swing.JLabel();
        btnTambah = new javax.swing.JButton();
        btnUbah = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        pnlBawah = new javax.swing.JPanel();
        btnMuat = new javax.swing.JButton();
        btnSimpan = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        listResep = new javax.swing.JList<>();
        lblDaftar = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(0, 204, 204));

        cmbKategori.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Makanan", "minuman", "desert" }));

        lblJudul.setText("Aplikasi Resep Masakan Sederhana");

        lblNamaResep.setText("Nama Resep  :");

        lblKategori.setText("Kategori          :");

        TxtBahan.setColumns(20);
        TxtBahan.setRows(5);
        txtBahan.setViewportView(TxtBahan);

        lblBahan.setText("Bahan-bahan");

        txtLangkah.setColumns(20);
        txtLangkah.setRows(5);
        jScrollPane1.setViewportView(txtLangkah);

        lblLangkah.setText("Langkah-langkah");

        btnTambah.setText("Tambah");

        btnUbah.setText("Ubah");
        btnUbah.setToolTipText("");

        btnHapus.setText("Hapus");

        javax.swing.GroupLayout pnlAtasLayout = new javax.swing.GroupLayout(pnlAtas);
        pnlAtas.setLayout(pnlAtasLayout);
        pnlAtasLayout.setHorizontalGroup(
            pnlAtasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlAtasLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlAtasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pnlAtasLayout.createSequentialGroup()
                        .addGroup(pnlAtasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(lblJudul)
                            .addGroup(pnlAtasLayout.createSequentialGroup()
                                .addGroup(pnlAtasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(lblNamaResep, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(lblKategori, javax.swing.GroupLayout.DEFAULT_SIZE, 130, Short.MAX_VALUE))
                                .addGap(18, 18, 18)
                                .addGroup(pnlAtasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(cmbKategori, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtNama, javax.swing.GroupLayout.PREFERRED_SIZE, 182, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(pnlAtasLayout.createSequentialGroup()
                        .addGroup(pnlAtasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblBahan)
                            .addComponent(lblLangkah))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnlAtasLayout.createSequentialGroup()
                        .addGroup(pnlAtasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(pnlAtasLayout.createSequentialGroup()
                                .addComponent(btnTambah, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(29, 29, 29)
                                .addComponent(btnUbah, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(26, 26, 26)
                                .addComponent(btnHapus, javax.swing.GroupLayout.DEFAULT_SIZE, 108, Short.MAX_VALUE))
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtBahan))
                        .addGap(138, 138, 138))))
        );
        pnlAtasLayout.setVerticalGroup(
            pnlAtasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlAtasLayout.createSequentialGroup()
                .addComponent(lblJudul, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addGroup(pnlAtasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblNamaResep, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtNama, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlAtasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblKategori, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbKategori, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(14, 14, 14)
                .addComponent(lblBahan, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txtBahan, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblLangkah)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(26, 26, 26)
                .addGroup(pnlAtasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnTambah)
                    .addComponent(btnUbah)
                    .addComponent(btnHapus))
                .addContainerGap(48, Short.MAX_VALUE))
        );

        btnMuat.setText("Muat");

        btnSimpan.setText("Simpan");

        jScrollPane2.setViewportView(listResep);

        lblDaftar.setText("Daftar Resep");

        javax.swing.GroupLayout pnlBawahLayout = new javax.swing.GroupLayout(pnlBawah);
        pnlBawah.setLayout(pnlBawahLayout);
        pnlBawahLayout.setHorizontalGroup(
            pnlBawahLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlBawahLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlBawahLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblDaftar, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(pnlBawahLayout.createSequentialGroup()
                        .addComponent(btnSimpan, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnMuat, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 194, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(257, Short.MAX_VALUE))
        );
        pnlBawahLayout.setVerticalGroup(
            pnlBawahLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlBawahLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblDaftar, javax.swing.GroupLayout.PREFERRED_SIZE, 19, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 107, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(pnlBawahLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnSimpan)
                    .addComponent(btnMuat))
                .addGap(67, 67, 67))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlAtas, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(pnlBawah, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pnlAtas, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addComponent(pnlBawah, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * @param args the command line arguments
     */
 public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(ResepForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ResepForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ResepForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ResepForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new ResepForm().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextArea TxtBahan;
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnMuat;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JButton btnTambah;
    private javax.swing.JButton btnUbah;
    private javax.swing.JComboBox<String> cmbKategori;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lblBahan;
    private javax.swing.JLabel lblDaftar;
    private javax.swing.JLabel lblJudul;
    private javax.swing.JLabel lblKategori;
    private javax.swing.JLabel lblLangkah;
    private javax.swing.JLabel lblNamaResep;
    private javax.swing.JList<String> listResep;
    private javax.swing.JPanel pnlAtas;
    private javax.swing.JPanel pnlBawah;
    private javax.swing.JScrollPane txtBahan;
    private javax.swing.JTextArea txtLangkah;
    private javax.swing.JTextField txtNama;
    // End of variables declaration//GEN-END:variables
}
