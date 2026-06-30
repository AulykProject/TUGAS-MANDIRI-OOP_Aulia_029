/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.util.List;
import model.Student;
import dao.StudentDAO;
import dao.StudentDAO;
import java.sql.SQLException;

/**
 */
public class StudentController {
     private StudentDAO studentDAO = new StudentDAO();
public List<Student> getStudentPaginated(int limit, int offset) throws SQLException {
    // Memanggil method di StudentDAO
    return studentDAO.getStudentPaginated(limit, offset);
}
    public int create(Student student) {
        //logic adalah cek apakah user sudah login atau belum
        return studentDAO.create(student);
    }

    public List<Student> getStudent() {
        return studentDAO.getStudent();
    }
    public int update(Student student, String nim) {
        return studentDAO.update(student, nim);
    }

    public int delete(String nim) {
        return studentDAO.delete(nim);
    }
    
    public String updateStudent(String cardID, String nama, String nimBaru, String jurusan, String nimLama) {
        // Validasi form kosong
        if (cardID.isEmpty() || nama.isEmpty() || nimBaru.isEmpty() || jurusan.isEmpty()) {
            return "Gagal: Data tidak boleh kosong!";
        }
        
        // Bungkus data ke dalam objek Student
        Student s = new Student(cardID, nama, nimBaru, jurusan);
        
        // Panggil method update yang sudah ada di atas
        int hasil = this.update(s, nimLama);
        
        return (hasil == 1) ? "Sukses: Data mahasiswa berhasil diupdate!" : "Gagal: Update database error.";
    }

    // Method Pencarian Data Mahasiswa
    public List<Student> cariStudent(String keyword) {
        return studentDAO.cariStudent(keyword); // Pastikan method ini sudah kamu tambahkan di StudentDAO
    }
}
