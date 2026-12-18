package com.rental.dao;

import com.rental.config.DatabaseConfig;
import com.rental.model.Aksesoris;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AksesorisDAO {

    public List<Aksesoris> findAll() throws SQLException {
        String sql = "SELECT id, kode_item, nama_item, tarif_harian, stok FROM aksesoris ORDER BY id DESC";
        List<Aksesoris> list = new ArrayList<>();

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Aksesoris a = new Aksesoris();
                a.setId(rs.getInt("id"));
                a.setKodeItem(rs.getString("kode_item"));
                a.setNamaItem(rs.getString("nama_item"));
                a.setTarifHarian(rs.getBigDecimal("tarif_harian"));
                a.setStok(rs.getInt("stok"));
                list.add(a);
            }
        }
        return list;
    }

    public boolean insert(Aksesoris a) throws SQLException {
        String sql = "INSERT INTO aksesoris (kode_item, nama_item, tarif_harian, stok) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, a.getKodeItem());
            ps.setString(2, a.getNamaItem());
            ps.setBigDecimal(3, a.getTarifHarian());
            ps.setInt(4, a.getStok());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean deleteById(int id) throws SQLException {
        String sql = "DELETE FROM aksesoris WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }
}