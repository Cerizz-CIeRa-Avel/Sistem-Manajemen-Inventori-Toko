/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

public class BarangService {
    public double hitungNilaiStok(int stok, double hargaBeli) {
        if (stok < 0 || hargaBeli < 0) throw new IllegalArgumentException("Input tidak valid");
        return stok * hargaBeli;
    }
}
