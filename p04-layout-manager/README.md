# P04 · Layout Manager dan Desain Form

Proyek praktikum PBO 2 menggunakan Java Swing, NetBeans GUI Builder dan FlatLaf 3.5.4. Proyek menargetkan JDK 26. Di NetBeans, **Run Project** membuka GaleriLayout. Untuk menjalankan FormBiodata atau FormAnggotaPerpustakaan, pilih berkas Java yang sesuai lalu tekan **Shift+F6**. Setiap JFrame memiliki pasangan berkas Java dan form.

## Rancangan Form Anggota Perpustakaan

| Bagian | Panel | Layout dan penempatan |
|---|---|---|
| Jendela | JFrame | BorderLayout |
| Header | headerPanel | BoxLayout, sumbu Y, di North jendela |
| Pembungkus isi | isiPanel | BorderLayout, di Center jendela |
| Isi form | formPanel | GridBagLayout, di North pembungkus. Label di kolom 0, isian di kolom 1. Judul bagian memakai kedua kolom. |
| Jenis anggota | jenisPanel | FlowLayout rata kiri. Tiga radio button berada dalam satu ButtonGroup. |
| Tombol | tombolPanel | FlowLayout rata kanan, di South jendela |

![Sketsa tangan Form Anggota Perpustakaan dengan bagian Data Anggota, Kontak, dan Persetujuan](bukti/sketsa-anggota.jpeg)

## Hasil saat dijalankan

| Ukuran awal | Setelah jendela dilebarkan |
|---|---|
| ![Form awal](bukti/anggota-awal.png) | ![Form lebar](bukti/anggota-lebar.png) |

## Eksperimen Praktikum 2

Percobaan dilakukan pada komponen yang sedang berjalan. Versi awal galeri tetap sesuai tabel modul.

1. **FlowLayout.** Setelah alignment menjadi CENTER, setiap baris tombol berada di tengah. Saat lebar berkurang, tombol yang tidak muat pindah ke baris berikutnya, yang juga diratakan ke tengah. Kode ekuivalennya adalah `flowPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 8, 8));`.
2. **GridLayout.** Dengan Rows 0 dan Columns 2, sembilan tombol membentuk lima baris. Empat baris pertama berisi dua tombol per baris, baris terakhir hanya berisi tombol 9.
3. **BoxLayout.** Dengan maximumSize berlebar 32767 dan tinggi sesuai preferredSize, tombol dapat memenuhi lebar panel. Dalam pengujian, tombol pertama mencapai lebar 342 piksel. Vertical Strut 8 piksel di antara tombol memberi jarak vertikal tanpa menambah tinggi tombol.

## Eksperimen Praktikum 4

1. **Weight X namaField menjadi 0.0.** Pada form ini, lebar namaField tetap bertambah dari 254 menjadi 474 piksel ketika jendela dilebarkan 220 piksel. GridBagLayout membagi ruang berdasarkan bobot kolom. Isian lain pada kolom yang sama masih memiliki Weight X 1.0, dan namaField masih memakai Fill Horizontal.
2. **formPanel di Center.** Panel mendapat seluruh tinggi isiPanel. Karena semua baris memiliki Weight Y 0, kisi berada di tengah secara vertikal. Pada pengujian, judul bagian pertama berada 58 piksel dari atas formPanel. Pada posisi North, baris tetap dekat header saat jendela ditinggikan.
3. **Tanpa ukuran minimum.** Ketika jendela diperkecil menjadi 210 × 170, tinggi isiPanel tinggal 21 piksel untuk isi dengan tinggi pilihan 318 piksel. Bagian tengah kehilangan ruang dan baris isian terpotong. Header dan deretan tombol masih mengambil tinggi pilihannya. Urutan pemotongan bergantung pada arah jendela diperkecil.

## Praktikum 5 · Perbandingan dengan FormPendaftaran P03

FormPendaftaran P03 dijalankan kembali dan ukuran jendelanya diubah. Kode hasil Free Design memakai GroupLayout dengan kelompok horizontal dan vertikal. Pada FormBiodata P04, posisi header dan tombol dapat dibaca dari North dan South. Hubungan label dengan isian ditentukan oleh gridx, gridy, fill, dan weightx. Untuk menambah baris baru pada P04, tentukan baris kedua komponen dan pertahankan bobot kolom isian.

## Refleksi

1. Posisi piksel tetap pada Null Layout dan Absolute Layout sulit menyesuaikan ukuran jendela, teks, dan skala tampilan. Komponen bisa terpotong atau meninggalkan ruang kosong.
2. FlowLayout mempertahankan ukuran pilihan tombol; saat jendela melebar, lebih banyak tombol muat dalam satu baris. GridLayout membagi ruang menjadi sel sama besar sehingga tombol ikut melebar.
3. Weight X menentukan pembagian ruang horizontal tambahan antar kolom. Fill Horizontal mengizinkan komponen memenuhi lebar sel yang diperolehnya.
4. isiPanel menerima ruang tengah, sedangkan formPanel di North menggunakan tinggi pilihannya. Saat jendela ditinggikan, ruang kosong muncul di bawah formulir.
5. Keselarasan terlihat pada label yang rata kiri dan isian yang dimulai pada kolom yang sama. Kedekatan terlihat pada pengelompokan Data Anggota, Kontak dan Persetujuan dengan jarak atas sebelum judul berikutnya.

## Penilaian teman dan kelengkapan pengumpulan

- Saran dari teman: tambahkan ringkasan tata tertib yang bisa dibuka dari tulisan “Setuju dengan tata tertib perpustakaan”.
- [Tangkapan layar tab Design dan Navigator](bukti/anggota-design.png)

## Deklarasi AI
Saya menggunakan ChatGPT untuk membantu saya menyusun README.md dan meminta saran mengenai penilaian terhadap project ini.
