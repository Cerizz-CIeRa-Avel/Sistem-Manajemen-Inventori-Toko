/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

/**
 *
 * @author User
 */
import dao.BarangDAO;
import model.Barang;
import view.FormBarang;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.SwingWorker;

public class BarangController {
    
    private FormBarang view;
    private BarangDAO barangDAO;
    private DefaultTableModel tableModel;

    public BarangController(FormBarang view) {
        this.view = view;
        this.barangDAO = new BarangDAO(); // Inisialisasi DAO
        inisialisasiTabel();
        tampilData(); // Load data saat aplikasi dibuka
    }

    private void inisialisasiTabel() {
        String[] header = {"ID", "Kode", "Nama Barang", "Harga Beli", "Harga Jual", "Stok"};
        tableModel = new DefaultTableModel(null, header);
        view.getTabelBarang().setModel(tableModel);
    }

    public void tampilData() {
        tableModel.setRowCount(0);
        List<Barang> list = barangDAO.findAll(); // Mengambil data dari Database
        for (Barang b : list) {
            Object[] baris = {
                b.getId(), b.getKodeBarang(), b.getNamaBarang(), 
                b.getHargaBeli(), b.getHargaJual(), b.getStok()
            };
            tableModel.addRow(baris);
        }
    }

    public void bersihkanForm() {
        view.getTxtKode().setText("");
        view.getTxtNama().setText("");
        view.getTxtHargaBeli().setText("");
        view.getTxtHargaJual().setText("");
        view.getTxtStok().setText("");
        view.getTxtKode().requestFocus();
    }

    public void simpan() {
        try {
            Barang b = new Barang(0, 
                view.getTxtKode().getText(),
                view.getTxtNama().getText(),
                Double.parseDouble(view.getTxtHargaBeli().getText()),
                Double.parseDouble(view.getTxtHargaJual().getText()),
                Integer.parseInt(view.getTxtStok().getText())
            );

            if (barangDAO.insert(b)) {
                JOptionPane.showMessageDialog(view, "Data berhasil disimpan!");
                bersihkanForm();
                tampilData();
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(view, "Input angka tidak valid!");
        }
    }

    public void ubah() {
        int baris = view.getTabelBarang().getSelectedRow();
        if (baris == -1) return;

        try {
            int id = (int) tableModel.getValueAt(baris, 0);
            Barang b = new Barang(id, 
                view.getTxtKode().getText(),
                view.getTxtNama().getText(),
                Double.parseDouble(view.getTxtHargaBeli().getText()),
                Double.parseDouble(view.getTxtHargaJual().getText()),
                Integer.parseInt(view.getTxtStok().getText())
            );

            if (barangDAO.update(b)) {
                JOptionPane.showMessageDialog(view, "Data berhasil diubah!");
                bersihkanForm();
                tampilData();
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(view, "Input angka tidak valid!");
        }
    }

    public void hapus() {
        int baris = view.getTabelBarang().getSelectedRow();
        if (baris == -1) return;

        int id = (int) tableModel.getValueAt(baris, 0);
        if (barangDAO.delete(id)) {
            JOptionPane.showMessageDialog(view, "Data berhasil dihapus!");
            bersihkanForm();
            tampilData();
        }
    }

    public void isiFieldDariTabel() {
        int baris = view.getTabelBarang().getSelectedRow();
        if (baris != -1) {
            view.getTxtKode().setText(tableModel.getValueAt(baris, 1).toString());
            view.getTxtNama().setText(tableModel.getValueAt(baris, 2).toString());
            view.getTxtHargaBeli().setText(tableModel.getValueAt(baris, 3).toString());
            view.getTxtHargaJual().setText(tableModel.getValueAt(baris, 4).toString());
            view.getTxtStok().setText(tableModel.getValueAt(baris, 5).toString());
        }
    }
    
    public void cari() {
    String kataKunci = view.getTxtCari().getText();
    tableModel.setRowCount(0);
    List<Barang> list = barangDAO.search(kataKunci);
    for (Barang b : list) {
        tableModel.addRow(new Object[]{
            b.getId(), b.getKodeBarang(), b.getNamaBarang(), 
            b.getHargaBeli(), b.getHargaJual(), b.getStok()
        });
        }
    }
    
    public void refreshData() {
    view.getProgressBar().setVisible(true);

    SwingWorker<List<Barang>, Void> worker = new SwingWorker<>() {
        protected List<Barang> doInBackground() throws Exception {
            return barangDAO.findAll(); 
        }

        protected void done() {
            try {
                List<Barang> data = get();
                tableModel.setRowCount(0);
                for (Barang b : data) {
                    tableModel.addRow(new Object[]{b.getId(), b.getNamaBarang(), b.getStok()});
                }
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                view.getProgressBar().setVisible(false);
            }
        }
    };
    worker.execute();
}
}