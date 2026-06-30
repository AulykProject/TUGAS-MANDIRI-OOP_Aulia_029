/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import model.Student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import config.DBConnection;

/**
 *
 */
public class StudentDAO {
    private Connection connection;
    public StudentDAO() {
        try {
            connection = DBConnection.getConnection();
        } catch (SQLException ex) {
            Logger.getLogger(StudentDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    // create User
    public int create(Student student){
        try{
            String sql = "INSERT INTO students (cardID, NIM, name, studiProgram) VALUES(?,?,?,?)";
            PreparedStatement stmt =connection.prepareStatement(sql);
            stmt.setString(1, student.getCardID());
            stmt.setString(2, student.getNim());
            stmt.setString(3, student.getName());
            stmt.setString(4, student.getStudyProgram());
            stmt.executeUpdate();
            return 1;
            
        }catch(SQLException e){
              return 0;
        }
        
    }
     // Select/read Users
    public List<Student> getStudent(){
        List<Student> students = new ArrayList<>();
        
        try{
            String sql = "SELECT * FROM students";
            PreparedStatement stmt =connection.prepareStatement(sql);
            
            ResultSet rs = stmt.executeQuery();
            while(rs.next()){
                int id = rs.getInt("studentID");
                String cardID = rs.getString("cardID");
                String NIM = rs.getString("NIM");
                String name = rs.getString("name");
                String studiProgram = rs.getString("studiProgram");
                
                students.add(new Student(cardID,name,NIM,studiProgram));
                
            }
            
        }catch(SQLException e){
            e.printStackTrace();
        }
        return students;
    }
    // update student
    public int update(Student student, String nim){
        try{
            String sql = "UPDATE students SET cardID=?,  name=?, studiProgram=? WHERE NIM=?";
            PreparedStatement stmt =connection.prepareStatement(sql);
            stmt.setString(1, student.getCardID());
            stmt.setString(2, student.getName());
            stmt.setString(3, student.getStudyProgram());
            stmt.setString(4, nim);
            stmt.executeUpdate();
            return 1;            
        }catch(SQLException e){
              return 0;
        }
        
    }
     // Delete User
    public int delete(String nim){
        try{
            String sql = "DELETE FROM students  WHERE NIM=?";
            PreparedStatement stmt =connection.prepareStatement(sql);
            stmt.setString(1, nim);
            stmt.executeUpdate();
            return 1;
            
        }catch(SQLException e){
              //e.printStackTrace();
              return 0;
        }
        
    }
    public List<Student> getStudentPaginated(int limit, int offset) throws SQLException {
    List<Student> list = new ArrayList<>();
    // Query dengan LIMIT (jumlah data per halaman) dan OFFSET (posisi awal)
    String sql = "SELECT * FROM students LIMIT ? OFFSET ?";
    
    try (Connection conn = DBConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        
        ps.setInt(1, limit);
        ps.setInt(2, offset);
        
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            Student s = new Student();
            s.setCardID(rs.getString("cardID")); // Sesuaikan nama kolom dengan database-mu
            s.setNim(rs.getString("NIM"));
            s.setName(rs.getString("name"));
            s.setStudyProgram(rs.getString("studiProgram"));
            list.add(s);
        }
    }
    return list;
}
 // Search User
    public List<Student> cariStudent(String keyword) {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM students WHERE name LIKE ? OR NIM LIKE ?";
        try {
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setString(1, "%" + keyword + "%");
            stmt.setString(2, "%" + keyword + "%");
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                String cardID = rs.getString("cardID");
                String NIM = rs.getString("NIM");
                String name = rs.getString("name");
                String studiProgram = rs.getString("studiProgram");
                
                // Menggunakan konstruktor 4 parameter seperti di method getStudent milikmu
                students.add(new Student(cardID, name, NIM, studiProgram));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return students;
    }   
}
