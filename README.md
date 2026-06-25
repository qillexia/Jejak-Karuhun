# Jejak Karuhun

Aplikasi penelusuran situs sejarah dan budaya (Situs Prasejarah, Candi, Makam) yang memadukan UI interaktif Android (Jetpack Compose) dengan Backend Node.js (Express) yang tersinkronisasi ke OpenTripMap API.

## Struktur Proyek
Proyek ini berbentuk *monorepo* yang terdiri dari dua bagian utama:
1. **`jejak-karuhun-frontend/`**: Aplikasi Android native (Kotlin, Jetpack Compose, Retrofit, Google Maps API).
2. **`jejak-karuhun-backend/`**: Server API (Node.js, Express, Axios) yang mengambil data dari OpenTripMap.

## Cara Menjalankan
### Backend
1. Masuk ke folder backend: `cd jejak-karuhun-backend`
2. Instal dependensi: `npm install`
3. Buat file `.env` dan masukkan `OTM_API_KEY=kunci_anda`
4. Jalankan server: `npm start` (Berjalan di port 3000)

### Frontend
Buka folder `jejak-karuhun-frontend` menggunakan **Android Studio** dan klik *Run* (Shift + F10).
