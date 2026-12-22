package com.rental.dao;

import com.rental.config.DatabaseConfig;
import com.rental.model.DetailSewa;
import com.rental.model.TransaksiSewa;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class TransaksiSewaDAO {

    public List<String[]> findRiwayat() throws SQLException {
        String sql = """
            SELECT t.id, t.kode_transaksi, p.nama AS nama_pelanggan,
                   t.tgl_sewa, t.tgl_jatuh_tempo, t.status_transaksi, t.total_biaya
            FROM transaksi_sewa t
            JOIN pelanggan p ON p.id = t.pelanggan_id
            ORDER BY t.id DESC
            """;
        List<String[]> rows = new ArrayList<>();
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                rows.add(new String[]{
                    String.valueOf(rs.getInt("id")),
                    rs.getString("kode_transaksi"),
                    rs.getString("nama_pelanggan"),
                    String.valueOf(rs.getDate("tgl_sewa")),
                    String.valueOf(rs.getDate("tgl_jatuh_tempo")),
                    rs.getString("status_transaksi"),
                    rs.getBigDecimal("total_biaya").toPlainString()
                });
            }
        }
        return rows;
    }

    public int buatTransaksi(TransaksiSewa trx, DetailSewa detail) throws SQLException {
        String sqlTrx = """
            INSERT INTO transaksi_sewa
                (kode_transaksi, pelanggan_id, tgl_sewa, tgl_jatuh_tempo, tgl_kembali, status_transaksi, total_biaya)
            VALUES (?, ?, ?, ?, NULL, 'Aktif', ?)
            """;
        String sqlDetail = """
            INSERT INTO detail_sewa
                (transaksi_id, kamera_id, aksesoris_id, jumlah_hari, subtotal, denda)
            VALUES (?, ?, ?, ?, ?, 0)
            """;
        String sqlUpdateKamera = "UPDATE kamera SET status = 'Disewa' WHERE id = ? AND status = 'Tersedia'";
        String sqlUpdateAks = "UPDATE aksesoris SET stok = stok - 1 WHERE id = ? AND stok > 0";

        try (Connection conn = DatabaseConfig.getConnection()) {
            conn.setAutoCommit(false);
            try {
                BigDecimal total = hitungTotalBiaya(trx, detail);

                int trxId;
                try (PreparedStatement psTrx = conn.prepareStatement(sqlTrx, Statement.RETURN_GENERATED_KEYS)) {
                    psTrx.setString(1, trx.getKodeTransaksi());
                    psTrx.setInt(2, trx.getPelangganId());
                    psTrx.setDate(3, Date.valueOf(trx.getTglSewa()));
                    psTrx.setDate(4, Date.valueOf(trx.getTglJatuhTempo()));
                    psTrx.setBigDecimal(5, total);
                    psTrx.executeUpdate();

                    try (ResultSet keys = psTrx.getGeneratedKeys()) {
                        if (!keys.next()) {
                            throw new SQLException("Gagal mengambil ID transaksi baru.");
                        }
                        trxId = keys.getInt(1);
                    }
                }

                try (PreparedStatement psKam = conn.prepareStatement(sqlUpdateKamera)) {
                    psKam.setInt(1, detail.getKameraId());
                    if (psKam.executeUpdate() == 0) {
                        throw new SQLException("Kamera tidak tersedia atau sudah disewa.");
                    }
                }

                if (detail.getAksesorisId() != null) {
                    try (PreparedStatement psAks = conn.prepareStatement(sqlUpdateAks)) {
                        psAks.setInt(1, detail.getAksesorisId());
                        if (psAks.executeUpdate() == 0) {
                            throw new SQLException("Stok aksesoris habis.");
                        }
                    }
                }

                try (PreparedStatement psDet = conn.prepareStatement(sqlDetail)) {
                    bindDetailTransaksi(psDet, trxId, detail, total);
                    psDet.executeUpdate();
                }

                conn.commit();
                return trxId;
            } catch (Exception ex) {
                try {
                    if (!conn.isClosed()) {
                        conn.rollback();
                    }
                } catch (SQLException rollbackEx) {
                    ex.addSuppressed(rollbackEx);
                }
                if (ex instanceof SQLException sqlEx) {
                    throw sqlEx;
                }
                throw new SQLException("Transaksi dibatalkan: " + ex.getMessage(), ex);
            } finally {
                try {
                    if (!conn.isClosed()) {
                        conn.setAutoCommit(true);
                    }
                } catch (SQLException ignored) {
                    // Biarkan koneksi ditutup oleh try-with-resources
                }
            }
        }
    }

    private BigDecimal hitungTotalBiaya(TransaksiSewa trx, DetailSewa detail) {
        BigDecimal total = detail.getSubtotal() != null ? detail.getSubtotal() : BigDecimal.ZERO;
        trx.setTotalBiaya(total);
        return total;
    }

    private void bindDetailTransaksi(PreparedStatement psDet, int trxId, DetailSewa detail, BigDecimal total)
            throws SQLException {
        psDet.setInt(1, trxId);
        psDet.setInt(2, detail.getKameraId());
        if (detail.getAksesorisId() != null) {
            psDet.setInt(3, detail.getAksesorisId());
        } else {
            psDet.setNull(3, Types.INTEGER);
        }
        psDet.setInt(4, detail.getJumlahHari());
        psDet.setBigDecimal(5, total);
    }
}