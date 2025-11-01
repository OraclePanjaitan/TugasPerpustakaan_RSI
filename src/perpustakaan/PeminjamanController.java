/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package perpustakaan;

import java.awt.Dialog;
import java.util.ArrayList;
/**
 *
 * @author tioor
 */
public class PeminjamanController {
    public static ArrayList<String> daftarPinjam = new ArrayList<>();
    public void showFormPeminjaman(){
        Perpustakaan.formPeminjaman = new FormPeminjaman();
        Perpustakaan.formPeminjaman.tampilkan();
    }
    
    public void cariBuku(String judul){
        BukuProvider bukuProvider = new BukuProvider();
        try {
            ArrayList<Buku> listBuku = bukuProvider.selectBuku(judul);
            if(listBuku.isEmpty())
            {
                DialogUI dialogUI = new DialogUI("Buku tidak terdaftar");
                dialogUI.pack();
                dialogUI.setLocationRelativeTo(null);
                dialogUI.setVisible(true);
            } 
            else {
                Perpustakaan.formPeminjaman.display(listBuku);
                
            }
        } catch(Exception ex) {
            DialogUI dialogUI = new DialogUI("Connection Error");
            dialogUI.pack();
            dialogUI.setLocationRelativeTo(null);
            dialogUI.setVisible(true);
        }
    }
    
   public void tambahBuku(String judul) {
        if (!daftarPinjam.contains(judul)) {
            daftarPinjam.add(judul);
            System.out.println("Buku \"" + judul + "\" ditambahkan ke daftar pinjam.");
        } else {
            System.out.println("Buku \"" + judul + "\" sudah ada di daftar pinjam.");
        }
    }
    
    public void hapusBuku(String judul) {
        if (daftarPinjam.contains(judul)) {
            daftarPinjam.remove(judul);
            System.out.println("Buku \"" + judul + "\" dihapus dari daftar pinjam.");
        } else {
            System.out.println("Buku \"" + judul + "\" tidak ditemukan di daftar pinjam.");
        }
    }
    
    public void tampilkanDaftarPeminjaman() {
    // Pastikan daftarPinjam diambil dari controller aktif
    if (Perpustakaan.daftarPeminjaman != null ) {
        if (Perpustakaan.daftarPeminjaman == null) {
            Perpustakaan.daftarPeminjaman = new DaftarPeminjaman();
        }
            Perpustakaan.daftarPeminjaman.tampilkan(); // tampilkan window
            Perpustakaan.daftarPeminjaman.tampilkanDaftar(daftarPinjam); // update data
        } else {
            // Jika tidak ada data, tampilkan pesan
            // atau buat DaftarPeminjaman kosong
        if (Perpustakaan.daftarPeminjaman == null) {
                Perpustakaan.daftarPeminjaman = new DaftarPeminjaman();
        }
            Perpustakaan.daftarPeminjaman.tampilkan(); // tampilkan window
            Perpustakaan.daftarPeminjaman.tampilkanDaftar(daftarPinjam);
        }
    }
 
}
