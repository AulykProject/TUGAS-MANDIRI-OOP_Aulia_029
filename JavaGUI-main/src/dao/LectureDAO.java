package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Lecture;
import config.DBConnection;

public class LectureDAO {

    private Connection connection;

    public LectureDAO() {
        try {
            connection = DBConnection.getConnection();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    // 1. CREATE
    public int insert(Lecture l) {
        // Sesuai dengan kolom DB: cardID, nidn, name, expertise
        String sql = "INSERT INTO lectures (cardID, nidn, name, expertise) VALUES(?,?,?,?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, l.getCardID());
            ps.setString(2, l.getNidn());
            ps.setString(3, l.getName());
            ps.setString(4, l.getExpertise());
            return ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            return 0;
        }
    }

    // 2. READ & PAGINATION
    public List<Lecture> getPagination(int halaman, int batas) {
        List<Lecture> list = new ArrayList<>();
        int offset = (halaman - 1) * batas;
        String sql = "SELECT * FROM lectures LIMIT ? OFFSET ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, batas);
            ps.setInt(2, offset);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                // Urutan sesuai constructor: idCard, name, nidn, expertise
                list.add(new Lecture(
                    rs.getString("cardID"), 
                    rs.getString("name"), 
                    rs.getString("nidn"), 
                    rs.getString("expertise")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // 3. UPDATE
    public int update(Lecture l, String nidnLama) {
        String sql = "UPDATE lectures SET cardID=?, name=?, expertise=? WHERE nidn=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, l.getCardID());
            ps.setString(2, l.getName());
            ps.setString(3, l.getExpertise());
            ps.setString(4, nidnLama);
            return ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            return 0;
        }
    }

    // 4. DELETE
    public int delete(String nidn) {
        String sql = "DELETE FROM lectures WHERE nidn=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, nidn);
            return ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            return 0;
        }
    }

    // 5. SEARCH
    public List<Lecture> cariLecture(String keyword) {
        List<Lecture> list = new ArrayList<>();
        String sql = "SELECT * FROM lectures WHERE name LIKE ? OR nidn LIKE ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Lecture(
                    rs.getString("cardID"), 
                    rs.getString("name"), 
                    rs.getString("nidn"), 
                    rs.getString("expertise")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}