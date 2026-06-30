/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
 package model;

public class Course {
    private String code;
    private String courseName;
    private int sks;
    private int semester;
    

    public Course() {}

    public Course(String code, String courseName, int sks, int semester) {
        this.code = code;
        this.courseName = courseName;
        this.sks = sks;
        this.semester = semester;
    }

    // Getter & Setter
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public String getCourseName() { return courseName; }
    public void setCourseName(String courseName) { this.courseName = courseName; }
    public int getSks() { return sks; }
    public void setSks(int sks) { this.sks = sks; }
    public int getSemester() { return semester; }
    public void setSemester(int semester) { this.semester = semester; }
}