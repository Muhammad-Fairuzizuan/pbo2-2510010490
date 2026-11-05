// Nama: Muhammad Fairuzizuan; NPM: 2510010490
package id.ac.uniska.pbo2.uts;
import id.ac.uniska.pbo2.uts.DaftarBelanjaForm;
import javax.swing.*;

public class BersihkanCheck {
    static Object field(Object form, String name) throws Exception {
        var f = form.getClass().getDeclaredField(name);
        f.setAccessible(true);
        return f.get(form);
    }
    public static void main(String[] args) throws Exception {
        com.formdev.flatlaf.FlatLightLaf.setup();
        SwingUtilities.invokeAndWait(() -> {
            var form = new DaftarBelanjaForm();
            try {
                var nama = (JTextField) field(form, "namaField");
                var harga = (JTextField) field(form, "hargaField");
                var kategori = (JComboBox<?>) field(form, "kategoriCombo");
                var jumlah = (JSpinner) field(form, "jumlahSpinner");
                var pesan = (JLabel) field(form, "pesanLabel");
                var tombol = (JButton) field(form, "bersihkanButton");
                nama.setText("Pulpen"); harga.setText("salah");
                kategori.setSelectedIndex(2); jumlah.setValue(5);
                ((JButton) field(form, "tambahButton")).doClick();
                tombol.doClick();
                if (!nama.getText().isEmpty() || !harga.getText().isEmpty()
                        || kategori.getSelectedIndex() != 0 || !jumlah.getValue().equals(1)
                        || !pesan.getText().isBlank()) throw new AssertionError("Normal reset failed");
                System.out.println("PASS: nama, harga, kategori, jumlah, pesan direset");
                var editor = ((JSpinner.DefaultEditor) jumlah.getEditor()).getTextField();
                editor.setText("abc");
                tombol.doClick();
                if (!editor.getText().equals("1")) throw new AssertionError("Teks Jumlah belum kembali ke 1");
            } catch (Exception e) { throw new RuntimeException(e); }
            finally { form.dispose(); }
        });
    }
}
