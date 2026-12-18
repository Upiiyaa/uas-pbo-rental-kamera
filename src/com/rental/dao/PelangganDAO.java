package com.rental.dao;

import com.rental.config.DatabaseConfig;
import com.rental.model.Pelanggan;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PelangganDAO {

    public List<Pelanggan> findAll() throws SQLException {
        String sql = "SELECT id, kode_pelanggan, nama, no_hp, alamat, no_identitas FROM pelanggan ORDER BY id DESC";
        List<Pelanggan> list = new ArrayList<>();

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new Pelanggan(
                    rs.getInt("id"),
                    rs.getString("kode_pelanggan"),
                    rs.getString("nama"),
                    rs.getString("no_hp"),
                    rs.getString("alamat"),
                    rs.getString("no_identitas")
                ));
            }
        }
        return list;
    }

    public boolean insert(Pelanggan p) throws SQLException {
        String sql = "INSERT INTO pelanggan (kode_pelanggan, nama, no_hp, alamat, no_identitas) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, p.getKodePelanggan());
            ps.setString(2, p.getNama());
            ps.setString(3, p.getNoHp());
            ps.setString(4, p.getAlamat());
            ps.setString(5, p.getNoIdentitas());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean deleteById(int id) throws SQLException {
        String sql = "DELETE FROM pelanggan WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }
}