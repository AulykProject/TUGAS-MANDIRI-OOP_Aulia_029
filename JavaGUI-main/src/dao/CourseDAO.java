/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import model.Course;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import config.DBConnection;

public class CourseDAO {
    private Connection connection;

    public CourseDAO() {
        try { connection = DBConnection.getConnection(); } 
        catch (SQLException ex) { ex.printStackTrace(); }
    }

    public int create(Course c) {
        String sql = "INSERT INTO courses (code, name, sks, semester) VALUES(?,?,?,?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, c.getCode());
            stmt.setString(2, c.getCourseName());
            stmt.setInt(3, c.getSks());
            stmt.setInt(4, c.getSemester());
            return stmt.executeUpdate();
        } catch (SQLException e) { return 0; }
    }
    // TARUH KODINGAN INI DI DALAM CLASS CourseDAO
public int update(Course c, String kodeLama) {
    // Perhatikan WHERE code=? , ini yang bikin data spesifik berubah
    String sql = "UPDATE courses SET code=?, name=?, sks=?, semester=? WHERE code=?";
    
    try (PreparedStatement stmt = connection.prepareStatement(sql)) {
        // Data baru yang mau dimasukkan
        stmt.setString(1, c.getCode());
        stmt.setString(2, c.getCourseName());
        stmt.setInt(3, c.getSks());
        stmt.setInt(4, c.getSemester());
        
        // Kode lama sebagai patokan data mana yang diubah
        stmt.setString(5, kodeLama); 
        
        return stmt.executeUpdate(); // Eksekusi query!
    } catch (SQLException e) {
        e.printStackTrace(); // Buat ngecek error di Output NetBeans
        return 0;
    }
}
    // METHOD DELETE YANG KITA BUTUHKAN
    public int delete(String code) {
        int hasil = 0;
        String sql = "DELETE FROM courses WHERE code = ?";
        
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, code);
            hasil = ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return hasil; 
    }
// TARUH KODE INI DI DALAM CLASS CourseDAO.java
public java.util.List<model.Course> getCoursePagination(int halaman, int batas) {
    java.util.List<model.Course> courses = new java.util.ArrayList<>();
    
    // Rumus menghitung mulai dari baris data ke berapa (OFFSET)
    int offset = (halaman - 1) * batas; 
    
    // Query SQL untuk pembatasan data halaman
    String sql = "SELECT * FROM courses LIMIT ? OFFSET ?";
    
    try (PreparedStatement stmt = connection.prepareStatement(sql)) {
        stmt.setInt(1, batas);  // Mengisi LIMIT (berapa data yang tampil)
        stmt.setInt(2, offset); // Mengisi OFFSET (mulai dari data ke berapa)
        
        try (ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                model.Course c = new model.Course();
                c.setCode(rs.getString("code"));
                c.setCourseName(rs.getString("name")); // Pastikan "name" sesuai dengan nama kolom di MySQL Workbench kamu
                c.setSks(rs.getInt("sks"));
                c.setSemester(rs.getInt("semester"));
                
                courses.add(c);
            }
        }
    } catch (SQLException e) {
        // Menampilkan error di tab Output NetBeans jika query SQL bermasalah
        e.printStackTrace(); 
    }
    
    return courses;
}
public java.util.List<model.Course> cariCourse(String keyword) {
    java.util.List<model.Course> courses = new java.util.ArrayList<>();
    
    // Perintah SQL buat nyari kata kunci di kolom name atau code
    String sql = "SELECT * FROM courses WHERE name LIKE ? OR code LIKE ?";
    
    try (PreparedStatement stmt = connection.prepareStatement(sql)) {
        // Tanda % artinya bisa ada huruf lain sebelum atau sesudah kata yang dicari
        stmt.setString(1, "%" + keyword + "%"); 
        stmt.setString(2, "%" + keyword + "%");
        
        try (ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                model.Course c = new model.Course();
                c.setCode(rs.getString("code"));
                c.setCourseName(rs.getString("name")); // Pastikan ini sesuai kolom DB
                c.setSks(rs.getInt("sks"));
                c.setSemester(rs.getInt("semester"));
                
                courses.add(c);
            }
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    
    return courses;
}

    public PreparedStatement prepareStatement(String sql) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
