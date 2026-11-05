// Nama: Muhammad Fairuzizuan; NPM: 2510010490
package id.ac.uniska.pbo2.uts;

import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import javax.swing.table.AbstractTableModel;

public class BelanjaTableModel extends AbstractTableModel {
    private static final String[] KOLOM = {"Nama Barang", "Kategori", "Harga", "Jumlah", "Subtotal"};
    private static final NumberFormat RUPIAH = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("id-ID"));
    private final List<Barang> barang = new ArrayList<>();

    @Override public int getRowCount() { return barang.size(); }
    @Override public int getColumnCount() { return KOLOM.length; }
    @Override public String getColumnName(int column) { return KOLOM[column]; }

    @Override public Object getValueAt(int row, int column) {
        Barang item = barang.get(row);
        switch (column) {
            case 0: return item.getNama();
            case 1: return item.getKategori();
            case 2: return rupiah(item.getHarga());
            case 3: return item.getJumlah();
            case 4: return rupiah(item.getSubtotal());
            default: throw new IndexOutOfBoundsException(column);
        }
    }

    public static String rupiah(long nilai) {
        return RUPIAH.format(nilai).replace("\u00a0", "").replace(",00", "");
    }

    public boolean adaNama(String nama) {
        return barang.stream().anyMatch(item -> item.getNama().equalsIgnoreCase(nama));
    }

    public void tambah(Barang item) {
        int row = barang.size();
        barang.add(item);
        fireTableRowsInserted(row, row);
    }

    public long getTotal() {
        return barang.stream().mapToLong(Barang::getSubtotal).sum();
    }

    public long getDiskon() {
        return getTotal() >= 100_000 ? getTotal() / 10 : 0;
    }

    public long getBayar() {
        return getTotal() - getDiskon();
    }
}
