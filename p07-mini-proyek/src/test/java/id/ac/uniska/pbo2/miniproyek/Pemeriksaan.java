package id.ac.uniska.pbo2.miniproyek;

import java.awt.Window;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.event.TableModelEvent;

/** Jalankan main ini: self-check tanpa framework, semua operasi Swing di EDT. */
public class Pemeriksaan {
    private static void cek(boolean benar, String pesan) {
        if (!benar) throw new AssertionError(pesan);
    }
    private static Object field(Object object, String nama) {
        try {
            Field f = object.getClass().getDeclaredField(nama);
            f.setAccessible(true);
            return f.get(object);
        } catch (ReflectiveOperationException e) { throw new AssertionError(e); }
    }
    private static void teks(Object o, String nama, String nilai) {
        ((JTextField) field(o, nama)).setText(nilai);
    }
    private static void klik(Object o, String nama) { ((JButton) field(o, nama)).doClick(); }

    public static void main(String[] args) throws Exception {
        com.formdev.flatlaf.FlatLightLaf.setup();
        SwingUtilities.invokeAndWait(() -> {
            try { periksa(); } finally { for (Window w : Window.getWindows()) w.dispose(); }
        });
        System.out.println("LULUS: model events, CRUD, sortir/filter, status, menu, validasi, batal, modal.");
    }

    private static void periksa() {
        KatalogBuku form = new KatalogBuku();
        BukuTableModel model = (BukuTableModel) field(form, "model");
        JTable tabel = (JTable) field(form, "bukuTable");
        cek(model.getRowCount() == 5, "Lima data contoh");
        cek(!((JButton) field(form, "ubahButton")).isEnabled(), "Ubah tanpa pilihan nonaktif");
        cek(!((JMenuItem) field(form, "hapusItem")).isEnabled(), "Hapus tanpa pilihan nonaktif");
        for (String aksi : new String[]{"tambah", "ubah", "hapus"}) {
            cek(((JMenuItem) field(form, aksi + "Item")).getAccelerator() != null, "Pintasan " + aksi);
        }
        List<Integer> events = new ArrayList<>();
        model.addTableModelListener(e -> events.add(e.getType()));
        model.tambah(new Buku("UJI", "Uji [buku]", "Penulis", 2020, StatusBuku.TERSEDIA));
        teks(form, "cariField", "[");
        cek(tabel.getRowCount() == 1, "Pencarian karakter regex harus literal");
        tabel.setRowSelectionInterval(0, 0);
        int baris = tabel.convertRowIndexToModel(tabel.getSelectedRow());
        cek(baris == 5, "Konversi baris setelah filter");
        cek(((JMenuItem) field(form, "ubahItem")).isEnabled(), "Ubah aktif setelah dipilih");
        model.ubah(baris, model.get(0));
        cek(tabel.getRowCount() == 0, "Ubah otomatis mengevaluasi ulang filter");
        cek(((JLabel) field(form, "statusLabel")).getText().contains("Menampilkan 0 dari 6"), "Status setelah ubah");
        model.hapus(baris);
        cek(events.equals(List.of(TableModelEvent.INSERT, TableModelEvent.UPDATE, TableModelEvent.DELETE)), "Event model tepat");
        teks(form, "cariField", "");
        tabel.getRowSorter().toggleSortOrder(1);
        tabel.setRowSelectionInterval(0, 0);
        int pertama = tabel.convertRowIndexToModel(0);
        cek(pertama != 0, "Urutan tampilan berbeda dari model");
        model.hapus(pertama);
        cek(model.getRowCount() == 4 && tabel.getRowCount() == 4, "Hapus hasil konversi");
        cek(model.jumlahTersedia() == 3, "Jumlah tersedia setelah menghapus buku dipinjam");

        DialogBuku dialog = new DialogBuku(form, "Uji validasi", null);
        cek(dialog.isModal(), "Dialog modal");
        klik(dialog, "simpanButton");
        cek(field(dialog, "hasil") == null, "Isian wajib ditolak");
            teks(dialog, "kodeField", "UJI");
            teks(dialog, "judulField", "Judul uji");
            for (String salah : new String[]{"abc", "1899", "999999999999", "" + (java.time.Year.now().getValue() + 1)}) {
                teks(dialog, "tahunTerbitField", salah);
                klik(dialog, "simpanButton");
                cek(field(dialog, "hasil") == null, "Tahun salah ditolak: " + salah);
            }
            teks(dialog, "tahunTerbitField", "1900");
        klik(dialog, "simpanButton");
        cek(field(dialog, "hasil") != null, "Data valid diterima");
        DialogBuku batal = new DialogBuku(form, "Uji batal", model.get(0));
        klik(batal, "batalButton");
        cek(field(batal, "hasil") == null, "Batal tidak mengubah data");
        DialogBuku modal = new DialogBuku(form, "Uji modal", model.get(0));
        Timer timer = new Timer(150, e -> klik(modal, "simpanButton"));
        timer.setRepeats(false);
        timer.start();
        cek(modal.tampilkan() != null, "tampilkan menunggu hasil simpan pada dialog modal");
    }
}
