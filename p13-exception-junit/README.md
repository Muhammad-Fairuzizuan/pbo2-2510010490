# P13 — Exception Handling dan Unit Test

Proyek ini mengimplementasikan aturan bisnis peminjaman, pengembalian, dan perpanjangan buku SiPerpus pada `PeminjamanService`, validasi isian form pada `Validator`, custom checked exception `AturanPeminjamanException`, pencatatan log menggunakan `java.util.logging`, serta pengujian otomatis menggunakan JUnit 5 dengan DAO di memori (`BukuDaoMemori`, `AnggotaDaoMemori`, dan `PeminjamanDaoMemori`).

## Menjalankan proyek dan unit test

1. Buka folder `p13-exception-junit` sebagai proyek Maven di Apache NetBeans dengan JDK 21 atau lebih baru.
2. Untuk menjalankan demo skenario exception dan logging (`DemoPeminjaman`), klik kanan proyek lalu pilih **Run**.
3. Untuk menjalankan seluruh unit test JUnit 5, klik kanan proyek lalu pilih **Test** (atau jalankan `mvn test`). Hasil yang diharapkan adalah **33 test lulus** (`PeminjamanServiceTest`: 12, `PerpanjanganTest`: 4, `ValidatorTest`: 17) tanpa mengubah file test.

## 1. Tangkapan Layar Panel Test Results (33 Test Lulus)

![Test Results 33 Test Lulus](screenshot-test-results.png)

## 2. Catatan Hasil Eksperimen Praktikum 6

Pengujian awal sebelum eksperimen (29 test: 12 pada `PeminjamanServiceTest` dan 17 pada `ValidatorTest`) seluruhnya lulus. Berikut hasil dari empat eksperimen yang dijalankan satu per satu lalu dikembalikan ke kondisi semula:

### Eksperimen 1: Mengubah `DENDA_PER_HARI` menjadi `2000`
- **Ringkasan hasil:** `Tests run: 29, Failures: 3, Errors: 0, Skipped: 0` (`BUILD FAILURE`).
- **Test yang gagal dan pesannya:**
  1. `PeminjamanServiceTest.hitungDendaSesuaiHariTerlambat` (`kembali 1 hari setelah jatuh tempo, denda 1000`):
     `org.opentest4j.AssertionFailedError: expected: <1000> but was: <2000>`
  2. `PeminjamanServiceTest.hitungDendaSesuaiHariTerlambat` (`kembali 5 hari setelah jatuh tempo, denda 5000`):
     `org.opentest4j.AssertionFailedError: expected: <5000> but was: <10000>`
  3. `PeminjamanServiceTest.kembaliTerlambatDikenaiDenda` (`Kembali terlambat 3 hari: denda Rp3.000`):
     `org.opentest4j.AssertionFailedError: expected: <3000> but was: <6000>`
- **Penyebab:** Nilai tarif denda per hari berubah dari Rp1.000 menjadi Rp2.000 sehingga setiap kasus yang terlambat (1 hari, 3 hari, dan 5 hari) menghasilkan denda dua kali lipat dari nilai harapan pada test. Kasus pengembalian lebih cepat (`-2` hari) dan tepat waktu (`0` hari) tetap lulus karena `0 * 2000` tetap bernilai `0`.

### Eksperimen 2: Mengganti `Math.max(0, hariTerlambat) * DENDA_PER_HARI` menjadi `hariTerlambat * DENDA_PER_HARI`
- **Ringkasan hasil:** `Tests run: 29, Failures: 1, Errors: 0, Skipped: 0` (`BUILD FAILURE`).
- **Test yang gagal dan pesannya:**
  1. `PeminjamanServiceTest.hitungDendaSesuaiHariTerlambat` (`kembali -2 hari setelah jatuh tempo, denda 0`):
     `org.opentest4j.AssertionFailedError: expected: <0> but was: <-2000>`
- **Penyebab:** Saat buku dikembalikan 2 hari sebelum jatuh tempo, `ChronoUnit.DAYS.between(jatuhTempo, tanggalKembali)` menghasilkan `-2`. Tanpa `Math.max(0, hariTerlambat)`, nilai negatif tersebut langsung dikalikan `DENDA_PER_HARI` sehingga menghasilkan denda negatif (`-2000`), padahal pengembalian lebih awal tidak dikenai denda (`0`). Kegagalan test ini menunjukkan pentingnya menjaga batas bawah perhitungan denda.

