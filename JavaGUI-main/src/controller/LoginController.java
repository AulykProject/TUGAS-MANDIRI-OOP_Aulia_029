/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author USER
 */
package controller;

import dao.LoginDAO;
import model.Login;
import view.Dashboard;
import view.LoginForm;
import javax.swing.JOptionPane;

public class LoginController {
    private LoginForm view;
    private LoginDAO dao;

    public LoginController(LoginForm view) {
        this.view = view;
        this.dao = new LoginDAO();
    }

    public void login() {
        String user = view.getTxtUsername().getText();
    
    // Ambil password dari JPasswordField (hasilnya char[])
    // bungkus ke String agar bisa diproses
    String pass = new String(view.getTxtPassword().getPassword());
    
    // Buat objek model dengan username dan password yang didapat
    Login loginModel = new Login(user, pass);
    
    // Cek ke DAO
    if (dao.authenticate(loginModel)) {
        // Jika sukses, buka Dashboard
        new Dashboard().setVisible(true);
        view.dispose(); // Tutup form login
    } else {
        javax.swing.JOptionPane.showMessageDialog(view, "Username atau Password salah!");
    }
    }
}
