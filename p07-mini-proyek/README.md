# P07 - Mini Proyek: Katalog Buku Perpustakaan

## Peta event

| Komponen | Event | Aksi |
|---|---|---|
| `tambahButton`, `tambahItem` (Ctrl+N) | `actionPerformed` | `tambah()` membuka `DialogBuku` modal; hasil valid ditambahkan ke model. |
| `ubahButton`, `ubahItem` (Ctrl+E) | `actionPerformed` | `ubah()` mengonversi indeks tampilan ke model, lalu membuka dialog dengan data awal. |
| `hapusButton`, `hapusItem` (Ctrl+D) | `actionPerformed` | `hapus()` mengonversi indeks, menampilkan konfirmasi, dan menghapus hanya jika Yes. |
| `bukuTable` | `mouseClicked` dua kali pada baris | Membuka dialog ubah. |
| Selection model `bukuTable` | `valueChanged` | Mengaktifkan/menonaktifkan tombol dan menu Ubah/Hapus. |
| `cariField` | `keyReleased` dan perubahan dokumen | `saring()` mencari kode, judul, atau penulis tanpa membedakan huruf besar/kecil. DocumentListener menangani paste/hapus melalui menu konteks. |
| Header `bukuTable` | Klik judul kolom | `TableRowSorter` mengurutkan data; tahun diurutkan sebagai angka. |
| `sorter` | `sorterChanged` | Memperbarui status dan keadaan tombol saat pemetaan baris berubah. |
| `simpanButton` pada `DialogBuku` | `actionPerformed` / Enter | Memvalidasi kode, judul, serta tahun 1900 sampai tahun berjalan; mengembalikan `Buku` dan menutup dialog jika valid. |
| `batalButton` / tombol tutup dialog | `actionPerformed` / tutup jendela | Membatalkan tanpa mengubah data. |
| `keluarItem` | `actionPerformed` | Menutup jendela aplikasi. |
| `tentangItem` | `actionPerformed` | Menampilkan informasi aplikasi. |

Mnemonic menu: **Alt+F** untuk File, **Alt+B** untuk Buku, dan **Alt+A** untuk Bantuan. Tombol dan menu memakai method aksi yang sama.

## Tautan video demo

[Tonton video demo mini proyek](bukti/demo-mini-proyek.mp4)

## Deklarasi AI

ChatGPT digunakan untuk membantu penyusunan README.md