### Eksperimen 3: Menjadikan pemeriksaan `sudahKembali()` pada `kembalikan()` sebagai komentar
- **Ringkasan hasil:** `Tests run: 29, Failures: 1, Errors: 0, Skipped: 0` (`BUILD FAILURE`).
- **Test yang gagal dan pesannya:**
  1. `PeminjamanServiceTest.kembalikanDuaKaliDitolak` (`Mengembalikan dua kali ditolak`):
     `org.opentest4j.AssertionFailedError: Expected id.ac.uniska.pbo2.siperpus.service.AturanPeminjamanException to be thrown, but nothing was thrown.`
- **Penyebab:** Karena validasi `peminjaman.sudahKembali()` dinonaktifkan, pemanggilan `kembalikan()` kedua kali untuk transaksi yang sama tetap diproses tanpa melempar `AturanPeminjamanException`. Pada log juga terlihat transaksi yang sama dicatat selesai dua kali (`INFO: Peminjaman 1 selesai, denda 0`), dan stok buku ikut bertambah dua kali melebihi stok semula.

### Eksperimen 4: Menghapus anotasi `@BeforeEach` pada `PeminjamanServiceTest`
- **Ringkasan hasil:** `Tests run: 29, Failures: 1, Errors: 7, Skipped: 0` (`BUILD FAILURE`).
- **Test yang gagal / error dan pesannya:**
  - **1 Failure:**
    1. `PeminjamanServiceTest.pinjamDitolakJikaAnggotaTidakAda`:
       `Unexpected exception type thrown, expected: <id.ac.uniska.pbo2.siperpus.service.AturanPeminjamanException> but was: <java.lang.NullPointerException>`
  - **7 Errors:**
    1. `PeminjamanServiceTest.pinjamMengurangiStokDanMenetapkanJatuhTempo`:
       `java.lang.NullPointerException: Cannot invoke "id.ac.uniska.pbo2.siperpus.model.Anggota.id()" because "this.anggota" is null`
    2. `PeminjamanServiceTest.pinjamDitolakJikaStokHabis`:
       `java.lang.NullPointerException: Cannot invoke "id.ac.uniska.pbo2.siperpus.model.Buku.denganStok(int)" because "this.buku" is null`
    3. `PeminjamanServiceTest.pinjamDitolakJikaMencapaiBatas`:
       `java.lang.NullPointerException: Cannot invoke "id.ac.uniska.pbo2.siperpus.dao.memori.BukuDaoMemori.tambah(id.ac.uniska.pbo2.siperpus.model.Buku)" because "this.bukuDao" is null`
    4. `PeminjamanServiceTest.kembaliTepatWaktu`:
       `java.lang.NullPointerException: Cannot invoke "id.ac.uniska.pbo2.siperpus.model.Anggota.id()" because "this.anggota" is null`
    5. `PeminjamanServiceTest.kembaliTerlambatDikenaiDenda`:
       `java.lang.NullPointerException: Cannot invoke "id.ac.uniska.pbo2.siperpus.model.Anggota.id()" because "this.anggota" is null`
    6. `PeminjamanServiceTest.kembalikanDuaKaliDitolak`:
       `java.lang.NullPointerException: Cannot invoke "id.ac.uniska.pbo2.siperpus.model.Anggota.id()" because "this.anggota" is null`
    7. `PeminjamanServiceTest.tanggalKembaliSebelumPinjamDitolak`:
       `java.lang.NullPointerException: Cannot invoke "id.ac.uniska.pbo2.siperpus.model.Anggota.id()" because "this.anggota" is null`
- **Penyebab:** Tanpa anotasi `@BeforeEach`, JUnit tidak menjalankan method `siapkanData()` sebelum setiap test. Akibatnya seluruh field instance (`bukuDao`, `peminjamanDao`, `service`, `buku`, `anggota`) tetap `null` dan memicu `NullPointerException`. Pada `pinjamDitolakJikaAnggotaTidakAda`, `NullPointerException` terjadi di dalam lambda `assertThrows` sehingga tercatat sebagai *Failure* (tipe exception tidak sesuai harapan), sedangkan pada 7 test lainnya terjadi di luar `assertThrows` sehingga tercatat sebagai *Error*. Empat kasus `hitungDendaSesuaiHariTerlambat` tetap lulus karena hanya memanggil method `static` `PeminjamanService.hitungDenda()` tanpa memakai field instance.

## 3. Deklarasi Penggunaan AI
AI model Gemini digunakan untuk membantu penyusunan dan merapikan kalimat pada file `README.md`
