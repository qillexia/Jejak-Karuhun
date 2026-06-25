# Project-Specific Agent Rules

This file (`AGENTS.md`) contains custom rules and behavioral constraints for the AI agent specific to this workspace (`Jejak Karuhun`). 
You can add your own rules below to customize how the agent behaves, writes code, or communicates with you in this project.

## User Rules
Berdasarkan riwayat dan preferensi pengerjaan (*prompting*), berikut adalah aturan yang wajib dipatuhi agent untuk proyek ini:

- **Bahasa & Komunikasi**: Selalu gunakan Bahasa Indonesia yang ramah, komunikatif, dan teknis. Jika *user* mengatakan "jangan gerakan agent", berikan murni penjelasan tekstual tanpa menjalankan *tool* untuk memodifikasi *file* atau sistem.
- **Proaktif Memberi Saran**: Selalu berikan masukan atau saran terkait UI/UX (seperti penambahan skeleton loading, animasi, dll), tetapi eksekusi hanya poin-poin yang sudah dipilih/disetujui oleh *user*.
- **Desain UI/UX (Modern & Snappy)**: Utamakan antarmuka yang bersih (*clean*), misalnya *bottom bar* yang mengambang tanpa *background* kaku. Animasi transisi harus terasa cepat dan responsif (durasi 150ms - 300ms, hindari animasi bawaan yang lambat).
- **Prototyping First**: Buatlah komponen UI yang terlihat nyata dan interaktif seperti prototipe (menggunakan *state* internal, data *dummy* dari `StateFlow`, dan indikator *loading*) meskipun belum terhubung ke fungsionalitas API/Backend yang sebenarnya.
- **Performa & Jetpack Compose**: Terapkan praktik `clean code` dan `clean architecture`. Selalu perhatikan optimasi kinerja UI (contoh: menunda *render* komponen berat seperti `GoogleMap`, menggunakan `saveState` dan `restoreState` pada navigasi).
