# 🍔 Aplikasi Pesan Makanan (Android)

Aplikasi Android pemesanan makanan: dari onboarding, login, pilih menu, keranjang, sampai konfirmasi pesanan. Proyek UTS.

![Kotlin](https://img.shields.io/badge/Kotlin-7F52FF?logo=kotlin&logoColor=white) ![Android](https://img.shields.io/badge/Android-34A853?logo=android&logoColor=white)

## ✨ Alur & Fitur

| Layar | Fungsi |
|---|---|
| Splash & Onboarding | Perkenalan aplikasi untuk pengguna baru |
| Register & Login | Akun disimpan lokal dengan `SharedPreferences` |
| Home | Menampung tab Menu, Order, dan Profile (fragment) |
| Menu Makanan | Daftar makanan dengan `RecyclerView` + adapter |
| Order | Ringkasan keranjang dan total harga (`CartManager`) |
| Alamat Pengiriman | Input alamat sebelum pesanan dikonfirmasi |
| Success | Konfirmasi pesanan berhasil |
| Profile | Halaman profil pengguna |

## 🧱 Struktur Kode

```
app/src/main/java/
├── SplashActivity.kt, OnboardingActivity.kt
├── LoginActivity.kt, RegisterActivity.kt
├── HomeScreenActivity.kt          # host fragment
├── MakananFragment.kt, MakananAdapter.kt, Makanan.kt
├── OrderFragment.kt, CartManager.kt
├── AlamatPengirimanActivity.kt, SuccessActivity.kt
└── ProfileFragment.kt
```

## 🚀 Menjalankan

Buka folder ini di **Android Studio**, tunggu Gradle sync, lalu Run ke emulator/perangkat (minSdk 26).

## 👤 Author

**Syafiq Albari** · [GitHub](https://github.com/disyyy) · [LinkedIn](https://www.linkedin.com/in/syafiqalbariii99/)
