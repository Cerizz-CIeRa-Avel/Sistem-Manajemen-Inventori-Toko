/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import dao.SupplierDAO;
import model.Supplier;
import view.FormSupplier; 
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class SupplierController {
    
    private FormSupplier view;
    private SupplierDAO supplierDAO;
    private DefaultTableModel tableModel;

    public SupplierController(FormSupplier view) {
        this.view = view;
        this.supplierDAO = new SupplierDAO();
        inisialisasiTabel();
        tampilData();
    }

    private void inisialisasiTabel() {
        String[] header = {"ID", "Nama Supplier", "Alamat", "Telepon"};
        tableModel = new DefaultTableModel(null, header);
        view.getTabelSupplier().setModel(tableModel);
    }

    public void tampilData() {
        tableModel.setRowCount(0);
        List<Supplier> list = supplierDAO.findAll();
        for (Supplier s : list) {
            Object[] baris = {
                s.getId(), 
                s.getNamaSupplier(), 
                s.getAlamat(), 
                s.getTelepon()
            };
            tableModel.addRow(baris);
        }
    }

    public void bersihkanForm() {
        view.getTxtNama().setText("");
        view.getTxtAlamat().setText("");
        view.getTxtTelepon().setText("");
        view.getTxtNama().requestFocus();
    }

    public void simpan() {
        String nama = view.getTxtNama().getText();
        String alamat = view.getTxtAlamat().getText();
        String telp = view.getTxtTelepon().getText();

        if (nama.isEmpty() || alamat.isEmpty() || telp.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Semua kolom wajib diisi!");
            return;
        }

        Supplier s = new Supplier(0, nama, alamat, telp);
        if (supplierDAO.insert(s)) {
            JOptionPane.showMessageDialog(view, "Data supplier berhasil disimpan!");
            bersihkanForm();
            tampilData();
        }
    }

    public void ubah() {
        int baris = view.getTabelSupplier().getSelectedRow();
        if (baris == -1) {
            JOptionPane.showMessageDialog(view, "Pilih data yang ingin diubah!");
            return;
        }

        int id = (int) tableModel.getValueAt(baris, 0);
        Supplier s = new Supplier(id, 
            view.getTxtNama().getText(),
            view.getTxtAlamat().getText(),
            view.getTxtTelepon().getText()
        );

        if (supplierDAO.update(s)) {
            JOptionPane.showMessageDialog(view, "Data berhasil diubah!");
            bersihkanForm();
            tampilData();
        }
    }

    public void hapus() {
        int baris = view.getTabelSupplier().getSelectedRow();
        if (baris == -1) return;

        int id = (int) tableModel.getValueAt(baris, 0);
        int konfirmasi = JOptionPane.showConfirmDialog(view, "Hapus data ini?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        
        if (konfirmasi == JOptionPane.YES_OPTION) {
            if (supplierDAO.delete(id)) {
                JOptionPane.showMessageDialog(view, "Data berhasil dihapus!");
                bersihkanForm();
                tampilData();
            }
        }
    }

    public void isiFieldDariTabel() {
        int baris = view.getTabelSupplier().getSelectedRow();
        if (baris != -1) {
            view.getTxtNama().setText(tableModel.getValueAt(baris, 1).toString());
            view.getTxtAlamat().setText(tableModel.getValueAt(baris, 2).toString());
            view.getTxtTelepon().setText(tableModel.getValueAt(baris, 3).toString());
        }
    }
}