// Nama: Muhammad Fairuzizuan; NPM: 2510010490
package id.ac.uniska.pbo2.uts;

import com.formdev.flatlaf.FlatLightLaf;

public class P08UtsB {
    public static void main(String[] args) {
        FlatLightLaf.setup();
        java.awt.EventQueue.invokeLater(() -> new DaftarBelanjaForm().setVisible(true));
    }
}
