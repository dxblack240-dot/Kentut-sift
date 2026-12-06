# KENTUT Shift Manager — Phase 1

Aplikasi Android native Kotlin + Jetpack Compose dengan database Room.

## Yang sudah ada di Phase 1
- Kerangka aplikasi dan navigasi bawah.
- Dashboard dasar.
- Database Room dengan tabel karyawan, template sif, penugasan sif, dan profil perusahaan.
- Statistik jumlah karyawan aktif dan template sif.
- Pengaturan nama perusahaan yang disimpan ke database.
- Tema gelap AMOLED.
- GitHub Actions untuk build Debug APK dan unit test.

## Belum termasuk
Fitur jadwal aktif, formulir CRUD karyawan, absensi, penjadwalan otomatis, notifikasi, laporan, impor/ekspor dokumen, backup, autentikasi multi-peran. Fitur tersebut dikerjakan pada fase selanjutnya.

## Build melalui GitHub dari HP Android
1. Ekstrak ZIP ini menggunakan ZArchiver.
2. Buat repository baru di GitHub, misalnya `kentut-shift-manager`.
3. Upload seluruh ISI folder `KENTUT_Shift_Manager_Phase1` ke root repository. Jangan mengupload folder ZIP sebagai satu file.
4. Pastikan folder `.github/workflows` ikut terunggah. Jika tidak terlihat, aktifkan tampilan file tersembunyi di file manager.
5. Buka tab **Actions** pada repository.
6. Pilih workflow **Android Debug APK** lalu tekan **Run workflow**. Workflow juga berjalan otomatis saat ada push ke branch `main`.
7. Tunggu sampai semua langkah berstatus hijau.
8. Buka hasil run, bagian **Artifacts**, lalu unduh `KENTUT-Shift-Manager-debug`.
9. Ekstrak artifact ZIP dan ambil `app-debug.apk`.
10. Pasang APK di perangkat Android 12. Jika diminta, izinkan pemasangan aplikasi dari sumber yang digunakan untuk membuka file.

## Jika build gagal
- Buka Actions > workflow run yang gagal.
- Buka langkah pertama berwarna merah.
- Salin pesan error lengkap, bukan hanya tulisan "build failed".
- Kirim pesan error tersebut untuk diperbaiki.

## Catatan kompatibilitas
Konfigurasi memakai Android Gradle Plugin 9.5.0, Gradle 9.6.0, Kotlin Compose plugin 2.4.10, Compose BOM 2026.11.01, dan compileSdk 37. GitHub Actions menyediakan JDK 17. Android 12 didukung karena minSdk 31.

Build cloud pertama perlu mengunduh Android SDK dan dependensi Maven sehingga membutuhkan waktu dan koneksi internet. APK belum dinyatakan berhasil dibangun sampai workflow selesai hijau.
