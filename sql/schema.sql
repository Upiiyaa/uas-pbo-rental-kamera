CREATE DATABASE IF NOT EXISTS uas_pbo_rental_kamera
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE uas_pbo_rental_kamera;

SET FOREIGN_KEY_CHECKS = 0;
DROP TABLE IF EXISTS detail_sewa;
DROP TABLE IF EXISTS transaksi_sewa;
DROP TABLE IF EXISTS aksesoris;
DROP TABLE IF EXISTS kamera;
DROP TABLE IF EXISTS pelanggan;
SET FOREIGN_KEY_CHECKS = 1;

-- 1. Tabel Pelanggan
CREATE TABLE pelanggan (
  id INT AUTO_INCREMENT PRIMARY KEY,
  kode_pelanggan VARCHAR(20) NOT NULL UNIQUE,
  nama VARCHAR(100) NOT NULL,
  no_hp VARCHAR(20) NOT NULL,
  alamat TEXT NOT NULL,
  no_identitas VARCHAR(30) NOT NULL UNIQUE,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 2. Tabel Kamera
CREATE TABLE kamera (
  id INT AUTO_INCREMENT PRIMARY KEY,
  kode_unit VARCHAR(20) NOT NULL UNIQUE,
  merek_model VARCHAR(100) NOT NULL,
  kategori ENUM('DSLR', 'Mirrorless', 'ActionCam', 'Camcorder') NOT NULL,
  tarif_harian DECIMAL(12,2) NOT NULL DEFAULT 0.00,
  status ENUM('Tersedia', 'Disewa', 'Perawatan') NOT NULL DEFAULT 'Tersedia',
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 3. Tabel Aksesoris
CREATE TABLE aksesoris (
  id INT AUTO_INCREMENT PRIMARY KEY,
  kode_item VARCHAR(20) NOT NULL UNIQUE,
  nama_item VARCHAR(100) NOT NULL,
  tarif_harian DECIMAL(12,2) NOT NULL DEFAULT 0.00,
  stok INT NOT NULL DEFAULT 0,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 4. Tabel Transaksi Sewa (Header)
CREATE TABLE transaksi_sewa (
  id INT AUTO_INCREMENT PRIMARY KEY,
  kode_transaksi VARCHAR(25) NOT NULL UNIQUE,
  pelanggan_id INT NOT NULL,
  tgl_sewa DATE NOT NULL,
  tgl_jatuh_tempo DATE NOT NULL,
  tgl_kembali DATE NULL,
  status_transaksi ENUM('Aktif', 'Selesai', 'Terlambat', 'Dibatalkan') NOT NULL DEFAULT 'Aktif',
  total_biaya DECIMAL(12,2) NOT NULL DEFAULT 0.00,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  CONSTRAINT fk_transaksi_pelanggan
    FOREIGN KEY (pelanggan_id) REFERENCES pelanggan(id)
    ON UPDATE CASCADE ON DELETE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 5. Tabel Detail Sewa (Item Kamera/Aksesoris & Denda)
CREATE TABLE detail_sewa (
  id INT AUTO_INCREMENT PRIMARY KEY,
  transaksi_id INT NOT NULL,
  kamera_id INT NOT NULL,
  aksesoris_id INT NULL,
  jumlah_hari INT NOT NULL DEFAULT 1,
  subtotal DECIMAL(12,2) NOT NULL DEFAULT 0.00,
  denda DECIMAL(12,2) NOT NULL DEFAULT 0.00,
  CONSTRAINT fk_detail_transaksi
    FOREIGN KEY (transaksi_id) REFERENCES transaksi_sewa(id)
    ON UPDATE CASCADE ON DELETE CASCADE,
  CONSTRAINT fk_detail_kamera
    FOREIGN KEY (kamera_id) REFERENCES kamera(id)
    ON UPDATE CASCADE ON DELETE RESTRICT,
  CONSTRAINT fk_detail_aksesoris
    FOREIGN KEY (aksesoris_id) REFERENCES aksesoris(id)
    ON UPDATE CASCADE ON DELETE SET NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Data Contoh Awal
INSERT INTO pelanggan (kode_pelanggan, nama, no_hp, alamat, no_identitas) VALUES
('PLG-001', 'Sonya Putri', '081234567890', 'Kudus, Jawa Tengah', '3319010000000001'),
('PLG-002', 'Raka Pratama', '085678901234', 'Semarang, Jawa Tengah', '3374010000000002');

INSERT INTO kamera (kode_unit, merek_model, kategori, tarif_harian, status) VALUES
('CAM-01', 'Sony A7 III', 'Mirrorless', 180000.00, 'Disewa'),
('CAM-02', 'Canon EOS 90D', 'DSLR', 130000.00, 'Tersedia'),
('CAM-03', 'DJI Osmo Action 4', 'ActionCam', 85000.00, 'Tersedia');

INSERT INTO aksesoris (kode_item, nama_item, tarif_harian, stok) VALUES
('ACC-01', 'Lensa Sony 24-70mm f/2.8', 75000.00, 3),
('ACC-02', 'Tripod Carbon Fiber', 25000.00, 5),
('ACC-03', 'SD Card 128GB V60', 20000.00, 8);

INSERT INTO transaksi_sewa (kode_transaksi, pelanggan_id, tgl_sewa, tgl_jatuh_tempo, tgl_kembali, status_transaksi, total_biaya) VALUES
('TRX-20261219-01', 1, '2026-12-18', '2026-12-20', NULL, 'Aktif', 510000.00);

INSERT INTO detail_sewa (transaksi_id, kamera_id, aksesoris_id, jumlah_hari, subtotal, denda) VALUES
(1, 1, 1, 2, 510000.00, 0.00);