/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

public class Krs {
    
    
    

    // --- 1. Atribut Database ---
    private String nim, code, nidn, grade;
    private int semester;
    private double score;
    
    // --- 2. Atribut JOIN (Opsional, pertahankan jika perlu untuk cetak KRS) ---
    private String studentName, courseName;
    private int sks;

    // --- CONSTRUCTOR UTAMA (Sesuaikan dengan KrsController) ---
    public Krs(String nim, String code, String nidn, int semester, double score, String grade) {
        this.nim = nim;
        this.code = code;
        this.nidn = nidn;
        this.semester = semester;
        this.score = score;
        this.grade = grade;
    }

    // --- CONSTRUCTOR 2: Untuk Read hasil JOIN ---
    public Krs(String nim, String studentName, String code, String courseName, int sks, int semester) {
        this.nim = nim;
        this.studentName = studentName;
        this.code = code;
        this.courseName = courseName;
        this.sks = sks;
        this.semester = semester;
    }

    // --- GETTER (Wajib ada untuk DAO/Controller) ---
    public String getNim() { return nim; }
    public String getCode() { return code; }
    public String getNidn() { return nidn; }
    public int getSemester() { return semester; }
    public double getScore() { return score; }
    public String getGrade() { return grade; }

    // --- Helper Method ---
    public static String hitungGrade(double score) {
        if (score >= 85) return "A";
        else if (score >= 75) return "B";
        else if (score >= 60) return "C";
        else return "D";
    }
}