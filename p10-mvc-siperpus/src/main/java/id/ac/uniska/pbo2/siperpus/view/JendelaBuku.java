package id.ac.uniska.pbo2.siperpus.view;

import javax.swing.*;

public class JendelaBuku extends JFrame {
    public JendelaBuku(String judul) {
        initComponents();
        setTitle(judul);
        setSize(900, 520);
        setLocationRelativeTo(null);
    }

    public PanelBuku getBukuPanel() {
        return bukuPanel;
    }

    private void initComponents() { //GEN-BEGIN:initComponents
        bukuPanel = new id.ac.uniska.pbo2.siperpus.view.PanelBuku();

        setDefaultCloseOperation(3);
        setLayout(new java.awt.BorderLayout());
        add(bukuPanel, java.awt.BorderLayout.CENTER);
    } //GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private id.ac.uniska.pbo2.siperpus.view.PanelBuku bukuPanel;
    // End of variables declaration//GEN-END:variables
}
