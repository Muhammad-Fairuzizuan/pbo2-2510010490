package id.ac.uniska.pbo2.p07;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class KontakTableModel extends AbstractTableModel {
    private static final String[] KOLOM = {"Nama", "Telepon", "Email", "Kategori"};
    private final List<Kontak> daftar = new ArrayList<>();

    @Override public int getRowCount() { return daftar.size(); }
    @Override public int getColumnCount() { return KOLOM.length; }
    @Override public String getColumnName(int kolom) { return KOLOM[kolom]; }
    @Override public Class<?> getColumnClass(int kolom) {
        return kolom == 3 ? Kategori.class : String.class;
    }
    @Override public Object getValueAt(int baris, int kolom) {
        Kontak data = daftar.get(baris);
        return switch (kolom) {
            case 0 -> data.nama();
            case 1 -> data.telepon();
            case 2 -> data.email();
            case 3 -> data.kategori();
            default -> throw new IndexOutOfBoundsException("Kolom: " + kolom);
        };
    }
    public Kontak get(int baris) { return daftar.get(baris); }
    public void tambah(Kontak data) {
        daftar.add(data);
        int baris = daftar.size() - 1;
        fireTableRowsInserted(baris, baris);
    }
    public void ubah(int baris, Kontak data) {
        daftar.set(baris, data);
        fireTableRowsUpdated(baris, baris);
    }
    public void hapus(int baris) {
        daftar.remove(baris);
        fireTableRowsDeleted(baris, baris);
    }
}
