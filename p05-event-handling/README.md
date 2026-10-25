# P05 — Event Handling pada Java Swing

**Nama:** Muhammad Fairuzizuan  
**NPM:** 2510010490  
**Mata Kuliah:** Pemrograman Berorientasi Objek 2  
**Proyek:** `p05-event-handling`

Pada praktikum ini, saya mempelajari cara menangani interaksi pengguna melalui event pada komponen Java Swing. Pembahasan mencakup pengamatan event, konversi suhu, kalkulator sederhana, dan form pendaftaran anggota perpustakaan.

## 1. Tabel Pengamatan Praktikum 2

Tabel berikut saya susun berdasarkan referensi pengamatan yang diberikan, dengan penjelasan jenis event yang disesuaikan dengan mekanisme Java Swing. Event yang terlihat pada log bergantung pada listener yang dipasang.

| No. | Tindakan | Event yang tercatat dan penjelasan |
| --- | --- | --- |
| 1 | Mengarahkan kursor ke tombol, kemudian menjauhkannya | `MouseEvent`, yaitu `mouseEntered` ketika kursor memasuki area tombol dan `mouseExited` ketika kursor meninggalkan area tersebut. |
| 2 | Menekan tombol **Klik saya** | `ActionEvent` melalui `actionPerformed`, yang menandakan bahwa aksi tombol dijalankan. |
| 3 | Mencentang lalu menghapus centang **Aktifkan fitur** | `ItemEvent` melalui `itemStateChanged`. Status berubah menjadi `SELECTED` saat dicentang dan `DESELECTED` saat centang dihapus. |
| 4 | Mengubah pilihan dari **Pagi** menjadi **Malam** | `ItemEvent` untuk pelepasan pilihan **Pagi** (`DESELECTED`) dan pemilihan **Malam** (`SELECTED`). Jika handler menyaring status `SELECTED`, hanya pilihan **Malam** yang diproses. |
| 5 | Mengklik isian, kemudian mengetik **abc** | Isian memperoleh fokus melalui `focusGained`. Pengetikan menghasilkan `KeyEvent`; pada pengetikan biasa, setiap huruf melibatkan `keyPressed`, `keyTyped`, dan `keyReleased`, sesuai listener yang dipasang. |
| 6 | Mengklik tombol setelah mengetik pada isian | `FocusEvent` melalui `focusLost` ketika fokus berpindah dari isian ke tombol. Klik pada tombol juga dapat menjalankan `actionPerformed`. |

## 2. Jawaban Eksperimen Praktikum 3

### 2.1 Menghapus pemeriksaan `ItemEvent.SELECTED`

**Pertanyaan:** Berapa kali pesan `item berubah` tercetak setiap pilihan diganti setelah pemeriksaan `if (evt.getStateChange() == ItemEvent.SELECTED)` dihapus?

**Jawaban:** Pesan tercetak **dua kali** ketika pilihan lama diganti dengan pilihan lain. Satu event terjadi saat pilihan lama dilepas (`DESELECTED`), sedangkan event berikutnya terjadi saat pilihan baru dipilih (`SELECTED`). Pemeriksaan status `SELECTED` membatasi pemrosesan hanya pada pilihan baru.

### 2.2 Mengganti `keyReleased` dengan `keyPressed`

**Pertanyaan:** Mengapa hasil konversi terlambat satu karakter ketika `konversi()` dipanggil melalui `keyPressed` pada `celsiusField`?

**Jawaban:** `keyPressed` dijalankan ketika tombol keyboard mulai ditekan, sebelum karakter hasil penekanan tersebut masuk ke teks isian. Akibatnya, `konversi()` masih membaca isi sebelumnya sehingga hasil terlihat tertinggal satu karakter. Pada `keyReleased`, karakter biasanya sudah masuk ke isian sehingga nilai yang dibaca telah diperbarui.

### 2.3 Menghapus blok `try-catch`

**Pertanyaan:** Apa yang muncul pada jendela Output ketika huruf dimasukkan setelah blok `try-catch` pada `konversi()` dihapus?

**Jawaban:** Jika teks huruf tersebut langsung dikonversi menjadi angka, misalnya melalui `Double.parseDouble()`, Java akan melempar **`NumberFormatException`**. Tanpa penanganan exception, jendela Output biasanya menampilkan pesan kesalahan beserta *stack trace*, dan proses konversi pada pemanggilan itu terhenti.

Dengan demikian, jawaban referensi yang menyatakan tidak ada keluaran perlu dikoreksi untuk kondisi tersebut. Kesimpulan ini merupakan penjelasan teknis; eksperimen tidak dijalankan ulang dalam penyusunan laporan ini.

## 3. Jawaban Eksperimen Praktikum 4

### 3.1 Memasang event melalui Events dan lambda sekaligus

**Pertanyaan:** Berapa kali pesan `kali` tercetak jika event `actionPerformed` ditambahkan melalui tab Events tanpa menghapus lambda di konstruktor? Mengapa satu tombol sebaiknya memakai satu cara?

**Jawaban:** Pesan tercetak **dua kali di jendela Output** untuk satu klik, dengan asumsi kedua listener masing-masing berisi satu `System.out.println("kali")`. Hal ini terjadi karena tombol memiliki dua listener yang sama-sama menerima aksi klik.

Saya sebaiknya memilih satu cara pemasangan listener untuk aksi perkalian agar proses tidak dijalankan dua kali dan kode lebih mudah ditelusuri. `System.out.println()` sendiri mencetak ke Output, bukan ke dialog form.

### 3.2 Menambahkan tombol modulus `%`

**Pertanyaan:** Apa yang perlu diubah pada tab Design dan Source?

