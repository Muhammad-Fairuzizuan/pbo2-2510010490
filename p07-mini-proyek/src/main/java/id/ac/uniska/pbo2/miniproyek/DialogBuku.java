package id.ac.uniska.pbo2.miniproyek;

import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.*;
import javax.swing.table.TableRowSorter;
import java.util.regex.Pattern;

public class DialogBuku extends javax.swing.JDialog {
    private Buku hasil;

    public DialogBuku(java.awt.Frame pemilik, String judul, Buku awal) {
        super(pemilik, judul, true);
        initComponents();
        if (awal != null) {
            kodeField.setText(awal.kode());
            judulField.setText(awal.judul());
            penulisField.setText(awal.penulis());
            tahunTerbitField.setText(String.valueOf(awal.tahunTerbit()));
            statusCombo.setSelectedItem(awal.status());
        }
        tahunTerbitField.putClientProperty("JTextField.placeholderText", "1900 sampai " + java.time.Year.now().getValue());
        pesanLabel.putClientProperty("FlatLaf.styleClass", "small");
        pesanLabel.setForeground(com.formdev.flatlaf.FlatLaf.isLafDark()
                ? new java.awt.Color(0xFF8A80) : new java.awt.Color(0xC62828));
        getRootPane().setDefaultButton(simpanButton);
        pack();
        setLocationRelativeTo(pemilik);
    }

    private void tolak(String pesan, JTextField field) {
        pesanLabel.setText(pesan);
        pack();
        field.requestFocusInWindow();
    }

    private void simpan() {
        String kode = kodeField.getText().trim();
        String judul = judulField.getText().trim();
        if (kode.isEmpty()) { tolak("Kode wajib diisi", kodeField); return; }
        if (judul.isEmpty()) { tolak("Judul wajib diisi", judulField); return; }
        int tahun;
        int sekarang = java.time.Year.now().getValue();
        try {
            tahun = Integer.parseInt(tahunTerbitField.getText().trim());
        } catch (NumberFormatException ex) {
            tolak("Tahun harus berupa angka 1900 sampai " + sekarang, tahunTerbitField);
            return;
        }
        if (tahun < 1900 || tahun > sekarang) {
            tolak("Tahun harus antara 1900 dan " + sekarang, tahunTerbitField);
            return;
        }
        hasil = new Buku(kode, judul, penulisField.getText().trim(), tahun,
                (StatusBuku) statusCombo.getSelectedItem());
        dispose();
    }

    public Buku tampilkan() {
        setVisible(true);
        return hasil;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        formPanel = new javax.swing.JPanel();
        labelPanel = new javax.swing.JPanel();
        kodeLabel = new javax.swing.JLabel();
        judulLabel = new javax.swing.JLabel();
        penulisLabel = new javax.swing.JLabel();
        tahunTerbitLabel = new javax.swing.JLabel();
        statusLabel = new javax.swing.JLabel();
        isianPanel = new javax.swing.JPanel();
        kodeField = new javax.swing.JTextField();
        judulField = new javax.swing.JTextField();
        penulisField = new javax.swing.JTextField();
        tahunTerbitField = new javax.swing.JTextField();
        statusCombo = new javax.swing.JComboBox<>();
        bawahPanel = new javax.swing.JPanel();
        pesanLabel = new javax.swing.JLabel();
        tombolPanel = new javax.swing.JPanel();
        batalButton = new javax.swing.JButton();
        simpanButton = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setResizable(false);

        formPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(16, 16, 8, 16));
        formPanel.setLayout(new java.awt.BorderLayout(12, 0));

        labelPanel.setLayout(new java.awt.GridLayout(0, 1, 0, 8));

        kodeLabel.setText("Kode");
        kodeLabel.setLabelFor(kodeField);
        labelPanel.add(kodeLabel);

        judulLabel.setText("Judul");
        judulLabel.setLabelFor(judulField);
        labelPanel.add(judulLabel);

        penulisLabel.setText("Penulis");
        penulisLabel.setLabelFor(penulisField);
        labelPanel.add(penulisLabel);

        tahunTerbitLabel.setText("Tahun terbit");
        tahunTerbitLabel.setLabelFor(tahunTerbitField);
        labelPanel.add(tahunTerbitLabel);

        statusLabel.setText("Status");
        statusLabel.setLabelFor(statusCombo);
        labelPanel.add(statusLabel);

        formPanel.add(labelPanel, java.awt.BorderLayout.WEST);

        isianPanel.setLayout(new java.awt.GridLayout(0, 1, 0, 8));

        kodeField.setColumns(22);
        isianPanel.add(kodeField);

        judulField.setColumns(22);
        isianPanel.add(judulField);

        penulisField.setColumns(22);
        isianPanel.add(penulisField);

        tahunTerbitField.setColumns(22);
        isianPanel.add(tahunTerbitField);

        statusCombo.setModel(new javax.swing.DefaultComboBoxModel<>(StatusBuku.values()));
        isianPanel.add(statusCombo);

        formPanel.add(isianPanel, java.awt.BorderLayout.CENTER);

        getContentPane().add(formPanel, java.awt.BorderLayout.CENTER);

        bawahPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 16, 16, 16));
        bawahPanel.setLayout(new java.awt.BorderLayout(0, 8));

        pesanLabel.setText(" ");
        bawahPanel.add(pesanLabel, java.awt.BorderLayout.NORTH);

        tombolPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 8, 0));

        batalButton.setText("Batal");
        batalButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                batalButtonActionPerformed(evt);
            }
        });
        tombolPanel.add(batalButton);

        simpanButton.setText("Simpan");
        simpanButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                simpanButtonActionPerformed(evt);
            }
        });
        tombolPanel.add(simpanButton);

        bawahPanel.add(tombolPanel, java.awt.BorderLayout.SOUTH);

        getContentPane().add(bawahPanel, java.awt.BorderLayout.SOUTH);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void batalButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_batalButtonActionPerformed
        dispose();
    }//GEN-LAST:event_batalButtonActionPerformed

    private void simpanButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_simpanButtonActionPerformed
        simpan();
    }//GEN-LAST:event_simpanButtonActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton batalButton;
    private javax.swing.JPanel bawahPanel;
    private javax.swing.JPanel formPanel;
    private javax.swing.JPanel isianPanel;
    private javax.swing.JTextField judulField;
    private javax.swing.JLabel judulLabel;
    private javax.swing.JTextField kodeField;
    private javax.swing.JLabel kodeLabel;
    private javax.swing.JPanel labelPanel;
    private javax.swing.JTextField penulisField;
    private javax.swing.JLabel penulisLabel;
    private javax.swing.JLabel pesanLabel;
    private javax.swing.JButton simpanButton;
    private javax.swing.JComboBox<StatusBuku> statusCombo;
    private javax.swing.JLabel statusLabel;
    private javax.swing.JTextField tahunTerbitField;
    private javax.swing.JLabel tahunTerbitLabel;
    private javax.swing.JPanel tombolPanel;
    // End of variables declaration//GEN-END:variables
}
