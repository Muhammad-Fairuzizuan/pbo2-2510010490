# P07 - Tabel dan Menu: Daftar Kontak

## Jawaban eksperimen Praktikum 5

1. **`fireTableRowsInserted(baris, baris)` dinonaktifkan.** Data baru masuk ke `List`, tetapi tabel tidak menerima pemberitahuan penambahan. Dengan sorter aktif, tampilan tidak langsung memperlihatkan kontak baru karena pemetaan baris belum diperbarui. Pemanggilan `fireTableRowsInserted` harus dikembalikan agar model dan tampilan sinkron.

2. **`barisTerpilih()` langsung mengembalikan `getSelectedRow()`.** Setelah mencari `ah`, Ahmad Fauzi berada pada baris tampilan 1, sedangkan posisinya pada model adalah 2 (indeks mulai dari 0). Dialog konfirmasi justru menampilkan **Budi Santoso**, yaitu data model indeks 1. Pilih **No** agar tidak menghapus data yang salah. Solusinya ialah `convertRowIndexToModel` sebelum membaca, mengubah, atau menghapus data.

3. **Dialog diubah menjadi nonmodal (`false`).** Jendela utama tetap dapat diklik. `setVisible(true)` langsung kembali sehingga `tampilkan()` mengembalikan `null` sebelum pengguna menekan Simpan. Ketika Simpan akhirnya ditekan, atribut `hasil` terisi, tetapi pemanggil sudah melewati pemeriksaan hasil: kontak baru tidak ditambahkan ke tabel. Dialog dikembalikan menjadi modal agar pemanggil menunggu.

4. **Ctrl+N, Ctrl+E, dan Ctrl+D.** Ctrl+N membuka Tambah Kontak. Ctrl+E membuka Ubah dan Ctrl+D membuka konfirmasi Hapus hanya ketika baris dipilih. `perbaruiTombol()` menonaktifkan tombol serta item menu Ubah/Hapus ketika tidak ada pilihan; accelerator item yang nonaktif tidak menjalankan aksinya. Method aksi juga memeriksa indeks `-1`.

5. **Accelerator Hapus diganti menjadi Delete tanpa Ctrl melalui Design.** Baris pengaturan accelerator di `initComponents()` berubah dari:

   ```java
   hapusItem.setAccelerator(javax.swing.KeyStroke.getKeyStroke(
       java.awt.event.KeyEvent.VK_D, java.awt.event.InputEvent.CTRL_DOWN_MASK));
   ```

   menjadi:

   ```java
   hapusItem.setAccelerator(javax.swing.KeyStroke.getKeyStroke(
       java.awt.event.KeyEvent.VK_DELETE, 0));
   ```

   `0` berarti tanpa modifier. Nilai accelerator pada `.form` ikut berubah. Versi akhir memakai **Ctrl+D** kembali.

6. **Model baru dibuat sesudah `initComponents()`.** Terjadi `java.lang.IllegalArgumentException: Cannot set a null TableModel`. Pada saat `kontakTable.setModel(model)` dijalankan, atribut `model` masih `null`. Aplikasi berhenti sebelum mencapai inisialisasi sesudah `initComponents()`. Karena itu, model dibuat saat deklarasi atribut, sebelum dipakai oleh tabel dan sorter.

## Deklarasi AI
ChatGPT digunakan untuk membantu penyusunan README.md