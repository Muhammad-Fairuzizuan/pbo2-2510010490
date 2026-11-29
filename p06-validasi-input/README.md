# P06 · Validasi input anggota perpustakaan

Buka proyek Maven di NetBeans, pilih FormAnggotaPerpustakaan.java, lalu tekan **Shift+F6**. Desain form tersedia di berkas .form pada package yang sama.

## Form saat validasi gagal

![Form menampilkan kesalahan pada lima isian](bukti/form-kesalahan.png)

Pada percobaan ini NPM diisi 12345, nama Al, email siti@, dan nomor HP 0812. Program studi masih pada pilihan awal. Setelah persetujuan dicentang dan Daftar ditekan, form menampilkan pesan di dekat setiap isian serta ringkasan jumlah kesalahan.

## Jendela navigator yang memperlihatkan label pesan
![Jendela navigator menampilkan label pesan](bukti/navigator-labelpesan.png)

## Eksperimen Praktikum 4

| Percobaan | Hasil berdasarkan event handler FormAnggota |
|---|---|
| Ketik huruf di NPM | Huruf tidak masuk. Pada npmFieldKeyTyped, evt.consume() membatalkan ketikan ketika karakter yang diketik ditolak. |
| Isi email dengan siti@ lalu tekan Tab | Ketika fokus meninggalkan email, focusLost memeriksa isi dan menampilkan pesan tentang format email. |
| Lewati Nama yang kosong dengan Tab | Pemeriksaan saat focusLost hanya dijalankan jika nama tidak kosong. Kolom wajib yang masih kosong diperiksa saat Daftar ditekan. |
| Centang persetujuan dan tekan Daftar pada form kosong | Fokus menuju NPM karena NPM menjadi komponen pertama dalam daftar kesalahan. |
| Tekan Alt+N | Fokus berpindah ke Nama lengkap. displayedMnemonic pada label bernilai N dan labelFor mengarah ke namaField. |
| Isi beberapa kolom, klik Batal, lalu pilih No | Data tetap ada. Handler kembali sebelum menjalankan kosongkan(). |

## Peer review

| No. | Heuristik | Temuan | Skor | Saran |
|---|---|---|---:|---|
| 1 | Visibilitas status sistem | Ketika lima isian salah, form menampilkan ringkasan dan pesan di dekat tiap isian. Namun, penghitung digit NPM diperbarui saat tombol keyboard dilepas. Ketika form dikosongkan lewat kode, angka sebelumnya bisa tetap tampil. | 2 | Panggil `updateDigitLabel()` setelah NPM dikosongkan. Uji dengan mengetik lima digit lalu membatalkan pengisian. |
| 2 | Kesesuaian dengan dunia nyata | Istilah **NPM**, **Program studi**, dan **Nomor HP** sesuai dengan istilah yang digunakan calon anggota. | 0 | Pertahankan istilah tersebut. |
| 3 | Kendali dan kebebasan pengguna | Tombol **Batal** meminta konfirmasi jika kolom teks sudah diisi. Jika pengguna hanya mengubah program studi, jenis anggota, atau persetujuan, pilihannya bisa terhapus tanpa konfirmasi. | 2 | Perluas `adaIsian()` agar membandingkan pilihan tersebut dengan nilai awalnya. |
| 4 | Konsistensi dan standar | Pesan wajib isi menyatukan kata, misalnya `NPMWajib diisi`. Hasil ini juga terlihat saat `UjiValidator` dijalankan. | 1 | Di `wajibDiisi()`, gunakan `namaIsian + " wajib diisi"` agar semua pesan konsisten. |
| 5 | Pencegahan kesalahan | Form membatasi ketikan NPM hingga 10 digit dan nomor HP hingga 13 digit. Tombol **Daftar** aktif setelah persetujuan dicentang. | 0 | Pertahankan pemeriksaan saat **Daftar** ditekan agar nilai akhir tetap divalidasi. |
| 6 | Mengenali, bukan mengingat | Contoh email dan nomor HP terlihat sebelum pengguna mengetik. Pada nomor HP, syarat panjang 10–13 digit baru dijelaskan lewat pesan kesalahan. | 1 | Tampilkan petunjuk singkat **“Awali dengan 08, gunakan 10–13 digit.”** |
| 7 | Fleksibilitas dan efisiensi | `Alt+N` mengarahkan fokus ke **Nama lengkap**. Saat pendaftaran gagal, fokus diarahkan ke isian salah pertama. | 0 | Pertahankan pintasan dan urutan fokus tersebut. |
| 8 | Desain estetis dan minimalis | Kesalahan pada lima isian ditampilkan langsung di form. Pengguna bisa membacanya sekaligus tanpa menutup beberapa dialog. | 0 | Pertahankan satu ringkasan dan pesan singkat per isian. |
| 9 | Membantu pengguna memperbaiki kesalahan | Pesan email memberi contoh yang bisa ditiru. Pesan nama `Nama Tidak boleh angka` kurang jelas untuk kasus seperti `Budi2`. | 1 | Gunakan **“Nama tidak boleh mengandung angka.”** |
| 10 | Bantuan dan dokumentasi | Tooltip NPM berbunyi `Isi NPM anda disini`. Pengguna yang belum tahu format NPM masih harus menebak syaratnya. | 1 | Ganti menjadi **“Masukkan 10 digit NPM tanpa spasi, contoh 2410010123.”** |

##Tabel singkat  berisi temuan, perbaikan dan commit perbaikan
| Temuan peninjau | Perbaikan yang saya lakukan | Commit perbaikan |
|---|---|---|
| Saat hanya program studi yang diubah, menekan **Batal** langsung menghapus pilihan tanpa meminta konfirmasi. | Saya memperbarui `adaIsian()` agar mendeteksi perubahan program studi, jenis anggota, dan persetujuan. Tombol **Batal** kini menampilkan dialog konfirmasi. Memilih **No** mempertahankan pilihan, sedangkan **Yes** mengembalikan form ke kondisi awal. | [19afb4f](https://github.com/Muhammad-Fairuzizuan/pbo2-2510010490/commit/19afb4f4ddf69d56c828f4d5743634b2fe0726a0) |

## Deklarasi penggunaan AI

ChatGPT model GPT-6.2 Astra digunakan untuk membantu menyusun README.md dan memberikan penilaian terhadap sistem saya berupa lembar *peer review*.
