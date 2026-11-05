// Nama: Muhammad Fairuzizuan; NPM: 2510010490
package id.ac.uniska.pbo2.uts;

import java.awt.Color;
import javax.swing.JTextField;

public class DaftarBelanjaForm extends javax.swing.JFrame {
    private final BelanjaTableModel model = new BelanjaTableModel();

    public DaftarBelanjaForm() {
        initComponents();
        tabelBelanja.setModel(model);
        hargaField.putClientProperty("JTextField.placeholderText", "Tanpa titik, contoh 15000");
        javax.swing.table.DefaultTableCellRenderer angka = new javax.swing.table.DefaultTableCellRenderer();
        angka.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        for (int kolom = 2; kolom < 5; kolom++) {
            tabelBelanja.getColumnModel().getColumn(kolom).setCellRenderer(angka);
        }
        pesanLabel.setForeground(Color.RED);
        getRootPane().setDefaultButton(tambahButton);
        ((javax.swing.JSpinner.DefaultEditor) jumlahSpinner.getEditor()).getTextField()
                .addActionListener(evt -> tambah());
        setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;
        formPanel = new javax.swing.JPanel();
        namaLabel = new javax.swing.JLabel();
        namaField = new javax.swing.JTextField();
        kategoriLabel = new javax.swing.JLabel();
        kategoriCombo = new javax.swing.JComboBox<>();
        hargaLabel = new javax.swing.JLabel();
        hargaField = new javax.swing.JTextField();
        jumlahLabel = new javax.swing.JLabel();
        jumlahSpinner = new javax.swing.JSpinner();
        pesanLabel = new javax.swing.JLabel();
        tombolPanel = new javax.swing.JPanel();
        tambahButton = new javax.swing.JButton();
        bersihkanButton = new javax.swing.JButton();
        tabelScroll = new javax.swing.JScrollPane();
        tabelBelanja = new javax.swing.JTable();
        ringkasanLabel = new javax.swing.JLabel();
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Daftar Belanja");
        setPreferredSize(new java.awt.Dimension(960, 460));
        setMinimumSize(new java.awt.Dimension(720, 360));
        getContentPane().setLayout(new java.awt.GridBagLayout());
        formPanel.setPreferredSize(new java.awt.Dimension(265, 220));
        formPanel.setLayout(new java.awt.GridBagLayout());
        namaLabel.setText("Nama Barang");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.gridwidth = 1;
        gridBagConstraints.fill = 0;
        gridBagConstraints.anchor = 17;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.weighty = 0.0;
        gridBagConstraints.insets = new java.awt.Insets(4, 0, 4, 12);
        formPanel.add(namaLabel, gridBagConstraints);
        namaField.setColumns(16);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.gridwidth = 1;
        gridBagConstraints.fill = 2;
        gridBagConstraints.anchor = 17;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.weighty = 0.0;
        gridBagConstraints.insets = new java.awt.Insets(4, 0, 4, 0);
        formPanel.add(namaField, gridBagConstraints);
        kategoriLabel.setText("Kategori");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.gridwidth = 1;
        gridBagConstraints.fill = 0;
        gridBagConstraints.anchor = 17;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.weighty = 0.0;
        gridBagConstraints.insets = new java.awt.Insets(4, 0, 4, 12);
        formPanel.add(kategoriLabel, gridBagConstraints);
        kategoriCombo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {"Alat Tulis", "Makanan", "Minuman", "Lainnya"}));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.gridwidth = 1;
        gridBagConstraints.fill = 2;
        gridBagConstraints.anchor = 17;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.weighty = 0.0;
        gridBagConstraints.insets = new java.awt.Insets(4, 0, 4, 0);
        formPanel.add(kategoriCombo, gridBagConstraints);
        hargaLabel.setText("Harga (Rp)");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.gridwidth = 1;
        gridBagConstraints.fill = 0;
        gridBagConstraints.anchor = 17;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.weighty = 0.0;
        gridBagConstraints.insets = new java.awt.Insets(4, 0, 4, 12);
        formPanel.add(hargaLabel, gridBagConstraints);
        hargaField.setColumns(16);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.gridwidth = 1;
        gridBagConstraints.fill = 2;
        gridBagConstraints.anchor = 17;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.weighty = 0.0;
        gridBagConstraints.insets = new java.awt.Insets(4, 0, 4, 0);
        formPanel.add(hargaField, gridBagConstraints);
        jumlahLabel.setText("Jumlah");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.gridwidth = 1;
        gridBagConstraints.fill = 0;
        gridBagConstraints.anchor = 17;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.weighty = 0.0;
        gridBagConstraints.insets = new java.awt.Insets(4, 0, 4, 12);
        formPanel.add(jumlahLabel, gridBagConstraints);
        jumlahSpinner.setModel(new javax.swing.SpinnerNumberModel(1, 1, 99, 1));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.gridwidth = 1;
        gridBagConstraints.fill = 2;
        gridBagConstraints.anchor = 17;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.weighty = 0.0;
        gridBagConstraints.insets = new java.awt.Insets(4, 0, 4, 0);
        formPanel.add(jumlahSpinner, gridBagConstraints);
        pesanLabel.setText(" ");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.fill = 0;
        gridBagConstraints.anchor = 17;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.weighty = 0.0;
        gridBagConstraints.insets = new java.awt.Insets(4, 0, 4, 12);
        formPanel.add(pesanLabel, gridBagConstraints);
        tombolPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 4, 0));
        tambahButton.setText("Tambah");
        tambahButton.addActionListener(this::tambahButtonActionPerformed);
        tombolPanel.add(tambahButton);
        bersihkanButton.setText("Bersihkan");
        bersihkanButton.addActionListener(this::bersihkanButtonActionPerformed);
        tombolPanel.add(bersihkanButton);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 5;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.fill = 2;
        gridBagConstraints.anchor = 18;
        gridBagConstraints.weightx = 1;
        gridBagConstraints.weighty = 1;
        gridBagConstraints.insets = new java.awt.Insets(0, 0, 0, 0);
        formPanel.add(tombolPanel, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.gridwidth = 1;
        gridBagConstraints.fill = 2;
        gridBagConstraints.anchor = 18;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.weighty = 0.0;
        gridBagConstraints.insets = new java.awt.Insets(10, 10, 0, 8);
        getContentPane().add(formPanel, gridBagConstraints);
        tabelBelanja.setFillsViewportHeight(true);
        tabelBelanja.setRowHeight(24);
        tabelScroll.setPreferredSize(new java.awt.Dimension(650, 340));
        tabelScroll.setViewportView(tabelBelanja);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.gridwidth = 1;
        gridBagConstraints.fill = 1;
        gridBagConstraints.anchor = 18;
        gridBagConstraints.weightx = 1;
        gridBagConstraints.weighty = 1;
        gridBagConstraints.insets = new java.awt.Insets(10, 0, 6, 10);
        getContentPane().add(tabelScroll, gridBagConstraints);
        ringkasanLabel.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 12));
        ringkasanLabel.setText("Total Rp0, diskon Rp0, bayar Rp0");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.gridwidth = 1;
        gridBagConstraints.fill = 2;
        gridBagConstraints.anchor = 18;
        gridBagConstraints.weightx = 1;
        gridBagConstraints.weighty = 0;
        gridBagConstraints.insets = new java.awt.Insets(0, 0, 10, 10);
        getContentPane().add(ringkasanLabel, gridBagConstraints);
        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void tambahButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tambahButtonActionPerformed
        tambah();
    }//GEN-LAST:event_tambahButtonActionPerformed

    private void bersihkanButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bersihkanButtonActionPerformed
        bersihkan();
    }//GEN-LAST:event_bersihkanButtonActionPerformed

    private void tambah() {
        String nama = namaField.getText().trim();
        if (nama.isEmpty()) {
            gagal("Nama barang wajib diisi", namaField); return;
        }
        if (model.adaNama(nama)) {
            gagal("Barang " + nama + " sudah ada di daftar", namaField); return;
        }
        String hargaText = hargaField.getText().trim();
        if (!hargaText.matches("[0-9]{1,8}")) {
            gagal("Harga harus angka 1 sampai 10000000", hargaField); return;
        }
        long harga = Long.parseLong(hargaText);
        if (harga < 1 || harga > 10_000_000) {
            gagal("Harga harus angka 1 sampai 10000000", hargaField); return;
        }
        Barang.Kategori kategori = Barang.Kategori.values()[kategoriCombo.getSelectedIndex()];
        try {
            jumlahSpinner.commitEdit();
        } catch (java.text.ParseException ex) {
            gagal("Jumlah harus angka bulat 1 sampai 99",
                    ((javax.swing.JSpinner.DefaultEditor) jumlahSpinner.getEditor()).getTextField());
            return;
        }
        int jumlah = (Integer) jumlahSpinner.getValue();
        model.tambah(new Barang(nama, kategori, harga, jumlah));
        ringkasanLabel.setText("Total " + BelanjaTableModel.rupiah(model.getTotal())
                + ", diskon " + BelanjaTableModel.rupiah(model.getDiskon())
                + ", bayar " + BelanjaTableModel.rupiah(model.getBayar()));
        bersihkan();
    }

    private void gagal(String pesan, JTextField field) {
        pesanLabel.setText(pesan);
        field.requestFocusInWindow();
    }

    private void bersihkan() {
        namaField.setText("");
        hargaField.setText("");
        kategoriCombo.setSelectedIndex(0);
        jumlahSpinner.setValue(1);
        ((javax.swing.JSpinner.DefaultEditor) jumlahSpinner.getEditor()).getTextField().setValue(1);
        pesanLabel.setText(" ");
        namaField.requestFocusInWindow();
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton bersihkanButton;
    private javax.swing.JPanel formPanel;
    private javax.swing.JTextField hargaField;
    private javax.swing.JLabel hargaLabel;
    private javax.swing.JLabel jumlahLabel;
    private javax.swing.JSpinner jumlahSpinner;
    private javax.swing.JComboBox<String> kategoriCombo;
    private javax.swing.JLabel kategoriLabel;
    private javax.swing.JTextField namaField;
    private javax.swing.JLabel namaLabel;
    private javax.swing.JLabel pesanLabel;
    private javax.swing.JLabel ringkasanLabel;
    private javax.swing.JTable tabelBelanja;
    private javax.swing.JScrollPane tabelScroll;
    private javax.swing.JButton tambahButton;
    private javax.swing.JPanel tombolPanel;
    // End of variables declaration//GEN-END:variables
}
