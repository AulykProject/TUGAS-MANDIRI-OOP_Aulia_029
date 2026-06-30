
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author USER
 * 
 */
package controller;

import dao.LectureDAO;
import model.Lecture;
import java.util.List;

public class LectureController {
    private LectureDAO dao = new LectureDAO();

    // 1. Tambah Data
    public String tambahLecture(String nik, String nama, String nidn, String ahli) {
        if (nik.isEmpty() || nama.isEmpty() || nidn.isEmpty() || ahli.isEmpty()) {
            return "Gagal: Data tidak boleh ada yang kosong!";
        }
        Lecture l = new Lecture(nik, nama, nidn, ahli);
        int hasil = dao.insert(l);
        return (hasil > 0) ? "Sukses: Data Dosen berhasil ditambah!" : "Gagal: Menyimpan ke database error.";
    }

    // 2. Tampil Data (Pagination)
    public List<Lecture> getPagination(int halaman, int batas) {
        return dao.getPagination(halaman, batas);
    }

    // 3. Update Data
    public String updateLecture(String nikBaru, String nama, String nidnBaru, String ahli, String nidnLama) {
        if (nikBaru.isEmpty() || nama.isEmpty() || nidnBaru.isEmpty() || ahli.isEmpty()) {
            return "Gagal: Data tidak boleh ada yang kosong!";
        }
        Lecture l = new Lecture(nikBaru, nama, nidnBaru, ahli);
        int hasil = dao.update(l, nidnLama);
        return (hasil > 0) ? "Sukses: Data Dosen berhasil diupdate!" : "Gagal: Mengupdate database error.";
    }

    // 4. Hapus Data
    public String hapusLecture(String nidn) {
        if (nidn.isEmpty()) {
            return "Gagal: Pilih data yang ingin dihapus terlebih dahulu!";
        }
        int hasil = dao.delete(nidn);
        return (hasil > 0) ? "Sukses: Data Dosen berhasil dihapus!" : "Gagal: Menghapus database error.";
    }
    
    // 5. Pencarian
    public List<Lecture> cariLecture(String keyword) {
        return dao.cariLecture(keyword);
    }
}