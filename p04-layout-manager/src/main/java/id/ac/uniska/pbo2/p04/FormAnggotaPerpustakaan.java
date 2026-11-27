package id.ac.uniska.pbo2.p04;

import com.formdev.flatlaf.FlatLightLaf;

public class FormAnggotaPerpustakaan extends javax.swing.JFrame {

    public FormAnggotaPerpustakaan() {
        initComponents();
        judulLabel.putClientProperty("FlatLaf.styleClass", "h2");
        dataAnggotaLabel.putClientProperty("FlatLaf.styleClass", "h4");
        kontakLabel.putClientProperty("FlatLaf.styleClass", "h4");
        persetujuanLabel.putClientProperty("FlatLaf.styleClass", "h4");
        keteranganLabel.putClientProperty("FlatLaf.style", "foreground: $Label.disabledForeground");
        emailField.putClientProperty("JTextField.placeholderText", "nama@contoh.com");
        hpField.putClientProperty("JTextField.placeholderText", "08xxxxxxxxxx");
        getRootPane().setDefaultButton(daftarButton);
        pack();
        setMinimumSize(getSize());
        setLocationRelativeTo(null);
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints c;
        jenisGroup = new javax.swing.ButtonGroup();
        headerPanel = new javax.swing.JPanel();
        isiPanel = new javax.swing.JPanel();
        formPanel = new javax.swing.JPanel();
        tombolPanel = new javax.swing.JPanel();
        judulLabel = new javax.swing.JLabel();
        keteranganLabel = new javax.swing.JLabel();
        dataAnggotaLabel = new javax.swing.JLabel();
        npmLabel = new javax.swing.JLabel();
        npmField = new javax.swing.JTextField();
        namaLabel = new javax.swing.JLabel();
        namaField = new javax.swing.JTextField();
        prodiLabel = new javax.swing.JLabel();
        prodiComboBox = new javax.swing.JComboBox<>();
        jenisLabel = new javax.swing.JLabel();
        jenisPanel = new javax.swing.JPanel();
        mahasiswaRadio = new javax.swing.JRadioButton();
        dosenRadio = new javax.swing.JRadioButton();
        umumRadio = new javax.swing.JRadioButton();
        kontakLabel = new javax.swing.JLabel();
        emailLabel = new javax.swing.JLabel();
        emailField = new javax.swing.JTextField();
        hpLabel = new javax.swing.JLabel();
        hpField = new javax.swing.JTextField();
        alamatLabel = new javax.swing.JLabel();
        alamatScrollPane = new javax.swing.JScrollPane();
        alamatArea = new javax.swing.JTextArea();
        persetujuanLabel = new javax.swing.JLabel();
        setujuCheckBox = new javax.swing.JCheckBox();
        batalButton = new javax.swing.JButton();
        daftarButton = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Pendaftaran Anggota Perpustakaan");
        getContentPane().setLayout(new java.awt.BorderLayout());
        headerPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(16, 16, 8, 16));
        headerPanel.setLayout(new javax.swing.BoxLayout(headerPanel, javax.swing.BoxLayout.Y_AXIS));
        isiPanel.setLayout(new java.awt.BorderLayout());
        formPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 16, 8, 16));
        formPanel.setLayout(new java.awt.GridBagLayout());
        tombolPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 16, 16, 16));
        tombolPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 8, 0));
        judulLabel.setText("Pendaftaran Anggota Perpustakaan");
        keteranganLabel.setText("Lengkapi data anggota dan informasi kontak.");
        dataAnggotaLabel.setText("Data Anggota");
        npmLabel.setText("NPM");
        npmLabel.setLabelFor(npmField);
        namaLabel.setText("Nama lengkap");
        namaField.setColumns(24);
        namaLabel.setLabelFor(namaField);
        prodiLabel.setText("Program studi");
        prodiComboBox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {"Teknik Informatika", "Sistem Informasi"}));
        prodiLabel.setLabelFor(prodiComboBox);
        jenisLabel.setText("Jenis anggota");
        jenisPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 0, 0));
        mahasiswaRadio.setText("Mahasiswa");
        jenisGroup.add(mahasiswaRadio);
        dosenRadio.setText("Dosen");
        jenisGroup.add(dosenRadio);
        umumRadio.setText("Umum");
        jenisGroup.add(umumRadio);
        jenisLabel.setLabelFor(mahasiswaRadio);
        kontakLabel.setText("Kontak");
        emailLabel.setText("Email");
        emailLabel.setLabelFor(emailField);
        hpLabel.setText("Nomor HP");
        hpLabel.setLabelFor(hpField);
        alamatLabel.setText("Alamat");
        alamatArea.setRows(3);
        alamatArea.setColumns(24);
        alamatArea.setLineWrap(true);
        alamatArea.setWrapStyleWord(true);
        alamatLabel.setLabelFor(alamatArea);
        persetujuanLabel.setText("Persetujuan");
        setujuCheckBox.setText("Setuju dengan tata tertib perpustakaan");
        batalButton.setText("Batal");
        daftarButton.setText("Daftar");

        getContentPane().add(headerPanel, java.awt.BorderLayout.NORTH);
        getContentPane().add(isiPanel, java.awt.BorderLayout.CENTER);
        isiPanel.add(formPanel, java.awt.BorderLayout.NORTH);
        getContentPane().add(tombolPanel, java.awt.BorderLayout.SOUTH);
        headerPanel.add(judulLabel);
        headerPanel.add(keteranganLabel);

        c = new java.awt.GridBagConstraints();
        c.gridx = 0;
        c.gridy = 0;
        c.gridwidth = 2;
        c.anchor = java.awt.GridBagConstraints.WEST;
        c.insets = new java.awt.Insets(0, 0, 6, 0);
        formPanel.add(dataAnggotaLabel, c);

        c = new java.awt.GridBagConstraints();
        c.gridx = 0;
        c.gridy = 1;
        c.anchor = java.awt.GridBagConstraints.WEST;
        c.insets = new java.awt.Insets(6, 0, 6, 12);
        formPanel.add(npmLabel, c);

        c = new java.awt.GridBagConstraints();
        c.gridx = 1;
        c.gridy = 1;
        c.fill = java.awt.GridBagConstraints.HORIZONTAL;
        c.weightx = 1.0;
        c.insets = new java.awt.Insets(4, 0, 4, 0);
        formPanel.add(npmField, c);

        c = new java.awt.GridBagConstraints();
        c.gridx = 0;
        c.gridy = 2;
        c.anchor = java.awt.GridBagConstraints.WEST;
        c.insets = new java.awt.Insets(6, 0, 6, 12);
        formPanel.add(namaLabel, c);

        c = new java.awt.GridBagConstraints();
        c.gridx = 1;
        c.gridy = 2;
        c.fill = java.awt.GridBagConstraints.HORIZONTAL;
        c.weightx = 1.0;
        c.insets = new java.awt.Insets(4, 0, 4, 0);
        formPanel.add(namaField, c);

        c = new java.awt.GridBagConstraints();
        c.gridx = 0;
        c.gridy = 3;
        c.anchor = java.awt.GridBagConstraints.WEST;
        c.insets = new java.awt.Insets(6, 0, 6, 12);
        formPanel.add(prodiLabel, c);

        c = new java.awt.GridBagConstraints();
        c.gridx = 1;
        c.gridy = 3;
        c.fill = java.awt.GridBagConstraints.HORIZONTAL;
        c.weightx = 1.0;
        c.insets = new java.awt.Insets(4, 0, 4, 0);
        formPanel.add(prodiComboBox, c);

        c = new java.awt.GridBagConstraints();
        c.gridx = 0;
        c.gridy = 4;
        c.anchor = java.awt.GridBagConstraints.WEST;
        c.insets = new java.awt.Insets(6, 0, 6, 12);
        formPanel.add(jenisLabel, c);

        c = new java.awt.GridBagConstraints();
        c.gridx = 1;
        c.gridy = 4;
        c.fill = java.awt.GridBagConstraints.HORIZONTAL;
        c.weightx = 1.0;
        c.insets = new java.awt.Insets(4, 0, 4, 0);
        formPanel.add(jenisPanel, c);
        jenisPanel.add(mahasiswaRadio);
        jenisPanel.add(dosenRadio);
        jenisPanel.add(umumRadio);

        c = new java.awt.GridBagConstraints();
        c.gridx = 0;
        c.gridy = 5;
        c.gridwidth = 2;
        c.anchor = java.awt.GridBagConstraints.WEST;
        c.insets = new java.awt.Insets(16, 0, 6, 0);
        formPanel.add(kontakLabel, c);

        c = new java.awt.GridBagConstraints();
        c.gridx = 0;
        c.gridy = 6;
        c.anchor = java.awt.GridBagConstraints.WEST;
        c.insets = new java.awt.Insets(6, 0, 6, 12);
        formPanel.add(emailLabel, c);

        c = new java.awt.GridBagConstraints();
        c.gridx = 1;
        c.gridy = 6;
        c.fill = java.awt.GridBagConstraints.HORIZONTAL;
        c.weightx = 1.0;
        c.insets = new java.awt.Insets(4, 0, 4, 0);
        formPanel.add(emailField, c);

        c = new java.awt.GridBagConstraints();
        c.gridx = 0;
        c.gridy = 7;
        c.anchor = java.awt.GridBagConstraints.WEST;
        c.insets = new java.awt.Insets(6, 0, 6, 12);
        formPanel.add(hpLabel, c);

        c = new java.awt.GridBagConstraints();
        c.gridx = 1;
        c.gridy = 7;
        c.fill = java.awt.GridBagConstraints.HORIZONTAL;
        c.weightx = 1.0;
        c.insets = new java.awt.Insets(4, 0, 4, 0);
        formPanel.add(hpField, c);

        c = new java.awt.GridBagConstraints();
        c.gridx = 0;
        c.gridy = 8;
        c.anchor = java.awt.GridBagConstraints.NORTHWEST;
        c.insets = new java.awt.Insets(6, 0, 6, 12);
        formPanel.add(alamatLabel, c);

        c = new java.awt.GridBagConstraints();
        c.gridx = 1;
        c.gridy = 8;
        c.fill = java.awt.GridBagConstraints.HORIZONTAL;
        c.weightx = 1.0;
        c.insets = new java.awt.Insets(4, 0, 4, 0);
        formPanel.add(alamatScrollPane, c);
        alamatScrollPane.setViewportView(alamatArea);

        c = new java.awt.GridBagConstraints();
        c.gridx = 0;
        c.gridy = 9;
        c.gridwidth = 2;
        c.anchor = java.awt.GridBagConstraints.WEST;
        c.insets = new java.awt.Insets(16, 0, 6, 0);
        formPanel.add(persetujuanLabel, c);

        c = new java.awt.GridBagConstraints();
        c.gridx = 1;
        c.gridy = 10;
        c.fill = java.awt.GridBagConstraints.HORIZONTAL;
        c.weightx = 1.0;
        c.insets = new java.awt.Insets(4, 0, 4, 0);
        formPanel.add(setujuCheckBox, c);
        tombolPanel.add(batalButton);
        tombolPanel.add(daftarButton);
        pack();
    }// </editor-fold>//GEN-END:initComponents

    public static void main(String[] args) {
        FlatLightLaf.setup();
        java.awt.EventQueue.invokeLater(() -> new FormAnggotaPerpustakaan().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.ButtonGroup jenisGroup;
    private javax.swing.JPanel headerPanel;
    private javax.swing.JPanel isiPanel;
    private javax.swing.JPanel formPanel;
    private javax.swing.JPanel tombolPanel;
    private javax.swing.JLabel judulLabel;
    private javax.swing.JLabel keteranganLabel;
    private javax.swing.JLabel dataAnggotaLabel;
    private javax.swing.JLabel npmLabel;
    private javax.swing.JTextField npmField;
    private javax.swing.JLabel namaLabel;
    private javax.swing.JTextField namaField;
    private javax.swing.JLabel prodiLabel;
    private javax.swing.JComboBox<String> prodiComboBox;
    private javax.swing.JLabel jenisLabel;
    private javax.swing.JPanel jenisPanel;
    private javax.swing.JRadioButton mahasiswaRadio;
    private javax.swing.JRadioButton dosenRadio;
    private javax.swing.JRadioButton umumRadio;
    private javax.swing.JLabel kontakLabel;
    private javax.swing.JLabel emailLabel;
    private javax.swing.JTextField emailField;
    private javax.swing.JLabel hpLabel;
    private javax.swing.JTextField hpField;
    private javax.swing.JLabel alamatLabel;
    private javax.swing.JScrollPane alamatScrollPane;
    private javax.swing.JTextArea alamatArea;
    private javax.swing.JLabel persetujuanLabel;
    private javax.swing.JCheckBox setujuCheckBox;
    private javax.swing.JButton batalButton;
    private javax.swing.JButton daftarButton;
    // End of variables declaration//GEN-END:variables
}
