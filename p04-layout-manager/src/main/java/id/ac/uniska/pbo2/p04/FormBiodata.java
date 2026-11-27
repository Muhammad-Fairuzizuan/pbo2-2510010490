package id.ac.uniska.pbo2.p04;

import com.formdev.flatlaf.FlatLightLaf;

public class FormBiodata extends javax.swing.JFrame {

    public FormBiodata() {
        initComponents();
        judulLabel.putClientProperty("FlatLaf.styleClass", "h2");
        dataDiriLabel.putClientProperty("FlatLaf.styleClass", "h4");
        kontakLabel.putClientProperty("FlatLaf.styleClass", "h4");
        keteranganLabel.putClientProperty("FlatLaf.style", "foreground: $Label.disabledForeground");
        emailField.putClientProperty("JTextField.placeholderText", "nama@contoh.com");
        hpField.putClientProperty("JTextField.placeholderText", "08xxxxxxxxxx");
        getRootPane().setDefaultButton(simpanButton);
        pack();
        setMinimumSize(getSize());
        setLocationRelativeTo(null);
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints c;
        headerPanel = new javax.swing.JPanel();
        isiPanel = new javax.swing.JPanel();
        formPanel = new javax.swing.JPanel();
        tombolPanel = new javax.swing.JPanel();
        judulLabel = new javax.swing.JLabel();
        keteranganLabel = new javax.swing.JLabel();
        dataDiriLabel = new javax.swing.JLabel();
        namaLabel = new javax.swing.JLabel();
        namaField = new javax.swing.JTextField();
        npmLabel = new javax.swing.JLabel();
        npmField = new javax.swing.JTextField();
        prodiLabel = new javax.swing.JLabel();
        prodiComboBox = new javax.swing.JComboBox<>();
        semesterLabel = new javax.swing.JLabel();
        semesterSpinner = new javax.swing.JSpinner();
        kontakLabel = new javax.swing.JLabel();
        emailLabel = new javax.swing.JLabel();
        emailField = new javax.swing.JTextField();
        hpLabel = new javax.swing.JLabel();
        hpField = new javax.swing.JTextField();
        alamatLabel = new javax.swing.JLabel();
        alamatScrollPane = new javax.swing.JScrollPane();
        alamatArea = new javax.swing.JTextArea();
        batalButton = new javax.swing.JButton();
        simpanButton = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Biodata Mahasiswa");
        getContentPane().setLayout(new java.awt.BorderLayout());
        headerPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(16, 16, 8, 16));
        headerPanel.setLayout(new javax.swing.BoxLayout(headerPanel, javax.swing.BoxLayout.Y_AXIS));
        isiPanel.setLayout(new java.awt.BorderLayout());
        formPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 16, 8, 16));
        formPanel.setLayout(new java.awt.GridBagLayout());
        tombolPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 16, 16, 16));
        tombolPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 8, 0));
        judulLabel.setText("Biodata Mahasiswa");
        keteranganLabel.setText("Lengkapi data diri dan informasi kontak mahasiswa.");
        dataDiriLabel.setText("Data Diri");
        namaLabel.setText("Nama lengkap");
        namaField.setColumns(24);
        namaLabel.setLabelFor(namaField);
        npmLabel.setText("NPM");
        npmLabel.setLabelFor(npmField);
        prodiLabel.setText("Program studi");
        prodiComboBox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {"Teknik Informatika", "Sistem Informasi"}));
        prodiLabel.setLabelFor(prodiComboBox);
        semesterLabel.setText("Semester");
        semesterSpinner.setModel(new javax.swing.SpinnerNumberModel(5, 1, 14, 1));
        semesterLabel.setLabelFor(semesterSpinner);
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
        batalButton.setText("Batal");
        simpanButton.setText("Simpan");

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
        formPanel.add(dataDiriLabel, c);

        c = new java.awt.GridBagConstraints();
        c.gridx = 0;
        c.gridy = 1;
        c.anchor = java.awt.GridBagConstraints.WEST;
        c.insets = new java.awt.Insets(6, 0, 6, 12);
        formPanel.add(namaLabel, c);

        c = new java.awt.GridBagConstraints();
        c.gridx = 1;
        c.gridy = 1;
        c.fill = java.awt.GridBagConstraints.HORIZONTAL;
        c.weightx = 1.0;
        c.insets = new java.awt.Insets(4, 0, 4, 0);
        formPanel.add(namaField, c);

        c = new java.awt.GridBagConstraints();
        c.gridx = 0;
        c.gridy = 2;
        c.anchor = java.awt.GridBagConstraints.WEST;
        c.insets = new java.awt.Insets(6, 0, 6, 12);
        formPanel.add(npmLabel, c);

        c = new java.awt.GridBagConstraints();
        c.gridx = 1;
        c.gridy = 2;
        c.fill = java.awt.GridBagConstraints.HORIZONTAL;
        c.weightx = 1.0;
        c.insets = new java.awt.Insets(4, 0, 4, 0);
        formPanel.add(npmField, c);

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
        formPanel.add(semesterLabel, c);

        c = new java.awt.GridBagConstraints();
        c.gridx = 1;
        c.gridy = 4;
        c.fill = java.awt.GridBagConstraints.HORIZONTAL;
        c.weightx = 1.0;
        c.insets = new java.awt.Insets(4, 0, 4, 0);
        formPanel.add(semesterSpinner, c);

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
        tombolPanel.add(batalButton);
        tombolPanel.add(simpanButton);
        pack();
    }// </editor-fold>//GEN-END:initComponents

    public static void main(String[] args) {
        FlatLightLaf.setup();
        java.awt.EventQueue.invokeLater(() -> new FormBiodata().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel headerPanel;
    private javax.swing.JPanel isiPanel;
    private javax.swing.JPanel formPanel;
    private javax.swing.JPanel tombolPanel;
    private javax.swing.JLabel judulLabel;
    private javax.swing.JLabel keteranganLabel;
    private javax.swing.JLabel dataDiriLabel;
    private javax.swing.JLabel namaLabel;
    private javax.swing.JTextField namaField;
    private javax.swing.JLabel npmLabel;
    private javax.swing.JTextField npmField;
    private javax.swing.JLabel prodiLabel;
    private javax.swing.JComboBox<String> prodiComboBox;
    private javax.swing.JLabel semesterLabel;
    private javax.swing.JSpinner semesterSpinner;
    private javax.swing.JLabel kontakLabel;
    private javax.swing.JLabel emailLabel;
    private javax.swing.JTextField emailField;
    private javax.swing.JLabel hpLabel;
    private javax.swing.JTextField hpField;
    private javax.swing.JLabel alamatLabel;
    private javax.swing.JScrollPane alamatScrollPane;
    private javax.swing.JTextArea alamatArea;
    private javax.swing.JButton batalButton;
    private javax.swing.JButton simpanButton;
    // End of variables declaration//GEN-END:variables
}
