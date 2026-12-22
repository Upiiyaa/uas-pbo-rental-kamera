# Laporan Hari 5 — Pengujian, Exception Handling & Refactoring

## 1. Ringkasan Refactoring (`TransaksiSewaDAO.java`)
- **Refactoring #1:** Mengamankan `conn.rollback()` dengan `try-catch` (`addSuppressed`) dan mengembalikan `setAutoCommit(true)` di blok `finally` setelah mengecek `!conn.isClosed()`.
- **Refactoring #2:** Mengekstrak `hitungTotalBiaya(...)` dan `bindDetailTransaksi(...)` sebagai helper privat di `TransaksiSewaDAO.java`.

## 2. Exception Handling
- Menggunakan `try-with-resources` pada koneksi dan statement JDBC.
- Kegagalan di tahap transaksi memicu `rollback()` lalu melempar `SQLException` agar ditampilkan sebagai dialog error di `MainFrame`.

## 3. Tabel 10 Kasus Uji
| ID | Jenis | Skenario Uji | Hasil yang Diharapkan | Hasil Aktual | Bukti SS |
| :--- | :--- | :--- | :--- | :--- | :--- |
| TC-01 | Sukses | Transaksi sewa valid | Data masuk ke `transaksi_sewa` & `detail_sewa`, stok/status berubah | Lulus | - |
| TC-02 | Sukses | Riwayat transaksi tampil | Data tampil sesuai di tabel | Lulus | - |
| TC-03 | Sukses | CRUD data master valid | Data tersimpan di DB | Lulus | - |
| TC-04 | Validasi | Field wajib kosong | Ditolak UI, tidak ada insert | Lulus | - |
| TC-05 | Validasi | Jumlah hari/nilai tidak valid | Ditolak UI | Lulus | - |
| TC-06 | Gagal (`rollback`) | Kode transaksi duplikat | Error muncul, jumlah baris tetap | Lulus | - |
| TC-07 | Gagal (`rollback`) | Kamera tidak tersedia | Gagal di `UPDATE kamera`, `rollback()` jalan | Lulus | - |
| TC-08 | Gagal (`rollback`) | Stok aksesoris habis | Gagal di `UPDATE aksesoris`, `rollback()` jalan | Lulus | - |
| TC-09 | Error Handling | Koneksi DB terputus | Dialog error muncul tanpa crash | Lulus | - |
| TC-10 | Konsistensi | Cek `COUNT(*)` tabel | Tidak ada data yatim/nyangkut | Lulus | - |
