# Indoventure

Aplikasi Android untuk menjelajahi destinasi wisata Indonesia: situs budaya, cagar alam, pantai, wisata religi, belanja, olahraga, dan lainnya. Dibangun dengan Kotlin dan Jetpack Compose (Material 3).

> Proyek tim, dikerjakan bersama oleh [Sassan20](https://github.com/Sassan20) dan [Jiiooo](https://github.com/Jiiooo).

<p>
  <img src="docs/screenshots/welcome.png" width="180" alt="Layar sambutan">
  <img src="docs/screenshots/home.png" width="180" alt="Beranda dengan kategori">
  <img src="docs/screenshots/detail.png" width="180" alt="Detail destinasi">
  <img src="docs/screenshots/category.png" width="180" alt="Daftar per kategori">
  <img src="docs/screenshots/home-dark.png" width="180" alt="Beranda tema gelap">
</p>

## Fitur

- Beranda dengan situs budaya pilihan dan chip kategori (9 kategori).
- Daftar per kategori dengan keadaan kosong bila belum ada data.
- Detail destinasi: galeri foto, deskripsi, tab lokasi (Google Maps) dan ulasan.
- Favorit (disimpan di memori selama aplikasi berjalan).
- Formulir tambah destinasi dengan pemilih foto dan validasi.
- Akun: profil, edit profil, keluar.
- Asisten wisata (widget IBM Watson di WebView).
- Tema terang dan gelap, edge-to-edge, dan target sentuh minimal 48dp dengan deskripsi aksesibilitas.

## Tech stack

Kotlin 2.2, Jetpack Compose + Material 3, Navigation Compose, Coil, Maps Compose, Google Play Services Location, Gradle (Kotlin DSL) dengan version catalog, AGP 8.13. `minSdk` 24, `compileSdk`/`targetSdk` 36.

## Menjalankan

1. Buka proyek di Android Studio (versi terbaru) atau pakai JDK 17+ untuk Gradle.
2. (Opsional) Pasang kunci Google Maps agar tab **Lokasi** menampilkan peta. Tambahkan ke `local.properties` di root proyek (file ini sudah di-`.gitignore`):

   ```properties
   MAPS_API_KEY=isi_kunci_anda
   ```

   Buat kunci di [Google Cloud Console](https://console.cloud.google.com/google/maps-apis) (Maps SDK for Android) dan batasi ke package `com.indoventure.indoventure`. Tanpa kunci aplikasi tetap berjalan; tab Lokasi menampilkan tombol untuk membuka lokasi di aplikasi peta lain.
3. Bangun dan pasang:

   ```bash
   ./gradlew installDebug
   ```

### Firebase

`app/google-services.json` tidak disimpan di repositori. Plugin `google-services` hanya aktif bila file itu ada, jadi build tetap berjalan tanpanya. Untuk memakai Firebase sendiri, unduh `google-services.json` dari proyek Firebase Anda dan letakkan di `app/`.

## Catatan

- Data destinasi adalah data contoh statis (`data/DestinationData.kt`); belum ada backend.
- Login dan daftar masih tampilan demo tanpa autentikasi nyata.
- Widget asisten wisata memuat skrip IBM Watson dari internet; bila layanannya sudah nonaktif, layarnya kosong.

## Lisensi

[MIT](LICENSE)
