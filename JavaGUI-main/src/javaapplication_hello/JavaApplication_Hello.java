/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication_hello;

import view.Dashboard;

/**
 *
 *
 */
public class JavaApplication_Hello {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        try {
        // Ini kodingan sakti agar tampilan mengikuti OS kamu (Windows)
        javax.swing.UIManager.setLookAndFeel(javax.swing.UIManager.getSystemLookAndFeelClassName());
    } catch (Exception e) {
        // Kalau gagal, biarkan saja pakai default
    }
    
    java.awt.EventQueue.invokeLater(() -> {
        new Dashboard().setVisible(true);
    });
    }
    
}
