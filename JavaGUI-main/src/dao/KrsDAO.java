/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import model.Krs;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import config.DBConnection;

public class KrsDAO {
    private Connection connection;

    public KrsDAO() {
        try {
            connection = DBConnection.getConnection();
        } catch (SQLException ex) {
            Logger.getLogger(KrsDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    // 1. Create
    public int create(Krs krs) {
        try {
            String sql = "INSERT INTO krs (nim, code, nidn, semester, score, grade) VALUES(?,?,?,?,?,?)";
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setString(1, krs.getNim());
            stmt.setString(2, krs.getCode());
            stmt.setString(3, krs.getNidn());
            stmt.setInt(4, krs.getSemester());
            stmt.setDouble(5, krs.getScore());
            stmt.setString(6, krs.getGrade());
            return stmt.executeUpdate();
        } catch (SQLException e) {
            return 0;
        }
    }

    // 2. Read (JOIN) - Disesuaikan dengan konstruktor 6 parameter di Krs.java
    public List<Krs> getKrsByNim(String nim) {
        List<Krs> listKrs = new ArrayList<>();
        try {
            String sql = "SELECT k.nim, s.name AS student_name, k.code, c.name AS course_name, c.sks, k.semester " +
                         "FROM krs k " +
                         "JOIN students s ON k.nim = s.NIM " +
                         "JOIN courses c ON k.code = c.code " +
                         "WHERE k.nim = ?";
                         
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setString(1, nim);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                String fetchedNim = rs.getString("nim");
                String studentName = rs.getString("student_name");
                String courseCode = rs.getString("code");
                String courseName = rs.getString("course_name");
                int sks = rs.getInt("sks");
                int semester = rs.getInt("semester"); // Gunakan getInt agar sesuai tipe int di Model
                
                // Pastikan urutan parameter sesuai dengan constructor di Krs.java
                listKrs.add(new Krs(fetchedNim, studentName, courseCode, courseName, sks, semester));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return listKrs;
    }

    // 3. Delete
    public int deleteKrs(String nim, String code) {
        try {
            String sql = "DELETE FROM krs WHERE nim=? AND code=?";
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setString(1, nim);
            stmt.setString(2, code);
            return stmt.executeUpdate();
        } catch (SQLException e) {
            return 0;
        }
    }
    public int insert(Krs k) {
        try {
            String sql = "INSERT INTO krs (nim, code, nidn, semester, score, grade) VALUES (?,?,?,?,?,?)";
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, k.getNim());
            ps.setString(2, k.getCode());
            ps.setString(3, k.getNidn());
            ps.setInt(4, k.getSemester());
            ps.setDouble(5, k.getScore());
            ps.setString(6, k.getGrade());
            return ps.executeUpdate();
        } catch (SQLException e) { return 0; }
    }

    // 2. Method untuk Update Data
    public int update(Krs k) {
        try {
            String sql = "UPDATE krs SET nidn=?, semester=?, score=?, grade=? WHERE nim=? AND code=?";
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, k.getNidn());
            ps.setInt(2, k.getSemester());
            ps.setDouble(3, k.getScore());
            ps.setString(4, k.getGrade());
            ps.setString(5, k.getNim());
            ps.setString(6, k.getCode());
            return ps.executeUpdate();
        } catch (SQLException e) { return 0; }
    }

    // 3. Method untuk Hapus Data
    public int delete(String nim, String code) {
        try {
            String sql = "DELETE FROM krs WHERE nim=? AND code=?";
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, nim);
            ps.setString(2, code);
            return ps.executeUpdate();
        } catch (SQLException e) { return 0; }
    }
    // 1. Method untuk Pencarian (Cari berdasarkan NIM atau Kode Matkul)
    public List<Krs> cariKrs(String keyword) {
        List<Krs> list = new ArrayList<>();
        try {
            // Kita gabungkan lagi dengan JOIN supaya nama Mahasiswa dan Matkul muncul
            String sql = "SELECT k.nim, s.name AS student_name, k.code, c.name AS course_name, c.sks, k.semester " +
                         "FROM krs k " +
                         "JOIN students s ON k.nim = s.NIM " +
                         "JOIN courses c ON k.code = c.code " +
                         "WHERE k.nim LIKE ? OR k.code LIKE ? OR s.name LIKE ?";
            
            PreparedStatement ps = connection.prepareStatement(sql);
            String search = "%" + keyword + "%";
            ps.setString(1, search);
            ps.setString(2, search);
            ps.setString(3, search);
            
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Krs(
                    rs.getString("nim"), 
                    rs.getString("student_name"), 
                    rs.getString("code"), 
                    rs.getString("course_name"), 
                    rs.getInt("sks"), 
                    rs.getInt("semester")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // 2. Method untuk Pagination (Menampilkan data per halaman)
    public List<Krs> getPagination(int offset, int limit) {
        List<Krs> list = new ArrayList<>();
        try {
            String sql = "SELECT k.nim, s.name AS student_name, k.code, c.name AS course_name, c.sks, k.semester " +
                         "FROM krs k " +
                         "JOIN students s ON k.nim = s.NIM " +
                         "JOIN courses c ON k.code = c.code " +
                         "LIMIT ? OFFSET ?";
            
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, limit);
            ps.setInt(2, offset);
            
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Krs(
                    rs.getString("nim"), 
                    rs.getString("student_name"), 
                    rs.getString("code"), 
                    rs.getString("course_name"), 
                    rs.getInt("sks"), 
                    rs.getInt("semester")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}