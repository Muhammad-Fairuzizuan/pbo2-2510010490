// Nama: Muhammad Fairuzizuan; NPM: 2510010490
package id.ac.uniska.pbo2.uts;

public class BelanjaCheck {
    public static void main(String[] args) {
        BelanjaTableModel model = new BelanjaTableModel();
        model.tambah(new Barang("Pulpen", Barang.Kategori.ALAT_TULIS, 3500, 4));
        model.tambah(new Barang("Buku Tulis", Barang.Kategori.ALAT_TULIS, 6000, 10));
        model.tambah(new Barang("Tas Bekal", Barang.Kategori.LAINNYA, 26000, 1));
        assert model.getTotal() == 100_000;
        assert model.getDiskon() == 10_000;
        model.tambah(new Barang("Spidol", Barang.Kategori.ALAT_TULIS, 12500, 2));
        assert model.getTotal() == 125_000;
        assert model.getDiskon() == 12_500;
        assert model.getBayar() == 112_500;
        assert model.adaNama("pulpen");
        assert "Rp125.000".equals(BelanjaTableModel.rupiah(model.getTotal()));
    }
}
