Sistem Informasi Pemesanan Makanan pada Restoran
Proyek Kelompok 1 Mata Kuliah Pemrograman Berorientasi Obyek (PBO) - UPH Medan

Anggota Kelompok 1:
- Theresia Birgita Merseli
- Katarina Ciatawi
- Zossey

Deskripsi Singkat:
Aplikasi berbasis Java (OOP) untuk sistem pemesanan makanan pada restoran yang mencakup penampilan daftar menu, pemilihan item dan jumlah pesanan, penerapan diskon, perhitungan subtotal serta total pembayaran, pencetakan struk, dan pencatatan ulasan pelanggan.

Daftar Class & Relasi (package model):
- Menu (Superclass): menyimpan kode, nama, harga, serta method getInfoMenu().
- Makanan & Minuman (Subclass dari Menu): menerapkan inheritance dan method overriding pada getInfoMenu().
- DetailPesanan: menghubungkan Menu dengan jumlah dan menghitung getSubtotal().
- Pesanan: menyimpan daftar DetailPesanan, diskon, dan menghitung hitungSubtotalPesanan() serta hitungTotalAkhir().
- Pembayaran: menghitung hitungKembalian() dan mencetak struk lewat cetakStruk().
- Ulasan: menyimpan rating dan komentar pelanggan.
- MainRestoran: menjalankan simulasi menu, pesanan, pembayaran, dan ulasan.
