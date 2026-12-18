package com.rental.dao;

import com.rental.config.DatabaseConfig;
import com.rental.model.Kamera;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class KameraDAO {

    public List<Kamera> findAll() throws SQLException {
        String sql = "SELECT id, kode_unit, merek_model, kategori, tarif_harian, status FROM kamera ORDER BY id DESC";
        List<Kamera> list = new ArrayList<>();

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Kamera k = new Kamera(
                    rs.getInt("id"),
                    rs.getString("kode_unit"),
                    rs.getString("merek_model"),
                    rs.getString("kategori"),
                    rs.getBigDecimal("tarif_harian"),
                    rs.getString("status")
                );
                list.add(k);
            }
        }
        return list;
    }

    public boolean insert(Kamera kamera) throws SQLException {
        String sql = "INSERT INTO kamera (kode_unit, merek_model, kategori, tarif_harian, status) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, kamera.getKodeUnit());
            ps.setString(2, kamera.getMerekModel());
            ps.setString(3, kamera.getKategori());
            ps.setBigDecimal(4, kamera.getTarifHarian());
            ps.setString(5, kamera.getStatus());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean deleteById(int id) throws SQLException {
        String sql = "DELETE FROM kamera WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }
}