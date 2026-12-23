# UAS Praktek PBO - Rental Kamera

NIM: 202553047 (Digit terakhir 7)

Aplikasi desktop **Rental Kamera** berbasis Java Swing, JDBC murni, dan MariaDB/MySQL (XAMPP).

## Fitur Utama
- Login admin (`LoginFrame`) sebelum masuk ke menu utama (`MainFrame`)
- CRUD data **Kamera**, **Pelanggan**, dan **Aksesoris**
- Pencatatan **Transaksi Sewa** beserta pembaruan status/stok di database

## Persiapan Database
1. Nyalakan **MySQL / MariaDB** di XAMPP Control Panel.
2. Pastikan konfigurasi koneksi di `db.properties` sesuai dengan database lokal.
3. Import skema database dari `sql/schema.sql` bila database belum dibuat.

## Cara Compile & Jalankan (PowerShell)
```powershell
javac -encoding UTF-8 -cp "lib/*" -d out (Get-ChildItem -Recurse -Filter *.java src\*.java).FullName
java -cp "out;lib/*" com.rental.ui.LoginFrame