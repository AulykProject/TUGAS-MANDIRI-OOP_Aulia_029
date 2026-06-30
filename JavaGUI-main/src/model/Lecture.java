/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;
public class Lecture extends Person {
    private String nidn;
    private String expertise;

    // Constructor dengan 4 parameter (idCard/NIK, name, nidn, expertise)
    public Lecture(String idCard, String name, String nidn, String expertise) {
        super(idCard, name); // Memanggil constructor dari class Person
        this.nidn = nidn;
        this.expertise = expertise;
    }

    // Getter
    public String getNidn() { 
        return nidn; 
    }
    
    public String getExpertise() { 
        return expertise; 
    }
    
    // Getter atribut warisan dari Person agar mudah dipanggil di DAO
    public String getCardID() { 
        return super.getIdCard(); // Asumsi di Person ada method getIdCard()
    }
    
    public String getName() { 
        return super.getName(); 
    }

    // Setter
    public void setNidn(String nidn) { 
        this.nidn = nidn; 
    }
    
    public void setExpertise(String expertise) { 
        this.expertise = expertise; 
    }

    @Override
    public String toString() {
        return this.getName(); 
    }
}