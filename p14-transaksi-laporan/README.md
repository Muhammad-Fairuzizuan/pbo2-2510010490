# P14 — Transaksi, Laporan, dan Uji Kegunaan

Proyek `p14-transaksi-laporan` menggabungkan seluruh fitur **SiPerpus** (Buku, Anggota, Peminjaman, dan Laporan) ke dalam satu jendela utama bertab (`JendelaUtama`) menggunakan Java Swing (FlatLaf), pola MVC, DAO JDBC (MySQL), `PeminjamanService`, serta unit test JUnit 5.

## Menjalankan Aplikasi dan Unit Test

1. Pastikan layanan MySQL aktif dan jalankan skrip [`database/pbo2_perpustakaan.sql`](database/pbo2_perpustakaan.sql) agar data contoh kembali bersih.
2. Salin [`config.example.properties`](config.example.properties) menjadi `config.properties`, lalu sesuaikan `db.url`, `db.user`, dan `db.password` dengan pengaturan MySQL lokal (file `config.properties` diabaikan Git melalui `.gitignore`).
3. Buka folder `p14-transaksi-laporan` sebagai proyek Maven di Apache NetBeans (JDK 21 atau lebih baru), lalu pilih **Run** untuk menjalankan `AplikasiSiPerpus`.
4. Klik kanan proyek lalu pilih **Test** (atau `mvn test`). Seluruh test lulus tanpa kegagalan: 39 test inti Modul 14 (`PeminjamanServiceTest`: 12, `ValidatorTest`: 17, `FormatTest`: 7, `EksporCsvTest`: 3) ditambah 4 test `PerpanjanganTest` yang ikut tersalin dari `Test Packages` Pertemuan 13 (total 43 test lulus).

## 1. Tangkapan Layar Panel Test Results

![Test Results Lulus](screenshot-test-results.png)

## 2. Jawaban Eksperimen Praktikum 6

1. **Mengganti `IS NULL` menjadi `= NULL` di `LaporanDaoJdbc.peminjamanAktif`.**  
   Tabel *Buku yang belum dikembalikan* di halaman Peminjaman menjadi kosong (tidak ada baris yang tampil), padahal seharusnya ada 4 peminjaman aktif pada data contoh. Di SQL, `NULL` berarti data kosong/tidak diketahui sehingga perbandingan `= NULL` tidak pernah bernilai benar. Untuk memeriksa nilai kosong di SQL harus menggunakan `IS NULL` (dan `IS NOT NULL`). Setelah dikembalikan ke `IS NULL`, keempat peminjaman aktif kembali tampil.

2. **Meminjamkan buku kepada anggota yang sama sampai empat kali.**  
   Peminjaman ke-1 sampai ke-3 berhasil dicatat dan stok buku berkurang setiap kali transaksi berhasil. Pada percobaan ke-4, transaksi ditolak dan muncul dialog peringatan dengan pesan:  
   `Siti Rahmah sudah meminjam 3 buku. Kembalikan salah satu buku terlebih dahulu.`  
   Pesan tersebut dihasilkan oleh kelas `PeminjamanService` pada method `pinjam()` (yang melempar `AturanPeminjamanException` saat `jumlahAktif >= BATAS_PINJAM`), lalu ditangkap oleh `PeminjamanController` dan ditampilkan lewat `PanelPeminjaman.tampilkanPeringatan()`.

3. **Mengembalikan buku melewati jatuh tempo lalu membuka tab Buku.**  
   Saat buku dikembalikan melewati tanggal jatuh tempo (misalnya peminjaman Nur Aisyah pada buku `PBO-001` dengan jatuh tempo `12/09/2026` dikembalikan pada `15/09/2026`), denda dihitung sebesar `Rp3.000` dan stok buku `PBO-001` langsung bertambah di database dari `2` menjadi `3`. Ketika tab **Buku** dibuka, stok langsung berubah tanpa menekan tombol apa pun karena `PeminjamanService.kembalikan()` memperbarui stok ke MySQL lewat `BukuDaoJdbc.ubah()`, dan `JendelaUtama` memiliki event `halamanTabStateChanged` yang otomatis menjalankan `bukuController::segarkan` setiap kali tab **Buku** dipilih sehingga data dibaca ulang dari database.

## 3. Jawaban Eksperimen Tugas 2

1. **Mengisi rentang `01/09/2026` sampai `30/09/2026` dengan status `Terlambat`.**  
   Hasilnya dapat berbeda jika dicoba pada hari lain karena `LaporanController` mengirim tanggal hari ini (`LocalDate.now()`) sebagai parameter pembanding ke query `LaporanDaoJdbc.peminjaman()`. Saat status **Terlambat** dipilih, query menambahkan syarat `p.tanggal_kembali IS NULL AND p.jatuh_tempo < ?` dengan `?` diisi tanggal hari itu. Jadi, peminjaman yang belum dikembalikan hanya akan masuk daftar jika tanggal jatuh temponya sudah terlewati pada hari pengujian dilakukan.

2. **Klik Ekspor CSV lalu membuka file di Excel — apakah kolom Denda dapat dijumlahkan dengan rumus `SUM`?**  
   Ya, kolom **Denda** dapat langsung dijumlahkan menggunakan rumus `=SUM(...)` di Excel (pada data contoh September 2026 totalnya `6000`). Hal ini karena `BarisLaporanTableModel` dan `RekapBukuTableModel` menyimpan nilai denda sebagai angka bertipe `Long` (`0`, `3000`), bukan teks `Rp3.000`. Format `Rp` hanya ditampilkan di layar oleh `RupiahRenderer`, sedangkan `EksporCsv` menulis nilai asli dari `TableModel` ke CSV dengan pemisah `;` dan penanda UTF-8 sehingga Excel langsung membacanya sebagai kolom angka.

3. **Klik Cetak dan memilih Microsoft Print to PDF.**  
   Pada hasil PDF, tabel dicetak menyesuaikan lebar halaman (`FIT_WIDTH`) sehingga semua kolom terlihat tanpa terpotong. Di bagian atas halaman tampil judul laporan beserta rentang tanggalnya (misalnya `SiPerpus, Daftar Peminjaman 01/09/2026 sampai 30/09/2026`), dan di bagian bawah halaman tampil nomor halaman otomatis (`Halaman 1`).

## 4. Deklarasi Penggunaan AI

AI (Gemini) digunakan untuk membantu verifikasi unit test dan merapikan penulisan `README.md`.
