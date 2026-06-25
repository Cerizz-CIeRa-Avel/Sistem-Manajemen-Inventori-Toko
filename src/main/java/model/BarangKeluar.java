/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author User
 */
import java.util.Date;

public class BarangKeluar {
    private int id;
    private Date tanggal;
    private int barangId;
    private int jumlah;

    public BarangKeluar(int id, Date tanggal, int barangId, int jumlah) {
        this.id = id;
        this.tanggal = tanggal;
        this.barangId = barangId;
        this.jumlah = jumlah;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Date getTanggal() {
        return tanggal;
    }

    public void setTanggal(Date tanggal) {
        this.tanggal = tanggal;
    }

    public int getBarangId() {
        return barangId;
    }

    public void setBarangId(int barangId) {
        this.barangId = barangId;
    }

    public int getJumlah() {
        return jumlah;
    }

    public void setJumlah(int jumlah) {
        this.jumlah = jumlah;
    }
    
    public String toString() {
        return "BarangKeluar{id=" + id + ", barangId=" + barangId + ", jumlah=" + jumlah + "}";
    }
}