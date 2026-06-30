/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.ArrayList;

public class Student extends Person {

    private String nim;
    private String studyProgram;
    private ArrayList<Krs> krsList;

    // 1. Constructor
    public Student(String idCard, String name, String nim, String studyProgram) {
        super(idCard, name); // Memanggil constructor parent class (Person)
        this.nim = nim;
        this.studyProgram = studyProgram;
        this.krsList = new ArrayList<>();
    }

    // 2. Getter (Sudah ada, ini bagus)
    public String getNim() { return nim; }
    public String getCardID() { return idCard; }
    public String getName() { return name; }
    public String getStudyProgram() { return studyProgram; }

    // 3. Setter (WAJIB DITAMBAHKAN untuk memenuhi kriteria OOP)
    public void setNim(String nim) { this.nim = nim; }
    public void setStudyProgram(String studyProgram) { this.studyProgram = studyProgram; }
    
    // 4. Modifikasi ToString untuk debugging yang lebih informatif
    @Override
    public String toString() {
        return "Student{" + "nim='" + nim + '\'' + ", name='" + name + '\'' + '}';
    }

    // 5. Method untuk KRS
    public void addKRS(Krs krs) {
        krsList.add(krs);
    }

    public ArrayList<Krs> getKrsList() {
        return krsList;
    }

    // Hapus baris 'throw new UnsupportedOperationException...' 
// dan ganti dengan 'this.namaVariabel = parameter;'

public void setCardID(String idCard) {
    this.idCard = idCard; 
}

public void setName(String name) {
    this.name = name; // Ini yang tadi error di baris 54
}

    // Tambahkan ini ke dalam class Student
public Student() {
    super(null, null); // Memanggil constructor parent (Person) dengan nilai null
}
}
