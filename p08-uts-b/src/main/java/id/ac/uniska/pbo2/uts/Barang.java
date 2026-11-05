// Nama: Muhammad Fairuzizuan; NPM: 2510010490
package id.ac.uniska.pbo2.uts;

public class Barang {
    public enum Kategori {
        ALAT_TULIS("Alat Tulis"), MAKANAN("Makanan"),
        MINUMAN("Minuman"), LAINNYA("Lainnya");

        private final String nama;
        Kategori(String nama) { this.nama = nama; }
        @Override public String toString() { return nama; }
    }

    private final String nama;
    private final Kategori kategori;
    private final long harga;
    private final int jumlah;

    public Barang(String nama, Kategori kategori, long harga, int jumlah) {
        this.nama = nama;
        this.kategori = kategori;
        this.harga = harga;
        this.jumlah = jumlah;
    }

    public String getNama() { return nama; }
    public Kategori getKategori() { return kategori; }
    public long getHarga() { return harga; }
    public int getJumlah() { return jumlah; }
    public long getSubtotal() { return harga * jumlah; }
}
