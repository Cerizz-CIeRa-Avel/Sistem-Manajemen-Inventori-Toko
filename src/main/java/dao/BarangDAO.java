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
import model.Barang;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BarangDAO {
    
    private Connection conn;

    public BarangDAO() {
        conn = KoneksiDatabase.getKoneksi();
    }

    public boolean insert(Barang barang) {
        String sql = "INSERT INTO barang (kode_barang, nama_barang, harga_beli, harga_jual, stok) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, barang.getKodeBarang());
            pstmt.setString(2, barang.getNamaBarang());
            pstmt.setDouble(3, barang.getHargaBeli());
            pstmt.setDouble(4, barang.getHargaJual());
            pstmt.setInt(5, barang.getStok());
            
            int rowsInserted = pstmt.executeUpdate();
            return rowsInserted > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean update(Barang barang) {
        String sql = "UPDATE barang SET kode_barang=?, nama_barang=?, harga_beli=?, harga_jual=?, stok=? WHERE id=?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, barang.getKodeBarang());
            pstmt.setString(2, barang.getNamaBarang());
            pstmt.setDouble(3, barang.getHargaBeli());
            pstmt.setDouble(4, barang.getHargaJual());
            pstmt.setInt(5, barang.getStok());
            pstmt.setInt(6, barang.getId());
            
            int rowsUpdated = pstmt.executeUpdate();
            return rowsUpdated > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean delete(int id) {
        String sql = "DELETE FROM barang WHERE id=?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            int rowsDeleted = pstmt.executeUpdate();
            return rowsDeleted > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Barang> findAll() {
        List<Barang> listBarang = new ArrayList<>();
        String sql = "SELECT * FROM barang";
        
        try (PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            
            while (rs.next()) {
                Barang b = new Barang(
                    rs.getInt("id"),
                    rs.getString("kode_barang"),
                    rs.getString("nama_barang"),
                    rs.getDouble("harga_beli"),
                    rs.getDouble("harga_jual"),
                    rs.getInt("stok")
                );
                listBarang.add(b);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return listBarang;
    }

    public Barang findById(int id) {
        String sql = "SELECT * FROM barang WHERE id=?";
        Barang barang = null;
        
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    barang = new Barang(
                        rs.getInt("id"),
                        rs.getString("kode_barang"),
                        rs.getString("nama_barang"),
                        rs.getDouble("harga_beli"),
                        rs.getDouble("harga_jual"),
                        rs.getInt("stok")
                    );
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return barang;
    }
    
    public List<Barang> search(String keyword) {
    List<Barang> list = new ArrayList<>();
    String sql = "SELECT * FROM barang WHERE nama_barang LIKE ? OR kode_barang LIKE ?";
    try (PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setString(1, "%" + keyword + "%");
        ps.setString(2, "%" + keyword + "%");
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            list.add(new Barang(rs.getInt("id"), rs.getString("kode_barang"), 
                       rs.getString("nama_barang"), rs.getDouble("harga_beli"), 
                       rs.getDouble("harga_jual"), rs.getInt("stok")));
        }
    } catch (SQLException e) { e.printStackTrace(); }
    return list;
}
}
