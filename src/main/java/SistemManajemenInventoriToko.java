/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author User
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import model.Barang;

public class SistemManajemenInventoriToko {
    public static void main(String[] args) {
        List<Barang> listBarang = new ArrayList<>();

        listBarang.add(new Barang(1, "BRG001", "Laptop ASUS", 5000000, 6000000, 10));
        listBarang.add(new Barang(2, "BRG002", "Mouse Logitech", 100000, 150000, 50));
        listBarang.add(new Barang(3, "BRG003", "Keyboard Mechanical", 350000, 500000, 15));

        System.out.println("--- Data Awal ---");
        listBarang.forEach(System.out::println);

        listBarang.remove(1); 
        System.out.println("\n--- Setelah Dihapus ---");
        listBarang.forEach(System.out::println);

        String kataKunci = "Laptop";
        System.out.println("\n--- Hasil Pencarian: " + kataKunci + " ---");
        for (Barang b : listBarang) {
            if (b.getNamaBarang().toLowerCase().contains(kataKunci.toLowerCase())) {
                System.out.println(b);
            }
        }

        Collections.sort(listBarang, Comparator.comparingDouble(Barang::getHargaJual));
        
        System.out.println("\n--- Setelah Diurutkan Berdasarkan Harga Jual ---");
        listBarang.forEach(System.out::println);
    }
}
