/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author USER
 */
package model;

public class Login {
    // 1. Tambahkan nama variabelnya
    private String username;
    private String password;

    // 2. Nama constructor HARUS SAMA dengan nama class (Login)
    public Login(String username, String password) {
        this.username = username;
        this.password = password;
    }

    // 3. Tambahkan getter
    public String getUsername() { return username; }
    public String getPassword() { return password; }
}