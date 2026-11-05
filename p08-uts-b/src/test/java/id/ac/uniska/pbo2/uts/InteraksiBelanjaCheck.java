// Nama: Muhammad Fairuzizuan; NPM: 2510010490
package id.ac.uniska.pbo2.uts;
import id.ac.uniska.pbo2.uts.*;
import javax.swing.*;
import java.awt.event.ActionEvent;

public class InteraksiBelanjaCheck {
    static Object field(Object form, String name) throws Exception {
        var f = form.getClass().getDeclaredField(name); f.setAccessible(true); return f.get(form);
    }
    static void check(boolean ok, String name) { if (!ok) throw new AssertionError(name); System.out.println("PASS " + name); }
    public static void main(String[] args) throws Exception {
        com.formdev.flatlaf.FlatLightLaf.setup();
        SwingUtilities.invokeAndWait(() -> {
            var form = new DaftarBelanjaForm();
            try {
                var nama = (JTextField) field(form, "namaField");
                var harga = (JTextField) field(form, "hargaField");
                var jumlah = (JSpinner) field(form, "jumlahSpinner");
                var pesan = (JLabel) field(form, "pesanLabel");
                var tambah = (JButton) field(form, "tambahButton");
                var clear = (JButton) field(form, "bersihkanButton");
                var tabel = (JTable) field(form, "tabelBelanja");
                harga.setText("3500"); nama.setText("   "); tambah.doClick();
                check(tabel.getRowCount() == 0 && pesan.getText().equals("Nama barang wajib diisi") && harga.getText().equals("3500"), "nama kosong ditolak; isian lain terjaga");
                nama.setText("Pulpen");
                for (String s : new String[]{"", "0", "-1", "10000001", "1.000", "1,5", "abc", "99999999999999999999999"}) {
                    harga.setText(s); tambah.doClick();
                    check(tabel.getRowCount() == 0 && !pesan.getText().isBlank() && nama.getText().equals("Pulpen"), "harga ditolak: [" + s + "]");
                }
                harga.setText("3500"); jumlah.setValue(4); tambah.doClick();
                check(tabel.getRowCount() == 1 && tabel.getValueAt(0,4).equals("Rp14.000"), "subtotal");
                nama.setText("pULPEN"); harga.setText("5000"); tambah.doClick();
                check(tabel.getRowCount() == 1 && pesan.getText().contains("sudah ada"), "nama ganda beda kapital ditolak");
                clear.doClick();
                var input = ((JSpinner.DefaultEditor) jumlah.getEditor()).getTextField();
                nama.setText("Buku"); harga.setText("6000"); input.setText("10");
                var key = input.getInputMap(JComponent.WHEN_FOCUSED).get(KeyStroke.getKeyStroke("ENTER"));
                var action = input.getActionMap().get(key);
                int before = tabel.getRowCount();
                input.postActionEvent();
                check(tabel.getRowCount() == before + 1, "Event aksi editor Jumlah menambah barang (binding=" + key + ")");
                clear.doClick(); nama.setText("Penggaris"); harga.setText("1000"); input.setText("7"); tambah.doClick();
                check(tabel.getValueAt(tabel.getRowCount()-1,3).equals(7), "Tambah membaca teks Jumlah terbaru tanpa bergantung perpindahan fokus");
                check(form.getRootPane().getDefaultButton() == tambah, "tombol default Tambah terpasang");
                for (long total : new long[]{99999,100000,100009}) {
                    var m = new BelanjaTableModel(); m.tambah(new Barang("Uji", Barang.Kategori.LAINNYA,total,1));
                    check(m.getDiskon() == (total == 99999 ? 0 : 10000), "batas dan pembulatan diskon: " + total);
                }
            } catch (Exception e) { throw new RuntimeException(e); }
            finally { form.dispose(); }
        });
    }
}
