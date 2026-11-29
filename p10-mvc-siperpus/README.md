# P10 — Class Diagram dan MVC

SiPerpus mengelola data buku dengan Java Swing dan pola MVC. Saat dibuka, aplikasi memuat lima buku contoh. Perubahan tersimpan di memori selama aplikasi berjalan.

## Menjalankan aplikasi

Buka folder ini sebagai proyek Maven di NetBeans dengan JDK 21 atau lebih baru. Pilih **Clean and Build**, lalu **Run Project**. Kelas utama proyek adalah `id.ac.uniska.pbo2.siperpus.AplikasiBuku`.

## Jawaban eksperimen Praktikum 6

1. **Menggunakan `new BukuDaoMemori()`.** Judul kolom tetap tampil, tetapi tabel kosong dan status menunjukkan “Menampilkan 0 buku”. Tombol Tambah tetap aktif. Cukup ubah cara membuat DAO di `AplikasiBuku`. Controller tetap memanggil `semua()` melalui interface yang sama.
2. **Menambahkan kode `PBO-001`.** Dengan data contoh dan isian lain yang valid, muncul pesan “Kode PBO-001 sudah dipakai buku lain.” Setelah pesan ditutup, dialog Tambah Buku terbuka kembali dengan kode, judul, penulis, tahun, dan stok yang baru dimasukkan. Controller mengirim kembali objek isian terakhir, sehingga cukup koreksi kodenya lalu simpan.
3. **Memindahkan `dao.hapus(...)` ke `PanelBuku`.** Panel harus mengimpor `id.ac.uniska.pbo2.siperpus.dao.BukuDao` dan menerima referensi DAO. Akibatnya, view ikut mengatur penghapusan data. Dalam rancangan semula, panel menyediakan pilihan baris dan konfirmasi, sedangkan `BukuController` mengambil ID, memanggil DAO, dan memuat ulang tabel.
4. **Menambahkan `List<Buku> stokHabis()` ke `BukuDao`.** Kompilasi gagal pada `BukuDaoMemori`. Sebagai kelas konkret yang mengimplementasikan interface tersebut, kelas ini wajib menyediakan implementasi method baru, meskipun controller belum memanggilnya.
5. **Menambahkan tombol Cetak tanpa event.** Tombol tampil dan dapat ditekan, tetapi belum menjalankan perintah. Tambahkan getter tombol di `PanelBuku`, lalu pasang `ActionListener` di `BukuController` untuk menangani permintaan cetak. Dengan pembagian ini, panel menyediakan komponen dan controller menentukan tindakan saat pengguna menekannya.

## Deklarasi penggunaan AI

ChatGPT digunakan untuk membantu penyusunan README.md
