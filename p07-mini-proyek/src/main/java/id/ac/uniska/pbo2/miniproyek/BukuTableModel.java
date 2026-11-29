package id.ac.uniska.pbo2.miniproyek;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class BukuTableModel extends AbstractTableModel {
    private static final String[] KOLOM = {"Kode", "Judul", "Penulis", "Tahun terbit", "Status"};
    private final List<Buku> daftar = new ArrayList<>();

    @Override public int getRowCount() { return daftar.size(); }
    @Override public int getColumnCount() { return KOLOM.length; }
    @Override public String getColumnName(int kolom) { return KOLOM[kolom]; }
    @Override public Class<?> getColumnClass(int kolom) {
        return kolom == 3 ? Integer.class : kolom == 4 ? StatusBuku.class : String.class;
    }
    @Override public Object getValueAt(int baris, int kolom) {
        Buku data = daftar.get(baris);
        return switch (kolom) {
            case 0 -> data.kode();
            case 1 -> data.judul();
            case 2 -> data.penulis();
            case 3 -> data.tahunTerbit();
            case 4 -> data.status();
            default -> throw new IndexOutOfBoundsException("Kolom: " + kolom);
        };
    }
    public Buku get(int baris) { return daftar.get(baris); }
    public void tambah(Buku data) {
        daftar.add(data);
        int baris = daftar.size() - 1;
        fireTableRowsInserted(baris, baris);
    }
    public void ubah(int baris, Buku data) {
        daftar.set(baris, data);
        fireTableRowsUpdated(baris, baris);
    }
    public void hapus(int baris) {
        daftar.remove(baris);
        fireTableRowsDeleted(baris, baris);
    }

    public long jumlahTersedia() {
        return daftar.stream().filter(b -> b.status() == StatusBuku.TERSEDIA).count();
    }
}
