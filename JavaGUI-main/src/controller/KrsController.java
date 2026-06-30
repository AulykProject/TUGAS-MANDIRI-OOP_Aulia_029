/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
//package controller;

/**
 *
 * @author USER
 */
package controller;

import dao.KrsDAO;
import model.Krs;
import java.util.List;

public class KrsController {
    private KrsDAO dao = new KrsDAO();

    // 1. Logika Tambah Data
    public String tambahKrs(String nim, String code, String nidn, int semester, double tgs, double uts, double uas) {
        if (nim.isEmpty() || code.isEmpty() || nidn.isEmpty()) {
            return "Gagal: Data NIM, Kode Matkul, dan NIDN tidak boleh kosong!";
        }

        // Hitung Score dan Grade di dalam Controller
        double score = (tgs * 0.3) + (uts * 0.3) + (uas * 0.4);
        String grade = (score >= 85) ? "A" : (score >= 75) ? "B" : (score >= 60) ? "C" : (score >= 50) ? "D" : "E";

         Krs krs = new Krs(nim, code, nidn, semester, score, grade);
        int hasil = dao.insert(krs);
        return (hasil > 0) ? "Sukses: Data KRS berhasil ditambah!" : "Gagal: Menyimpan ke database error.";
    }

    // 2. Logika Update Data
    public String updateKrs(String nim, String code, String nidn, int semester, double tgs, double uts, double uas) {
        if (nim.isEmpty() || code.isEmpty()) {
            return "Gagal: Pilih data yang ingin diupdate terlebih dahulu!";
        }

        double score = (tgs * 0.3) + (uts * 0.3) + (uas * 0.4);
        String grade = (score >= 85) ? "A" : (score >= 75) ? "B" : (score >= 60) ? "C" : (score >= 50) ? "D" : "E";

        Krs krs = new Krs(nim, code, nidn, semester, score, grade);
        int hasil = dao.update(krs);
        return (hasil > 0) ? "Sukses: Data KRS berhasil diupdate!" : "Gagal: Mengupdate database error.";
    }

    // 3. Logika Hapus Data
    public String hapusKrs(String nim, String code) {
        if (nim.isEmpty() || code.isEmpty()) {
            return "Gagal: Pilih data yang ingin dihapus terlebih dahulu!";
        }
        int hasil = dao.delete(nim, code);
        return (hasil > 0) ? "Sukses: Data KRS berhasil dihapus!" : "Gagal: Menghapus database error.";
    }
    
    // 4. Logika Tampil Data (Pagination)
    public List<Krs> getPagination(int halaman, int batas) {
        return dao.getPagination(halaman, batas);
    }

    // 5. Logika Pencarian
    public List<Krs> cariKrs(String keyword) {
        return dao.cariKrs(keyword);
    }
}
