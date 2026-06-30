/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author USER
 */
package dao;

import config.DBConnection; // Sesuaikan dengan lokasi kelas DBConnection kamu
import model.Login;
import java.sql.*;

public class LoginDAO {
    public boolean authenticate(Login login) {
        // Ganti 'users' sesuai nama tabel di database kamu
        String sql = "SELECT * FROM user WHERE user = ? AND pasword = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, login.getUsername());
            ps.setString(2, login.getPassword());
            
            ResultSet rs = ps.executeQuery();
            return rs.next(); // Jika data ditemukan, return true
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