**Jawaban:** Pada tab **Design**, saya menambahkan `JButton` ke panel operator, mengatur teksnya menjadi `%`, lalu membuat event `actionPerformed`. Pada tab **Source**, handler tombol memanggil:

```java
hitung('%');
```

Pada percabangan operator di metode `hitung()`, saya menambahkan operasi sisa bagi. Jika kode menggunakan *switch expression*, cabangnya adalah:

```java
case '%' -> a % b;
```

Operator `%` menghitung sisa pembagian, bukan persentase. Contohnya, `10 % 3` menghasilkan `1`. Validasi pembagi nol juga perlu mencakup operator `%`; operand integer akan menyebabkan `ArithmeticException`, sedangkan operand floating-point dapat menghasilkan `NaN`.

### 3.3 Fokus setelah tombol Hapus ditekan

**Pertanyaan:** Mengapa kursor langsung berada pada isian pertama?

**Jawaban:** Handler tombol Hapus tidak hanya mengosongkan isian, tetapi juga mengembalikan fokus ke isian angka pertama, misalnya melalui `requestFocusInWindow()`. Karena fokus sudah berada di sana, pengguna dapat langsung mengetik angka berikutnya tanpa mengklik isian lagi.

## 4. Peta Event `FormAnggotaPerpustakaan`

Peta berikut saya susun dari nama handler yang terlihat pada Navigator dan bukti tampilan form. Screenshot belum memperlihatkan isi semua handler, sehingga fungsi yang masih berupa perkiraan saya tandai secara khusus.

| Komponen | Event | Handler | Fungsi / status verifikasi |
| --- | --- | --- | --- |
| Tombol **Daftar** (`daftarButton`) | `actionPerformed` | `daftarButtonActionPerformed` | Hubungan event dan handler terlihat langsung pada Properties → Events. Dialog ringkasan juga terdokumentasi pada screenshot. |
| Tombol **Batal** (`batalButton`) | `actionPerformed` | `batalButtonActionPerformed` | Nama handler terlihat pada Navigator. Aksi pembatalan atau pengosongan isian perlu dipastikan melalui isi kode. |
| Isian NPM (`npmField`) | `keyReleased` | `npmFieldKeyReleased` | Nama handler terlihat pada Navigator. Diduga memperbarui informasi digit setelah pengetikan; pemanggilan `updateDigitLabel()` perlu dikonfirmasi dari kode. |
| Kotak **Setuju Persyaratan** (`tataTertibCheck`) | `itemStateChanged` | `tataTertibCheckItemStateChanged` | Handler terlihat pada Navigator. Diduga mengatur status aktif tombol Daftar mengikuti status centang; isi handler perlu diperiksa. |
| Kotak **Setuju Persyaratan** (`tataTertibCheck`) | `actionPerformed` | `tataTertibCheckActionPerformed` | Handler juga terlihat pada Navigator. Belum dapat dipastikan apakah berisi aksi tambahan atau masih kosong. |
| Jendela `FormAnggotaPerpustakaan` | `windowClosing` | `formWindowClosing` | Handler terlihat pada Navigator dan screenshot menunjukkan dialog konfirmasi saat jendela hendak ditutup. |

Metode `tampilkanRingkasan()` dan `updateDigitLabel()` juga terlihat pada Navigator. Keduanya merupakan metode bantuan, bukan nama jenis event. Hubungan pemanggilannya perlu dicocokkan dengan kode sumber.

## 5. Dokumentasi Tangkapan Layar

### 5.1 Properties → Events pada tombol Daftar

Screenshot berikut memperlihatkan bahwa event `actionPerformed` pada `daftarButton` terhubung dengan `daftarButtonActionPerformed`.

![Properties bagian Events pada tombol Daftar](images/events-daftar.png)

### 5.2 Dialog ringkasan pendaftaran

Dialog berikut menampilkan data yang telah diisikan pada form anggota perpustakaan.

![Dialog ringkasan data anggota perpustakaan](images/dialog-ringkasan.png)

**Catatan evaluasi:** Pada screenshot, label **Jenis Kelamin** menampilkan nilai **Mahasiswa**. Label tersebut seharusnya **Jenis Anggota** agar sesuai dengan data form. Jendela Output di belakang dialog juga menunjukkan error bahwa `digitLabel` bernilai `null`; inisialisasi atau referensi komponen tersebut masih perlu diperiksa. Munculnya dialog belum membuktikan seluruh fungsi aplikasi bebas error.

### 5.3 Dialog konfirmasi keluar

Screenshot berikut memperlihatkan dialog **Keluar dari aplikasi?** dengan pilihan **Yes** dan **No** saat pengguna hendak menutup jendela.

![Dialog konfirmasi keluar dari aplikasi](images/dialog-konfirmasi-keluar.png)

## 6. Deklarasi Penggunaan AI

Saya menggunakan **ChatGPT dari OpenAI** untuk membantu menyusun struktur README, memparafrasekan referensi jawaban yang diberikan, memperbaiki penjelasan teknis tentang event Java Swing, serta menyusun peta event berdasarkan screenshot.

Tangkapan layar berasal dari proyek yang saya lampirkan, bukan gambar buatan AI. Penyusunan laporan ini tidak mencakup pengujian ulang aplikasi atau pemeriksaan kode sumber secara lengkap. Bagian peta event yang belum terverifikasi telah diberi keterangan agar dapat saya cocokkan kembali dengan implementasi proyek.

## 7. Penempatan Berkas

Simpan `README.md` pada folder proyek bersama folder `images` yang berisi:

- `images/events-daftar.png`
- `images/dialog-ringkasan.png`
- `images/dialog-konfirmasi-keluar.png`

Unggah README dan folder gambar tersebut ke repositori dengan struktur yang sama agar screenshot tampil pada halaman GitHub.
