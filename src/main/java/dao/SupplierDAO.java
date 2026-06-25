/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

/**
 *
 * @author User
 */
import config.KoneksiDatabase;
import model.Supplier;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SupplierDAO {
    private Connection conn = KoneksiDatabase.getKoneksi();

    public boolean insert(Supplier s) {
        String sql = "INSERT INTO supplier (nama_supplier, alamat, telepon) VALUES (?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, s.getNamaSupplier());
            ps.setString(2, s.getAlamat());
            ps.setString(3, s.getTelepon());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    public boolean update(Supplier s) {
        String sql = "UPDATE supplier SET nama_supplier=?, alamat=?, telepon=? WHERE id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, s.getNamaSupplier());
            ps.setString(2, s.getAlamat());
            ps.setString(3, s.getTelepon());
            ps.setInt(4, s.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    public boolean delete(int id) {
        String sql = "DELETE FROM supplier WHERE id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    public List<Supplier> findAll() {
        List<Supplier> list = new ArrayList<>();
        String sql = "SELECT * FROM supplier";
        try (Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Supplier(rs.getInt("id"), rs.getString("nama_supplier"), 
                         rs.getString("alamat"), rs.getString("telepon")));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public Supplier findById(int id) {
        String sql = "SELECT * FROM supplier WHERE id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return new Supplier(rs.getInt("id"), rs.getString("nama_supplier"), 
                         rs.getString("alamat"), rs.getString("telepon"));
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }
}