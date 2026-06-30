/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 *
 */
public class Person {
    protected String idCard;
    public String name;
    
    public String getName() {
        return name;
    }
    public String getIdCard() {
    return idCard; // Sesuaikan dengan nama variabel di class Person
    }

    public Person(String idCard,String name) {

        this.idCard = idCard;
        this.name = name;
    }
}
