# P11 - Akses Database dengan JDBC (SiPerpus)

Proyek Maven praktikum Pemrograman Berbasis Objek 2 (TIF1508) Pertemuan 11 untuk mengakses basis data MySQL `pbo2_perpustakaan` (SiPerpus) menggunakan JDBC, MySQL Connector/J `8.4.0`, `PreparedStatement`, `try-with-resources`, dan konfigurasi koneksi terpusat di luar kode sumber.

## Konfigurasi Awal

1. Jalankan MySQL (Laragon) dan eksekusi skrip `database/pbo2_perpustakaan.sql` melalui HeidiSQL atau klien MySQL.
2. Salin `config.example.properties` menjadi `config.properties`, lalu sesuaikan `db.url`, `db.user`, dan `db.password`. File `config.properties` diabaikan oleh Git melalui `.gitignore` agar kredensial tidak terunggah ke repository.
3. Kompilasi proyek dengan Maven:
   ```bash
   mvn compile
   ```
4. Jalankan kelas yang diinginkan, misalnya `CrudAnggotaKonsol`:
   ```bash
   mvn exec:java -Dexec.mainClass="id.ac.uniska.pbo2.p11.CrudAnggotaKonsol"
   ```

---

## Tangkapan Layar Keluaran `CrudAnggotaKonsol`

![alt text](image.png)

### Penjelasan Uji Coba Penghapusan NPM `2410010001`

Apabila method `hapusNpm("2410010001")` dijalankan, MySQL akan **menolak** penghapusan dan JDBC melempar `java.sql.SQLIntegrityConstraintViolationException` (*Cannot delete or update a parent row: a foreign key constraint fails*). Hal ini disebabkan oleh adanya constraint **FOREIGN KEY** bernama `fk_peminjaman_anggota` pada tabel `peminjaman` (`FOREIGN KEY (anggota_id) REFERENCES anggota (id)`), karena anggota dengan NPM `2410010001` (`Siti Rahmah`, `id = 1`) masih memiliki catatan transaksi peminjaman pada tabel `peminjaman`. Mekanisme ini menjaga integritas referensial agar tidak ada data peminjaman yang yatim (*orphan record*).

---

## Jawaban Eksperimen Praktikum 6

### 1. Klik Stop di Laragon, lalu jalankan `UjiKoneksi`. Pesan ap yang muncul?

**Pesan yang muncul:**
```text
Koneksi gagal: Communications link failure

The last packet sent successfully to the server was 0 milliseconds ago. The driver has not received any packets from the server.
```

**Penjelasan:**
Saat layanan MySQL di Laragonn dihentikan, tidak ada server yang mendengarkan pada `localhost:3306`. Driver MySQL Connector/J gagal membangun koneksi TCP (`java.net.ConnectException: Connection refused`) dan melempar `com.mysql.cj.jdbc.exceptions.CommunicationsException` (turunan dari `SQLException`). Exception ini ditangkap oleh blok `catch (SQLException e)` pada `UjiKoneksi.main()`, sehingga proram mencetak pesan `"Koneksi gagal: " + e.getMessage()`.

---

### 2. Ganti nama `config.properties` menjadi `config.txt`, lalu jalankan `UjiKoneksi`. Exception apa yang terjadi dan dari method mana?

**Exception yang terjadi:**
```text
Exception in thread "main" java.lang.IllegalStateException: File config.properties tidak ditemukan. Salin config.example.properties menjadi config.properties.
        at id.ac.uniska.pbo2.p11.KoneksiDatabase.bacaKonfigurasi(KoneksiDatabase.java:36)
        at id.ac.uniska.pbo2.p11.KoneksiDatabase.buka(KoneksiDatabase.java:25)
        at id.ac.uniska.pbo2.p11.UjiKoneksi.main(UjiKonekksi.java:12)
```

**Sumber method:**
Exception `java.lang.IllegalStateException` dilempar secara langsung oleh method **`KoneksiDatabase.bacaKonfigurasi()`** (yang dipanggil oleh `KoneksiDatabase.buka()` dari `UjiKoneksi.main()`).

**Penjelasan:**
`KoneksiDatabase` memeriksa keberadaan file `config.properties` mengggunakan `Files.exists(FILE_KONFIGURASI)`. Karena file telah diubah namanya menjadi `config.txt`, pemeriksaan tersebut bernilai `false` dan melempar `IllegalStateException`. Karena `IllegalStateException` merupakan *unchecked exception* (bukan turunan `SQLException`), exception tersebut tidak ditangkap oleh blok `catch (SQLException e)` di `UjiKoneksi` dan langsung menghentikan program.

---

### 3. Di `CrudBukuKonsol`, ubah kode `PBO-101` menjadi `PBO-001`. Mengap `INSERT` ditolak? Constraint apa yang bekerja?

**Alasan `INSERT` ditolak:**
Kode buku `'PBO-001'` sudah ada di tabel `buku` (digunakan oleh data awal `'Core Java Fundamentals'`). Saat query `INSERT` mencoba menyisipkan baris baru dengan kode yang sama, MySQL menolak operasi tersebut dan JDBC melempar:
```text
java.sql.SQLIntegrityConstraintViolationException: Duplicate entry 'PBO-001' for key 'buku.kode'
```

**Constraint yang bekerja:**
Constraint **`UNIQUE`** pada kolom `kode` di tabel `buku` (`kode VARCHAR(10) NOT NULL UNIQUE`), yang menjamin setiap kode buku bersifat unik dan tidak boleh duplikat.

---

### 4. Di method `cariJudul`, apa yang terjadi jika baris `ps.setString(1, "%" + kata + "%")` dihapus?

**Yang terjadi:**
Program tetap berhasil dikompilasi, tetapi saat dijalankan dan mencapai `ps.executeQuery()`, driver MySQL Connector/J melempar exception berikut:
```text
java.sql.SQLException: No value specified for parameter 1
```

**Penjelasan:**
Query SQL `SELECT kode, judul FROM buku WHERE judul LIKE ? ORDER BY judul` memiliki satu placeholder parameter (`?`). `PreparedStatement` mewajibkan setiap parameter diikat (*bind*) nilainya sebelum perintah dieksekusi. Jika `ps.setString(1, ...)` dihapus, parameter ke-1 tidak memiliki nilai sehingga eksekusi query ditolak oleh driver JDBC.

---

## Deklarasi Penggunaan AI

AI model Gemini digunakan untuk membantu penyusunan dan merapikan kalimat pada README
